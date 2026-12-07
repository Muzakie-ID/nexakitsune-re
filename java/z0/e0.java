package z0;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p.k f5101b = new p.k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f5102a;

    public e0(j0 j0Var) {
        this.f5102a = j0Var;
    }

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        p.k kVar = f5101b;
        p.k kVar2 = (p.k) kVar.getOrDefault(classLoader, null);
        if (kVar2 == null) {
            kVar2 = new p.k();
            kVar.put(classLoader, kVar2);
        }
        Class cls = (Class) kVar2.getOrDefault(str, null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        kVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e4) {
            throw new s2.f("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e4);
        } catch (ClassNotFoundException e5) {
            throw new s2.f("Unable to instantiate fragment " + str + ": make sure class name exists", e5);
        }
    }

    public final r a(String str) {
        Context context = this.f5102a.f5137p.f5263g;
        Object obj = r.S;
        try {
            return (r) c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (IllegalAccessException e4) {
            throw new s2.f("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e4);
        } catch (InstantiationException e5) {
            throw new s2.f("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e5);
        } catch (NoSuchMethodException e6) {
            throw new s2.f("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e6);
        } catch (InvocationTargetException e7) {
            throw new s2.f("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e7);
        }
    }
}
