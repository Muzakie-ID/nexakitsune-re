package d0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import f.r0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class h extends r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f1222c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Constructor f1223d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f1224e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Method f1225f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f1226g = false;

    public static void A() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f1226g) {
            return;
        }
        f1226g = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi21Impl", e4.getClass().getName(), e4);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f1223d = constructor;
        f1222c = cls;
        f1224e = method2;
        f1225f = method;
    }

    public static boolean z(Object obj, String str, int i4, boolean z3) {
        A();
        try {
            return ((Boolean) f1224e.invoke(obj, str, Integer.valueOf(i4), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // f.r0
    public Typeface q(Context context, c0.g gVar, Resources resources, int i4) {
        A();
        try {
            Object objNewInstance = f1223d.newInstance(new Object[0]);
            for (c0.h hVar : gVar.f719a) {
                File fileP = d3.g.p(context);
                if (fileP == null) {
                    return null;
                }
                try {
                    if (!d3.g.g(fileP, resources, hVar.f725f)) {
                        return null;
                    }
                    if (!z(objNewInstance, fileP.getPath(), hVar.f721b, hVar.f722c)) {
                        return null;
                    }
                    fileP.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileP.delete();
                }
            }
            A();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f1222c, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f1225f.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e4) {
                throw new RuntimeException(e4);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // f.r0
    public Typeface r(Context context, h0.i[] iVarArr, int i4) {
        File file;
        if (iVarArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(v(i4, iVarArr).f2160a, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                try {
                    String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                    file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                } catch (ErrnoException unused) {
                }
                if (file != null && file.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceS = s(context, fileInputStream);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceS;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused2) {
            return null;
        }
    }
}
