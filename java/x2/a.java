package x2;

import g2.j;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import k.k3;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements v2.e, d, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v2.e f4992c;

    public a(v2.e eVar) {
        this.f4992c = eVar;
    }

    public v2.e a(Object obj, v2.e eVar) {
        j.q(eVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    @Override // x2.d
    public final d c() {
        v2.e eVar = this.f4992c;
        if (eVar instanceof d) {
            return (d) eVar;
        }
        return null;
    }

    @Override // v2.e
    public final void f(Object obj) {
        v2.e eVar = this;
        while (true) {
            a aVar = (a) eVar;
            v2.e eVar2 = aVar.f4992c;
            j.n(eVar2);
            try {
                obj = aVar.h(obj);
                if (obj == w2.a.f4952c) {
                    return;
                }
            } catch (Throwable th) {
                obj = e2.a.s(th);
            }
            aVar.i();
            if (!(eVar2 instanceof a)) {
                eVar2.f(obj);
                return;
            }
            eVar = eVar2;
        }
    }

    public final StackTraceElement g() {
        int iIntValue;
        String strC;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str = null;
        if (eVar == null) {
            return null;
        }
        int iV = eVar.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i4 = iIntValue >= 0 ? eVar.l()[iIntValue] : -1;
        k3 k3Var = f.f4997b;
        k3 k3Var2 = f.f4996a;
        if (k3Var == null) {
            try {
                k3 k3Var3 = new k3(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
                f.f4997b = k3Var3;
                k3Var = k3Var3;
            } catch (Exception unused2) {
                f.f4997b = k3Var2;
                k3Var = k3Var2;
            }
        }
        if (k3Var != k3Var2) {
            Method method = k3Var.f2777a;
            Object objInvoke = method != null ? method.invoke(getClass(), new Object[0]) : null;
            if (objInvoke != null) {
                Method method2 = k3Var.f2778b;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, new Object[0]) : null;
                if (objInvoke2 != null) {
                    Method method3 = k3Var.f2779c;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, new Object[0]) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = eVar.c();
        } else {
            strC = str + '/' + eVar.c();
        }
        return new StackTraceElement(strC, eVar.m(), eVar.f(), i4);
    }

    public abstract Object h(Object obj);

    public void i() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objG = g();
        if (objG == null) {
            objG = getClass().getName();
        }
        sb.append(objG);
        return sb.toString();
    }
}
