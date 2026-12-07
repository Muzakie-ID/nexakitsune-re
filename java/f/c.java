package f;

import android.content.ClipDescription;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k.y0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements o0.k, n0.h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static c f1368e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1372d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(androidx.lifecycle.t0 t0Var, g2.e eVar, int i4) {
        this(t0Var, eVar);
        this.f1369a = 8;
        g2.j.q(t0Var, "store");
    }

    public static c w(Context context, AttributeSet attributeSet, int[] iArr, int i4) {
        return new c(context, context.obtainStyledAttributes(attributeSet, iArr, i4, 0));
    }

    public static void y(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public final FileOutputStream A() throws IOException {
        if (((File) this.f1372d).exists()) {
            y((File) this.f1372d, (File) this.f1370b);
        }
        try {
            return new FileOutputStream((File) this.f1371c);
        } catch (FileNotFoundException unused) {
            if (!((File) this.f1371c).getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + ((File) this.f1371c));
            }
            try {
                return new FileOutputStream((File) this.f1371c);
            } catch (FileNotFoundException e4) {
                throw new IOException("Failed to create new file " + ((File) this.f1371c), e4);
            }
        }
    }

    public final void B(t.e eVar) {
        ((ArrayList) this.f1370b).clear();
        int size = eVar.f4531q0.size();
        for (int i4 = 0; i4 < size; i4++) {
            t.d dVar = (t.d) eVar.f4531q0.get(i4);
            int[] iArr = dVar.f4474p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                ((ArrayList) this.f1370b).add(dVar);
            }
        }
        eVar.f4486s0.f4596b = true;
    }

    @Override // n0.h
    public final ClipDescription a() {
        return (ClipDescription) this.f1371c;
    }

    @Override // n0.h
    public final Object b() {
        return null;
    }

    @Override // n0.h
    public final Uri c() {
        return (Uri) this.f1370b;
    }

    @Override // n0.h
    public final void d() {
    }

    @Override // n0.h
    public final Uri e() {
        return (Uri) this.f1372d;
    }

    public final void f(FileOutputStream fileOutputStream) {
        boolean z3;
        if (fileOutputStream == null) {
            return;
        }
        try {
            fileOutputStream.getFD().sync();
            z3 = true;
        } catch (IOException unused) {
            z3 = false;
        }
        if (!z3) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e4) {
            Log.e("AtomicFile", "Failed to close file output stream", e4);
        }
        if (((File) this.f1371c).delete()) {
            return;
        }
        Log.e("AtomicFile", "Failed to delete new file " + ((File) this.f1371c));
    }

    public final void g(FileOutputStream fileOutputStream) {
        boolean z3;
        try {
            fileOutputStream.getFD().sync();
            z3 = true;
        } catch (IOException unused) {
            z3 = false;
        }
        if (!z3) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e4) {
            Log.e("AtomicFile", "Failed to close file output stream", e4);
        }
        y((File) this.f1371c, (File) this.f1370b);
    }

    public final androidx.lifecycle.q0 h(Class cls, String str) {
        androidx.lifecycle.q0 l0Var;
        g2.j.q(str, "key");
        androidx.lifecycle.t0 t0Var = (androidx.lifecycle.t0) this.f1370b;
        t0Var.getClass();
        androidx.lifecycle.q0 q0Var = (androidx.lifecycle.q0) t0Var.f541a.get(str);
        if (cls.isInstance(q0Var)) {
            g2.j.o(q0Var, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return q0Var;
        }
        b1.b bVar = (b1.b) this.f1372d;
        g2.j.q(bVar, "initialExtras");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(bVar.f634a);
        linkedHashMap.put(androidx.lifecycle.r0.f540b, str);
        try {
            int i4 = ((g2.e) ((androidx.lifecycle.s0) this.f1371c)).f2016a;
            switch (i4) {
                case 0:
                    switch (i4) {
                        case 0:
                            l0Var = new z0.l0(true);
                            break;
                        case 1:
                            throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
                        default:
                            l0Var = new c1.a();
                            break;
                    }
                    break;
                case 1:
                    l0Var = new androidx.lifecycle.p0();
                    break;
                default:
                    switch (i4) {
                        case 0:
                            l0Var = new z0.l0(true);
                            break;
                        case 1:
                            throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
                        default:
                            l0Var = new c1.a();
                            break;
                    }
                    break;
            }
        } catch (AbstractMethodError unused) {
            switch (((g2.e) ((androidx.lifecycle.s0) this.f1371c)).f2016a) {
                case 0:
                    l0Var = new z0.l0(true);
                    break;
                case 1:
                    throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
                default:
                    l0Var = new c1.a();
                    break;
            }
        }
        androidx.lifecycle.t0 t0Var2 = (androidx.lifecycle.t0) this.f1370b;
        t0Var2.getClass();
        androidx.lifecycle.q0 q0Var2 = (androidx.lifecycle.q0) t0Var2.f541a.put(str, l0Var);
        if (q0Var2 != null) {
            q0Var2.a();
        }
        return l0Var;
    }

    public final boolean i(int i4, boolean z3) {
        return ((TypedArray) this.f1371c).getBoolean(i4, z3);
    }

    public final ColorStateList j(int i4) {
        int resourceId;
        ColorStateList colorStateListB;
        return (!((TypedArray) this.f1371c).hasValue(i4) || (resourceId = ((TypedArray) this.f1371c).getResourceId(i4, 0)) == 0 || (colorStateListB = b0.e.b((Context) this.f1370b, resourceId)) == null) ? ((TypedArray) this.f1371c).getColorStateList(i4) : colorStateListB;
    }

    public final int k(int i4, int i5) {
        return ((TypedArray) this.f1371c).getDimensionPixelOffset(i4, i5);
    }

    public final int l(int i4, int i5) {
        return ((TypedArray) this.f1371c).getDimensionPixelSize(i4, i5);
    }

    public final Drawable m(int i4) {
        int resourceId;
        return (!((TypedArray) this.f1371c).hasValue(i4) || (resourceId = ((TypedArray) this.f1371c).getResourceId(i4, 0)) == 0) ? ((TypedArray) this.f1371c).getDrawable(i4) : d3.g.j((Context) this.f1370b, resourceId);
    }

    public final Drawable n(int i4) {
        int resourceId;
        Drawable drawableG;
        if (!((TypedArray) this.f1371c).hasValue(i4) || (resourceId = ((TypedArray) this.f1371c).getResourceId(i4, 0)) == 0) {
            return null;
        }
        k.x xVarA = k.x.a();
        Context context = (Context) this.f1370b;
        synchronized (xVarA) {
            drawableG = xVarA.f2973a.g(context, resourceId, true);
        }
        return drawableG;
    }

    public final Typeface o(int i4, int i5, y0 y0Var) {
        int resourceId = ((TypedArray) this.f1371c).getResourceId(i4, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f1372d) == null) {
            this.f1372d = new TypedValue();
        }
        Context context = (Context) this.f1370b;
        TypedValue typedValue = (TypedValue) this.f1372d;
        ThreadLocal threadLocal = c0.q.f741a;
        if (context.isRestricted()) {
            return null;
        }
        return c0.q.c(context, resourceId, typedValue, i5, y0Var, true, false);
    }

    public final int p(int i4, int i5) {
        return ((TypedArray) this.f1371c).getInt(i4, i5);
    }

    public final Location q(String str) {
        try {
            if (((LocationManager) this.f1371c).isProviderEnabled(str)) {
                return ((LocationManager) this.f1371c).getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e4) {
            Log.d("TwilightManager", "Failed to get last known location", e4);
            return null;
        }
    }

    public final int r(int i4, int i5) {
        return ((TypedArray) this.f1371c).getResourceId(i4, i5);
    }

    public final String s(int i4) {
        return ((TypedArray) this.f1371c).getString(i4);
    }

    public final CharSequence t(int i4) {
        return ((TypedArray) this.f1371c).getText(i4);
    }

    public final String toString() {
        switch (this.f1369a) {
            case 3:
                String str = "[ ";
                if (((r.i) this.f1370b) != null) {
                    for (int i4 = 0; i4 < 9; i4++) {
                        str = str + ((r.i) this.f1370b).f4309j[i4] + " ";
                    }
                }
                return str + "] " + ((r.i) this.f1370b);
            default:
                return super.toString();
        }
    }

    public final boolean u(int i4) {
        return ((TypedArray) this.f1371c).hasValue(i4);
    }

    public final boolean v(int i4, t.d dVar, u.n nVar) {
        u.b bVar = (u.b) this.f1371c;
        int[] iArr = dVar.f4474p0;
        bVar.f4583a = iArr[0];
        bVar.f4584b = iArr[1];
        bVar.f4585c = dVar.r();
        ((u.b) this.f1371c).f4586d = dVar.l();
        u.b bVar2 = (u.b) this.f1371c;
        bVar2.f4591i = false;
        bVar2.f4592j = i4;
        boolean z3 = bVar2.f4583a == 3;
        boolean z4 = bVar2.f4584b == 3;
        boolean z5 = z3 && dVar.W > 0.0f;
        boolean z6 = z4 && dVar.W > 0.0f;
        int[] iArr2 = dVar.f4478t;
        if (z5 && iArr2[0] == 4) {
            bVar2.f4583a = 1;
        }
        if (z6 && iArr2[1] == 4) {
            bVar2.f4584b = 1;
        }
        nVar.b(dVar, bVar2);
        dVar.P(((u.b) this.f1371c).f4587e);
        dVar.M(((u.b) this.f1371c).f4588f);
        u.b bVar3 = (u.b) this.f1371c;
        dVar.E = bVar3.f4590h;
        dVar.J(bVar3.f4589g);
        u.b bVar4 = (u.b) this.f1371c;
        bVar4.f4592j = 0;
        return bVar4.f4591i;
    }

    public final void x() {
        ((TypedArray) this.f1371c).recycle();
    }

    public final void z(t.e eVar, int i4, int i5, int i6) {
        int i7 = eVar.f4446b0;
        int i8 = eVar.f4448c0;
        eVar.f4446b0 = 0;
        eVar.f4448c0 = 0;
        eVar.P(i5);
        eVar.M(i6);
        if (i7 < 0) {
            eVar.f4446b0 = 0;
        } else {
            eVar.f4446b0 = i7;
        }
        if (i8 < 0) {
            eVar.f4448c0 = 0;
        } else {
            eVar.f4448c0 = i8;
        }
        t.e eVar2 = (t.e) this.f1372d;
        eVar2.f4487t0 = i4;
        eVar2.S();
    }

    public c(r.g gVar, r.g gVar2) {
        this.f1369a = 3;
        this.f1372d = gVar;
        this.f1371c = gVar2;
    }

    public c(androidx.lifecycle.t0 t0Var, g2.e eVar, b1.b bVar) {
        this.f1369a = 8;
        g2.j.q(t0Var, "store");
        g2.j.q(bVar, "defaultCreationExtras");
        this.f1370b = t0Var;
        this.f1371c = eVar;
        this.f1372d = bVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(androidx.lifecycle.t0 t0Var, g2.e eVar) {
        this(t0Var, eVar, b1.a.f633b);
        this.f1369a = 8;
    }

    public c(File file) {
        this.f1369a = 5;
        this.f1370b = file;
        this.f1371c = new File(file.getPath() + ".new");
        this.f1372d = new File(file.getPath() + ".bak");
    }

    public c(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f1369a = 7;
        this.f1370b = uri;
        this.f1371c = clipDescription;
        this.f1372d = uri2;
    }

    public c(Runnable runnable) {
        this.f1369a = 6;
        this.f1371c = new CopyOnWriteArrayList();
        this.f1372d = new HashMap();
        this.f1370b = runnable;
    }

    public c(Context context, TypedArray typedArray) {
        this.f1369a = 2;
        this.f1370b = context;
        this.f1371c = typedArray;
    }

    public c(Context context, LocationManager locationManager) {
        this.f1369a = 1;
        this.f1372d = new u0();
        this.f1370b = context;
        this.f1371c = locationManager;
    }

    public c(t.e eVar) {
        this.f1369a = 4;
        this.f1370b = new ArrayList();
        this.f1371c = new u.b();
        this.f1372d = eVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(androidx.lifecycle.u0 u0Var, g2.e eVar) {
        b1.b bVarD;
        this.f1369a = 8;
        androidx.lifecycle.t0 t0VarF = u0Var.f();
        if (u0Var instanceof androidx.lifecycle.i) {
            bVarD = ((androidx.lifecycle.i) u0Var).d();
        } else {
            bVarD = b1.a.f633b;
        }
        this(t0VarF, eVar, bVarD);
    }

    public c(ArrayList arrayList, ArrayList arrayList2, HashMap map) {
        this.f1369a = 9;
        this.f1370b = arrayList;
        this.f1371c = arrayList2;
        this.f1372d = map;
    }
}
