package black.android.location.provider;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRProviderProperties {
    public static ProviderPropertiesStatic get() {
        return (ProviderPropertiesStatic) BlackReflection.create(ProviderPropertiesStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) ProviderPropertiesContext.class);
    }

    public static ProviderPropertiesStatic getWithException() {
        return (ProviderPropertiesStatic) BlackReflection.create(ProviderPropertiesStatic.class, null, true);
    }

    public static ProviderPropertiesContext get(Object obj) {
        return (ProviderPropertiesContext) BlackReflection.create(ProviderPropertiesContext.class, obj, false);
    }

    public static ProviderPropertiesContext getWithException(Object obj) {
        return (ProviderPropertiesContext) BlackReflection.create(ProviderPropertiesContext.class, obj, true);
    }
}
