package d0;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f1231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Constructor f1232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Method f1233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f1234k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f1235l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Method f1236m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Method f1237n;

    public j() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method methodH;
        Method methodI;
        Method method2;
        Method methodJ;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            methodH = H(cls);
            methodI = I(cls);
            method2 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            methodJ = J(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e4.getClass().getName()), e4);
            cls = null;
            method = null;
            constructor = null;
            methodH = null;
            methodI = null;
            method2 = null;
            methodJ = null;
        }
        this.f1231h = cls;
        this.f1232i = constructor;
        this.f1233j = methodH;
        this.f1234k = methodI;
        this.f1235l = method2;
        this.f1236m = method;
        this.f1237n = methodJ;
    }

    public static Method H(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public static Method I(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public final void B(Object obj) {
        try {
            this.f1236m.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean C(Context context, Object obj, String str, int i4, int i5, int i6, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f1233j.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface D(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f1231h, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f1237n.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean E(Object obj) {
        try {
            return ((Boolean) this.f1235l.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean F() {
        Method method = this.f1233j;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final Object G() {
        try {
            return this.f1232i.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method J(Class cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // d0.h, f.r0
    public final Typeface q(Context context, c0.g gVar, Resources resources, int i4) {
        if (!F()) {
            return super.q(context, gVar, resources, i4);
        }
        Object objG = G();
        if (objG == null) {
            return null;
        }
        for (c0.h hVar : gVar.f719a) {
            if (!C(context, objG, hVar.f720a, hVar.f724e, hVar.f721b, hVar.f722c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(hVar.f723d))) {
                B(objG);
                return null;
            }
        }
        if (E(objG)) {
            return D(objG);
        }
        return null;
    }

    @Override // d0.h, f.r0
    public final Typeface r(Context context, h0.i[] iVarArr, int i4) {
        Typeface typefaceD;
        if (iVarArr.length < 1) {
            return null;
        }
        if (!F()) {
            h0.i iVarV = v(i4, iVarArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(iVarV.f2160a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(iVarV.f2162c).setItalic(iVarV.f2163d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (h0.i iVar : iVarArr) {
            if (iVar.f2164e == 0) {
                Uri uri = iVar.f2160a;
                if (!map.containsKey(uri)) {
                    map.put(uri, d3.g.r(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objG = G();
        if (objG == null) {
            return null;
        }
        int length = iVarArr.length;
        int i5 = 0;
        boolean z3 = false;
        while (i5 < length) {
            h0.i iVar2 = iVarArr[i5];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(iVar2.f2160a);
            if (byteBuffer != null) {
                try {
                    if (!((Boolean) this.f1234k.invoke(objG, byteBuffer, Integer.valueOf(iVar2.f2161b), null, Integer.valueOf(iVar2.f2162c), Integer.valueOf(iVar2.f2163d ? 1 : 0))).booleanValue()) {
                        B(objG);
                        return null;
                    }
                    z3 = true;
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
            i5++;
            z3 = z3;
        }
        if (!z3) {
            B(objG);
            return null;
        }
        if (E(objG) && (typefaceD = D(objG)) != null) {
            return Typeface.create(typefaceD, i4);
        }
        return null;
    }

    @Override // f.r0
    public final Typeface t(Context context, Resources resources, int i4, String str, int i5) {
        if (!F()) {
            return super.t(context, resources, i4, str, i5);
        }
        Object objG = G();
        if (objG == null) {
            return null;
        }
        if (!C(context, objG, str, 0, -1, -1, null)) {
            B(objG);
            return null;
        }
        if (E(objG)) {
            return D(objG);
        }
        return null;
    }
}
