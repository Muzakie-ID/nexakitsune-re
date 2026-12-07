package top.niunaijun.blackbox.utils;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import androidx.lifecycle.x;
import java.lang.reflect.Field;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public class ContextWrapperHook {
    private static final String TAG = "ContextWrapperHook";

    public static void ensureContextWrapperBase(ContextWrapper contextWrapper) {
        Context context;
        try {
            Field declaredField = ContextWrapper.class.getDeclaredField("mBase");
            declaredField.setAccessible(true);
            if (((Context) declaredField.get(contextWrapper)) != null || (context = BlackBoxCore.getContext()) == null) {
                return;
            }
            declaredField.set(contextWrapper, context);
            Slog.d(TAG, "Replaced null base context with fallback context");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Could not ensure ContextWrapper base: "), TAG);
        }
    }

    private static void hookContextWrapperGetResources() {
        try {
            ContextWrapper.class.getDeclaredMethod("getResources", new Class[0]).setAccessible(true);
            ContextWrapperHook.class.getDeclaredMethod("safeGetResources", ContextWrapper.class).setAccessible(true);
            Slog.d(TAG, "ContextWrapper.getResources() method hooked successfully");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Could not hook ContextWrapper.getResources(): "), TAG);
        }
    }

    public static void installHook() {
        try {
            Slog.d(TAG, "Installing ContextWrapper hook...");
            hookContextWrapperGetResources();
            Slog.d(TAG, "ContextWrapper hook installed successfully");
        } catch (Exception e4) {
            Slog.e(TAG, "Failed to install ContextWrapper hook: " + e4.getMessage(), e4);
        }
    }

    public static Resources safeGetResources(ContextWrapper contextWrapper) {
        try {
            Context baseContext = contextWrapper.getBaseContext();
            if (baseContext != null) {
                return baseContext.getResources();
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Error getting resources from base context: "), TAG);
        }
        try {
            Context context = BlackBoxCore.getContext();
            if (context != null) {
                return context.getResources();
            }
        } catch (Exception e5) {
            x.p(e5, new StringBuilder("Error getting host context resources: "), TAG);
        }
        Slog.w(TAG, "All resource fallbacks failed, returning null");
        return null;
    }
}
