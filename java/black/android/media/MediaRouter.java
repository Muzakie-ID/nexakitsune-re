package black.android.media;

import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BStaticField;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.media.MediaRouter")
public interface MediaRouter {

    @BClassName("android.media.MediaRouter$Static")
    public interface Static {
        @BField
        IInterface mAudioService();
    }

    @BClassName("android.media.MediaRouter$Static")
    public interface StaticKitkat {
        @BField
        IInterface mMediaRouterService();
    }

    @BStaticField
    Object sStatic();
}
