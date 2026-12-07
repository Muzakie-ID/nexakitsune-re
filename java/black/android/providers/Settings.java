package black.android.providers;

import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BStaticField;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.provider.Settings")
public interface Settings {

    @BClassName("android.provider.Settings$ContentProviderHolder")
    public interface ContentProviderHolder {
        @BField
        IInterface mContentProvider();
    }

    @BClassName("android.provider.Settings$Global")
    public interface Global {
        @BStaticField
        Object sNameValueCache();
    }

    @BClassName("android.provider.Settings$NameValueCache")
    public interface NameValueCache {
        @BField
        Object mContentProvider();
    }

    @BClassName("android.provider.Settings$NameValueCache")
    public interface NameValueCacheOreo {
        @BField
        Object mProviderHolder();
    }

    @BClassName("android.provider.Settings$Secure")
    public interface Secure {
        @BStaticField
        Object sNameValueCache();
    }

    @BClassName("android.provider.Settings$System")
    public interface System {
        @BStaticField
        Object sNameValueCache();
    }
}
