package com.malt03.caretlauncher.ui.home

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import androidx.core.widget.NestedScrollView
import com.android.launcher3.CellLayout
import com.android.launcher3.celllayout.CellLayoutLayoutParams
import com.android.launcher3.keyboard.ViewGroupFocusHelper
import com.malt03.caretlauncher.ui.GridSpec
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/**
 * The home layout (docs/spec.md 5.1): the home screen's one page, a [CellLayout] with the
 * Launcher3 column count and the display's rows ([GridSpec.rows]), in a vertical scroll
 * container. CaretLauncher: Launcher3's workspace pages page horizontally; this
 * page scrolls vertically while the keyboard covers part of it.
 *
 * Like Launcher3's workspace page, the page fills the space above the hotseat (the search field)
 * with the keyboard down, and its cells are DeviceProfile's (WorkspaceProfile's cell
 * size and the space between them, from the responsive grid's specs). This view gives the
 * CellLayout its cell size and its height, as the workspace gives its pages theirs.
 */
@SuppressLint("ViewConstructor")
class HomeScrollView(context: Context, grid: GridSpec) : NestedScrollView(context) {
    /** The grid and its dimensions; another one when the device profile changes. */
    var grid: GridSpec = grid
        set(value) {
            keepScroll(rowPitch(field), rowPitch(value))
            field = value
            requestLayout()
        }

    /**
     * Where the page was scrolled when the device profile changed, in the new grid's rows, until
     * the user does something here. The system takes the keyboard away for a moment as the window
     * changes its size, and the page, which then has more room, cannot stay scrolled as far.
     */
    private var keptScrollY: Int? = null

    private fun rowPitch(grid: GridSpec): Int =
        grid.workspace.cellSize.y + grid.workspace.cellLayoutBorderSpacePx.y

    private fun keepScroll(oldPitch: Int, newPitch: Int) {
        val y = keptScrollY ?: scrollY
        keptScrollY = if (y > 0 && oldPitch > 0) (y.toFloat() * newPitch / oldPitch).roundToInt() else null
    }

    override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
        super.onLayout(changed, l, t, r, b)
        // scrollTo goes as far as the page can for now.
        keptScrollY?.let { scrollTo(0, it) }
    }

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        keptScrollY = null
        return super.dispatchTouchEvent(ev)
    }

    override fun dispatchGenericMotionEvent(event: MotionEvent): Boolean {
        if (event.actionMasked == MotionEvent.ACTION_SCROLL) keptScrollY = null
        return super.dispatchGenericMotionEvent(event)
    }

    /** Keyboard focus and accessibility focus that move to an item scroll it into view. */
    override fun requestChildFocus(child: View, focused: View) {
        keptScrollY = null
        super.requestChildFocus(child, focused)
    }

    override fun performAccessibilityAction(action: Int, arguments: Bundle?): Boolean {
        keptScrollY = null
        return super.performAccessibilityAction(action, arguments)
    }

    /** The home screen's page, set once the home screen's Launcher is made. */
    var cellLayout: CellLayout? = null
        set(value) {
            field?.let(::removeView)
            field = value
            value?.let { addView(it, LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT)) }
        }

    /**
     * DragLayer's focus outline for the home items (Launcher.getFocusHandler, which ItemInflater
     * sets as each item's focus listener). It is drawn here, under the page, so that it scrolls
     * with the items.
     */
    val focusIndicatorHelper = ViewGroupFocusHelper(this)

    init {
        // The page draws the drop location and the folder previews outside an item's cell.
        clipChildren = false
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val page = cellLayout
        if (page != null) {
            // WorkspaceProfile's cell size. CaretLauncher: in a window shorter than the display's
            // (the split screen), the cells keep their full screen height (GridSpec.from) and the
            // page scrolls, as under the keyboard.
            val cellSize = grid.workspace.cellSize
            if (cellSize.x != page.cellWidth || cellSize.y != page.cellHeight) {
                page.setCellDimensions(cellSize.x, cellSize.y)
            }
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec)
    }

    /**
     * NestedScrollView measures its child as tall as it wants; CellLayout needs an exact height.
     * CaretLauncher: while the keyboard covers part of the page, it scrolls only as far as the
     * items go and the empty rows below stay under the keyboard; otherwise (the keyboard down,
     * while editing) the page fills the visible height (fillViewport).
     */
    override fun measureChildWithMargins(
        child: View,
        parentWidthMeasureSpec: Int,
        widthUsed: Int,
        parentHeightMeasureSpec: Int,
        heightUsed: Int,
    ) {
        val page = cellLayout
        if (child !== page) {
            super.measureChildWithMargins(child, parentWidthMeasureSpec, widthUsed, parentHeightMeasureSpec, heightUsed)
            return
        }
        val pageContentHeight = pageHeightFor(page, grid.rows)
        val usedHeight = pageHeightFor(page, usedRows(page))
        val visibleHeight = MeasureSpec.getSize(parentHeightMeasureSpec) - paddingTop - paddingBottom
        val height = max(min(pageContentHeight, usedHeight), visibleHeight)
        val width = MeasureSpec.getSize(parentWidthMeasureSpec) - paddingLeft - paddingRight - widthUsed
        page.measure(
            MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY),
            MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY),
        )
    }

    /** The page's height down to the bottom of the given rows, with the space between them. */
    private fun pageHeightFor(page: CellLayout, rows: Int): Int =
        rows * page.cellHeight + max(rows - 1, 0) * grid.workspace.cellLayoutBorderSpacePx.y +
            page.paddingTop + page.paddingBottom

    /** The bottom of the lowest row with an item in it. */
    private fun usedRows(page: CellLayout): Int {
        val items = page.shortcutsAndWidgets
        var rows = 0
        for (i in 0 until items.childCount) {
            val lp = items.getChildAt(i).layoutParams as CellLayoutLayoutParams
            rows = max(rows, lp.cellY + lp.cellVSpan)
        }
        return rows
    }

    override fun dispatchDraw(canvas: Canvas) {
        // DragLayer.dispatchDraw: the focus outline goes below the items.
        focusIndicatorHelper.draw(canvas)
        super.dispatchDraw(canvas)
    }

    /** ui/NoPressDelay.kt: the icons show their pressed state at once. */
    override fun shouldDelayChildPressedState(): Boolean = false

    /**
     * The home screen sets WorkspaceTouchListener as this view's touch listener (the long press on
     * empty space, as Launcher.setupViews does); a click goes through View's handling as usual.
     */
    override fun performClick(): Boolean = super.performClick()
}
