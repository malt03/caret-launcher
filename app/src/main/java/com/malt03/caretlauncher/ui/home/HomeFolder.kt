package com.malt03.caretlauncher.ui.home

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Rect
import android.view.FocusFinder
import android.view.View
import com.android.launcher3.BubbleTextView
import com.android.launcher3.folder.Folder
import com.android.launcher3.folder.LauncherDelegate
import com.android.launcher3.views.ActivityContext
import com.android.launcher3.views.BaseDragLayer
import kotlin.math.max

/**
 * The folder of a folder icon on the home screen (docs/spec.md 5.2): the apps and shortcuts inside,
 * icons only. Launcher3's Folder (the stand-in) opens, closes, pages, drags, reorders and takes
 * drops with the copied code and its expressive folder animation; this class gives it
 * CaretLauncher's look, its item views, its focus rules and keeps it inside the drag layer as the
 * keyboard comes back.
 */
@SuppressLint("ViewConstructor")
class HomeFolder(
    context: Context,
    activityContext: ActivityContext,
    launcherDelegate: LauncherDelegate,
    private val onNameEditingEnded: () -> Unit,
) : Folder(context, activityContext, launcherDelegate) {

    /**
     * CaretLauncher: the drag layer ends above the keyboard (LauncherRootLayout), so it gets shorter
     * when the keyboard comes back while the folder is open, e.g. after a drop into a folder that
     * opened during the drag with the keyboard down (docs/spec.md 5.4). The folder then moves up to
     * stay inside it, as centerAboutIcon keeps it when it opens. Launcher3's drag layer keeps its
     * size, and the folder stays where it is while the workspace changes behind it, as it does here
     * when the drag layer grows (the keyboard goes down).
     */
    private val dragLayerSizeListener =
        View.OnLayoutChangeListener { _, _, top, _, bottom, _, oldTop, _, oldBottom ->
            if (bottom - top < oldBottom - oldTop) post(::keepInsideDragLayer)
        }

    init {
        // Folder is focusable in touch mode, so that it takes the focus back from its name field.
        // Here the search field takes it back (onBackKey), and a touch must not take the focus from
        // the search field (docs/spec.md 1, 2.6): only keys give it the focus.
        isFocusableInTouchMode = false

        val padding = (16 * resources.displayMetrics.density).toInt()
        mContent.setPadding(padding, padding, padding, padding)
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        mActivityContext.dragLayer.addOnLayoutChangeListener(dragLayerSizeListener)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        mActivityContext.dragLayer.removeOnLayoutChangeListener(dragLayerSizeListener)
    }

    /**
     * Launcher3's open folder always has the focus. This one has it only when it was opened with
     * keys and nothing took it since (the home button gives it to the search field), and only
     * then does it go back to the icon.
     */
    override fun shouldFocusIconOnClose(hadFocus: Boolean): Boolean = hadFocus

    /**
     * Launcher3's requestFocus on opening puts the focus on the folder itself. Here the folder
     * takes it only from keys (not in touch mode); in touch mode it would go to the name field
     * instead, so the search field keeps it (docs/spec.md 2.6). The same keeps the name field
     * from taking it back when the focus is cleared from it. A tap on the name field still
     * focuses it (that is the field's own requestFocus).
     */
    override fun requestFocus(direction: Int, previouslyFocusedRect: Rect?): Boolean =
        !isInTouchMode && super.requestFocus(direction, previouslyFocusedRect)

    /**
     * The name is saved and no longer edited (docs/spec.md 5.2): Launcher3 hides the keyboard,
     * which here goes back to the search field instead.
     */
    override fun onBackKey(): Boolean = super.onBackKey().also { onNameEditingEnded() }

    /**
     * Arrow keys move the focus among the folder's views only (docs/spec.md 2.6), as
     * Folder.focusSearch(int) does from the folder itself. The home grid behind the open folder
     * stays focusable (as Launcher3's workspace does in its normal state), and a home icon beside
     * the focused one would otherwise take the focus before the folder's next page, which
     * PagedView.addFocusables offers off to the side (PagedView.requestChildFocus then scrolls to
     * it, and dispatchUnhandledMove turns the page at the last column).
     */
    override fun focusSearch(focused: View?, direction: Int): View? =
        FocusFinder.getInstance().findNextFocus(this, focused, direction)

    /**
     * R.layout.folder_application: an icon with its name (whether or not the home screen shows
     * names) at the folder profile's size (BubbleTextView's DISPLAY_FOLDER), focusable like
     * Launcher3's icons.
     */
    override fun inflateIcon(): BubbleTextView = AppIconView(
        context,
        mActivityContext.deviceProfile.folderProfile.childIconSizePx,
        BubbleTextView.DISPLAY_FOLDER,
    ).apply {
        isFocusable = true
        defaultFocusHighlightEnabled = false
    }

    /** Moves the open folder up into the drag layer, with centerAboutIcon's margin below it. */
    private fun keepInsideDragLayer() {
        if (!isOpen) return
        val lp = layoutParams as? BaseDragLayer.LayoutParams ?: return
        val margin = mContent.paddingTop
        val maxTop = mActivityContext.dragLayer.height - lp.height - margin
        if (lp.y > maxTop) {
            lp.y = max(margin, maxTop)
            requestLayout()
        }
    }
}
