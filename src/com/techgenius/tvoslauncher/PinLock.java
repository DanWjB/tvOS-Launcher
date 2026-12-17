package com.techgenius.tvoslauncher;

import android.content.Context;

import java.util.Collections;
import java.util.Set;

/**
 * Fork stub. App Lock and Profile PIN were removed (tvOS has neither). Nothing is ever locked; the
 * prompt methods run their success path so any leftover call site behaves as "no lock set".
 */
final class PinLock {
    interface PinCallback { void onPin(String pin); }
    interface PinVerifier { boolean verify(String pin); }

    private PinLock() { }

    static boolean isShowing() { return false; }
    static void dismissActive() { }
    static boolean needsBootUnlock(Context c) { return false; }
    static void markBootUnlocked(Context c) { }

    static boolean isAppLocked(Context c, String pkg) { return false; }
    static boolean hasProfilePin(Context c, String profileId) { return false; }

    static void guardAppLaunch(Context c, String pkg, String appLabel, Runnable launchAction) {
        if (launchAction != null) launchAction.run();
    }

    static void guardProfileSwitch(Context c, Profiles.Profile target, boolean requireEvenIfCurrent,
            Runnable switchAction) {
        if (switchAction != null) switchAction.run();
    }

    static void promptVerifyPin(Context c, String title, String subtitle, PinVerifier verifier,
            Runnable onUnlocked) {
        if (onUnlocked != null) onUnlocked.run();
    }
}
