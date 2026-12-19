package com.malt03.caretlauncher.ui.home

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Rect
import android.view.FocusFinder
import android.view.View
import android.view.ViewTreeObserver
import com.android.launcher3.BubbleTextView
import com.android.launcher3.folder.Folder
import com.android.launcher3.folder.LauncherDelegate
import com.android.launcher3.views.ActivityContext

/**
 * The folder of a folder icon on the home screen (docs/spec.md 5.2): the apps and shortcuts inside.
 * Launcher3's Folder (the stand-in) opens, closes, pages, drags, reorders and takes
 * drops with the copied code and its expressive folder animation; this class gives it
 * CaretLauncher's look, its item views, its focus rules and places it again as the keyboard comes
 * back.
 */
@SuppressLint("ViewConstructor")
class HomeFolder(
    context: Context,
    activityContext: ActivityContext,
    launcherDelegate: LauncherDelegate,
    private val onNameEditingEnded: () -> Unit,
) : Folder(context, activityContext, launcherDelegate) {

    /**
     * CaretLauncher: the folder bounding box (HomeActivityContext.getFolderBoundingBox, the home
     * screen above the search field) changes while the folder is open when the keyboard comes back
     * and the home screen leaves edit mode after a drop into or inside the folder (docs/spec.md
     * 5.4). The folder is then placed and scaled again to fit, as it is when it opens
     * (Folder.centerAboutIcon). During a drag it stays where it is, as Launcher3's does while the
     * workspace shrinks behind it: a moved folder would leave the finger outside and close.
     */
    private val boundingBoxListener = ViewTreeObserver.OnGlobalLayoutListener {
        if (mActivityContext.folderBoundingBox != placedBoundingBox &&
            !mActivityContext.dragController.isDragging
        ) {
            post(::placeAgain)
        }
    }

    init {
        // Folder is focusable in touch mode, so that it takes the focus back from its name field.
        // Here the search field takes it back (onBackKey), and a touch must not take the focus from
        // the search field (docs/spec.md 1, 2.6): only keys give it the focus.
        isFocusableInTouchMode = false
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        viewTreeObserver.addOnGlobalLayoutListener(boundingBoxListener)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        viewTreeObserver.removeOnGlobalLayoutListener(boundingBoxListener)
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
}
