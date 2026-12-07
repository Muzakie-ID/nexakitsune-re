package d0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import f.r0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class f1227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Constructor f1228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f1229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f1230f;

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi24Impl", e4.getClass().getName(), e4);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f1228d = constructor;
        f1227c = cls;
        f1229e = method2;
        f1230f = method;
    }

    public static Typeface A(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f1227c, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f1230f.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean z(Object obj, ByteBuffer byteBuffer, int i4, int i5, boolean z3) {
        try {
            return ((Boolean) f1229e.invoke(obj, byteBuffer, Integer.valueOf(i4), null, Integer.valueOf(i5), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a A[LOOP:0: B:9:0x0015->B:37:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0069 A[SYNTHETIC] */
    @Override // f.r0
    public final Typeface q(Context context, c0.g gVar, Resources resources, int i4) {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f1228d.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (c0.h hVar : gVar.f719a) {
            int i5 = hVar.f725f;
            File fileP = d3.g.p(context);
            if (fileP != null) {
                try {
                    if (d3.g.g(fileP, resources, i5)) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(fileP);
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                                fileP.delete();
                            } catch (Throwable th) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (IOException unused2) {
                            map = null;
                        }
                    } else {
                        fileP.delete();
                    }
                    if (map == null) {
                        return null;
                    }
                    if (!z(objNewInstance, map, hVar.f724e, hVar.f721b, hVar.f722c)) {
                        return null;
                    }
                } catch (Throwable th3) {
                    fileP.delete();
                    throw th3;
                }
            }
            map = null;
            if (map == null) {
                return null;
            }
            if (!z(objNewInstance, map, hVar.f724e, hVar.f721b, hVar.f722c)) {
                return null;
            }
        }
        return A(objNewInstance);
    }

    @Override // f.r0
    public final Typeface r(Context context, h0.i[] iVarArr, int i4) {
        Object objNewInstance;
        try {
            objNewInstance = f1228d.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        p.k kVar = new p.k();
        for (h0.i iVar : iVarArr) {
            Uri uri = iVar.f2160a;
            ByteBuffer byteBufferR = (ByteBuffer) kVar.getOrDefault(uri, null);
            if (byteBufferR == null) {
                byteBufferR = d3.g.r(context, uri);
                kVar.put(uri, byteBufferR);
            }
            if (byteBufferR == null) {
                return null;
            }
            if (!z(objNewInstance, byteBufferR, iVar.f2161b, iVar.f2162c, iVar.f2163d)) {
                return null;
            }
        }
        Typeface typefaceA = A(objNewInstance);
        if (typefaceA == null) {
            return null;
        }
        return Typeface.create(typefaceA, i4);
    }
}
