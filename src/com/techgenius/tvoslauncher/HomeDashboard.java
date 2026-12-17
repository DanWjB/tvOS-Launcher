package com.techgenius.tvoslauncher;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import java.util.List;

/**
 * Fork stub. The upstream widget dashboard (weather/news/prayer/cinema/etc.) was removed. This keeps
 * the call sites in the home screens compiling and makes the dashboard permanently off; delete it
 * together with those call sites when the home screens are rebuilt.
 */
final class HomeDashboard {
    private HomeDashboard() {}

    static boolean isEnabled(Context c) { return false; }
    static boolean isAnyEnabled(Context c) { return false; }
    static boolean isShowWhenNoCw(Context c) { return false; }
    static boolean isMovingWidget() { return false; }
    static boolean needsNewsRefresh(Context c) { return false; }

    static void moveActiveWidget(MainActivity host, int delta) {}
    static void endMovingWidget(MainActivity host) {}
    static void dismissActiveDialog() {}
    static void clearImageCaches() {}
    static void notifyMemoryCleaned() {}
    static void refreshCardsInPlace(List<View> cards) {}

    static View buildDashboardView(MainActivity host, MainActivity.LiquidGlass.Backdrop glassSource,
            int screenW, int screenH, float unit, List<View> outCards) {
        return new LinearLayout(host);
    }

    static FrameLayout buildRow(MainActivity host, float unit, int screenW, int side,
            List<View> outCards, MainActivity.LiquidGlass.Backdrop glassSource) {
        return new FrameLayout(host);
    }
}
