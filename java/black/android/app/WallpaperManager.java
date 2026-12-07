package black.android.app;

import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BStaticField;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.app.WallpaperManager")
public interface WallpaperManager {

    @BClassName("android.app.WallpaperManager$Globals")
    public interface Globals {
        @BField
        Object mService();
    }

    @BStaticField
    Object sGlobals();
}
