#!/usr/bin/env python3
"""Compares the home screen's row count today (GridSpec) with the row count when the rows are
picked by Launcher3's responsive grid calculation (android-17.0.0_r2), for real devices.

Usage: python3 -I rows.py [--status-dp N] [--natural-only]

Models (see README.md for the sources):
- The size the grid is chosen for: the smallest available size over the displays in each
  rotation (GridSpec.minAvailableSize / WindowManagerProxy.estimateWindowBounds). Phones: the
  status bar on top and the gesture navigation bar (24dp) at the bottom in portrait; upside down
  (added 2026-12-19), the cutout at the bottom (taller than the navigation bar) and a status bar
  without a cutout on top (52dp, the Pixel 10 emulator's), which is the smallest on a phone with a
  cutout; a phone in landscape is transposed and is never smaller. --natural-only leaves out the
  upside-down portrait (the first version of this table). Large screens (sw >= 600dp): the cutout's or the
  status bar's height on top in every rotation and no bottom inset (taskbar_size is 0dp in the
  compat resources). A foldable's inner screen counts half its width (two panels).
- Columns and icon size: InvariantDeviceProfile.invDistWeightedInterpolate over the display
  options of android-17.0.0_r1's device_profiles.xml (K=3, power 5, icon at most the closest's).
- Today: page = height - search bar (56dp + 2 x 8dp) - 2 x 8dp padding;
  rows = page / (icon + 2 x 12dp).
- Responsive: available = height - search bar (as the hotseat); spec_fallback_workspace.xml
  (start 1%, end 5.5%, gutter 2% of the available height, cells take the rest, as
  CalculatedResponsiveSpec); the cell content is spec_fallback_workspace_cell.xml's icon (57dp).
  rows = the largest N whose cell height >= icon + 2 x 12dp ("cell"), or whose cell height plus
  gutter >= icon + 2 x 12dp ("pitch").
- Own spec: a responsive spec of CaretLauncher's own with today's padding (8dp at both ends) and
  no gutter, and the 57dp icon: rows = page / (57dp + 2 x 12dp).
"""
import argparse
import math

# android-17.0.0_r1 res/xml/device_profiles.xml: (grid, categories, columns, display options)
# display option: (name, minWidthDps, minHeightDps, iconImageSize)
GRIDS = [
    ("3_by_3", {"phone"}, 3, [("Super Short Stubby", 255, 300, 48), ("Shorter Stubby", 255, 400, 48)]),
    ("4_by_4", {"phone", "multi_display"}, 4, [
        ("Short Stubby", 275, 420, 48), ("Stubby", 255, 450, 48), ("Nexus S", 296, 491.33, 48),
        ("Nexus 4", 359, 567, 54), ("Nexus 5", 335, 567, 54)]),
    ("5_by_5", {"phone", "multi_display"}, 5, [
        ("Large Phone", 406, 694, 56), ("Large Phone Split Display", 406, 694, 56),
        ("Shorter Stubby", 255, 400, 48)]),
    ("6_by_5", {"tablet"}, 6, [("Tablet", 900, 820, 60)]),
]

# (name, kind, displays: [(width px, height px)] in the natural orientation, density dpi,
#  status bar or cutout height in px on top, or None for --status-dp)
DEVICES = [
    ("Pixel 4a", "phone", [(1080, 2340)], 440, None),
    ("Pixel 5", "phone", [(1080, 2340)], 440, None),
    ("Pixel 6", "phone", [(1080, 2400)], 420, None),
    ("Pixel 6 Pro", "phone", [(1440, 3120)], 560, None),
    ("Pixel 6a", "phone", [(1080, 2400)], 420, None),
    ("Pixel 7", "phone", [(1080, 2400)], 420, None),
    ("Pixel 7 Pro", "phone", [(1440, 3120)], 560, None),
    ("Pixel 7a", "phone", [(1080, 2400)], 420, None),
    ("Pixel 8", "phone", [(1080, 2400)], 420, None),
    ("Pixel 8 Pro", "phone", [(1344, 2992)], 480, None),
    ("Pixel 8a", "phone", [(1080, 2400)], 420, None),
    ("Pixel 9", "phone", [(1080, 2424)], 420, None),
    ("Pixel 9 Pro", "phone", [(1280, 2856)], 480, None),
    ("Pixel 9 Pro XL", "phone", [(1344, 2992)], 480, None),
    ("Pixel 9a", "phone", [(1080, 2424)], 420, None),
    ("Pixel 10 (emulator)", "phone", [(1080, 2424)], 420, 142),
    ("Pixel 10 Pro", "phone", [(1280, 2856)], 480, None),
    ("Pixel 10 Pro XL", "phone", [(1344, 2992)], 480, None),
    ("Pixel Fold", "fold", [(1080, 2092), (2208, 1840)], 420, None),
    ("Pixel 9 Pro Fold", "fold", [(1080, 2424), (2076, 2152)], 390, None),
    ("Pixel 10 Pro Fold (emulator)", "fold", [(1080, 2364), (2076, 2152)], 390, 136),
    ("Pixel Tablet (emulator)", "tablet", [(2560, 1600)], 320, 48),
]


# The status bar's height on top of a phone upside down (no cutout there): the Pixel 10 emulator's
# (137px at 420dpi).
UPSIDE_DOWN_STATUS_DP = 52


def px(dp, density):
    """ResourceUtils.pxFromDp / getDimensionPixelSize: rounded."""
    return int(math.floor(dp * density + 0.5))


def available_sizes(kind, displays, dpi, status_px, natural_only):
    """GridSpec.minAvailableSize: the smallest width and height, in px."""
    density = dpi / 160
    nav_px = px(24, density)
    upside_down_status_px = px(UPSIDE_DOWN_STATUS_DP, density)
    min_w = min_h = 10 ** 9
    for (w, h) in displays:
        large = min(w, h) / density >= 600
        if large:
            for (x, y) in ((w, h), (h, w)):
                avail_w, avail_h = x, y - status_px
                if kind == "fold":
                    avail_w //= 2
                min_w, min_h = min(min_w, avail_w), min(min_h, avail_h)
        else:
            # Portrait; a phone in landscape is transposed and is not smaller.
            min_w, min_h = min(min_w, w), min(min_h, h - status_px - nav_px)
            if not natural_only:
                # Upside down: the cutout (status_px) at the bottom, a status bar on top.
                min_h = min(min_h, h - upside_down_status_px - max(nav_px, status_px))
    return min_w, min_h


def interpolate(kind, width_dp, height_dp):
    """invDistWeightedInterpolate: the columns of the closest option and the icon size."""
    category = {"phone": "phone", "fold": "multi_display", "tablet": "tablet"}[kind]
    points = [(cols, name, w, h, icon) for (_, cats, cols, opts) in GRIDS if category in cats
              for (name, w, h, icon) in opts]
    points.sort(key=lambda p: math.hypot(width_dp - p[2], height_dp - p[3]))
    closest = points[0]
    d0 = math.hypot(width_dp - closest[2], height_dp - closest[3])
    if d0 == 0:
        return closest[0], closest[4]
    weights = total = 0.0
    for p in points[:3]:
        w = 100000 / math.hypot(width_dp - p[2], height_dp - p[3]) ** 5
        weights += w
        total += w * p[4]
    return closest[0], min(total / weights, closest[4])


def responsive_cell(avail, n):
    """CalculatedResponsiveSpec with spec_fallback_workspace.xml's height spec."""
    start, end, gutter = round(0.01 * avail), round(0.055 * avail), round(0.02 * avail)
    cell = (avail - start - end - gutter * (n - 1)) // n
    return cell, gutter


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--status-dp", type=float, default=54,
                        help="status bar height where it is unknown (the Pixel 10 emulator: 54dp)")
    parser.add_argument("--natural-only", action="store_true",
                        help="leave out the upside-down portrait (the first version of this table)")
    args = parser.parse_args()

    header = ("device", "size dp", "cols", "icon", "today", "cell dp", "resp:cell", "cell dp",
              "resp:pitch", "cell+gap dp", "own spec")
    rows_out = [header]
    for (name, kind, displays, dpi, status_px) in DEVICES:
        density = dpi / 160
        if status_px is None:
            status_px = px(args.status_dp, density)
        w, h = available_sizes(kind, displays, dpi, status_px, args.natural_only)
        cols, icon_dp = interpolate(kind, w / density, h / density)

        # Today (GridSpec.from)
        icon_px = px(icon_dp, density)
        padding = int(8 * density)
        min_cell = icon_px + int(12 * density) * 2
        bar = px(56, density) + px(8, density) * 2
        page = h - bar - padding * 2
        today = max(page // min_cell, 1)
        today_cell = max(page // today, min_cell)

        # Responsive (android-17.0.0_r2's calculation, rows picked by CaretLauncher)
        avail = h - bar
        need = px(57, density) + int(12 * density) * 2
        by_cell = max([n for n in range(1, 30) if responsive_cell(avail, n)[0] >= need] or [1])
        by_pitch = max([n for n in range(1, 30) if sum(responsive_cell(avail, n)) >= need] or [1])
        c_cell, _ = responsive_cell(avail, by_cell)
        c_pitch, g_pitch = responsive_cell(avail, by_pitch)
        # A spec of CaretLauncher's own: 8dp padding at both ends, no gutter, the 57dp icon.
        own = max(page // need, 1)

        rows_out.append((
            name, f"{w / density:.0f}x{h / density:.0f}", str(cols), f"{icon_dp:.1f}",
            str(today), f"{today_cell / density:.0f}",
            str(by_cell), f"{c_cell / density:.0f}",
            str(by_pitch), f"{c_pitch / density:.0f}+{g_pitch / density:.0f}", str(own),
        ))
    widths = [max(len(r[i]) for r in rows_out) for i in range(len(header))]
    for r in rows_out:
        print("  ".join(c.ljust(widths[i]) for i, c in enumerate(r)))


if __name__ == "__main__":
    main()
