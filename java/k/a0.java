package k;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements g0.c, k0.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2620c;

    public a0() {
        this.f2618a = 11;
    }

    public final File a(String str) {
        if (str != null && !j3.m.K0(str)) {
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
            String string = j3.m.c1(str).toString();
            linkedHashSet.add(string);
            linkedHashSet.add(j3.m.Q0("am:", j3.m.Q0("am-docs:", j3.m.Q0("amproj:", string))));
            Iterator it = t2.j.E0(linkedHashSet).iterator();
            while (it.hasNext()) {
                String strR0 = j3.m.R0((String) it.next());
                linkedHashSet.add(j3.m.X0(strR0, '/', strR0));
            }
            for (String str2 : linkedHashSet) {
                g2.j.n(str2);
                String lowerCase = j3.m.c1(str2).toString().toLowerCase(Locale.ROOT);
                g2.j.p(lowerCase, "toLowerCase(...)");
                if (lowerCase.length() != 0) {
                    File file = (File) ((HashMap) this.f2619b).get(lowerCase);
                    if (file != null) {
                        return file;
                    }
                    File file2 = (File) ((HashMap) this.f2620c).get(j3.m.a1(lowerCase, lowerCase));
                    if (file2 != null) {
                        return file2;
                    }
                }
            }
        }
        return null;
    }

    public final void b(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.b(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    @Override // g0.c
    public final void c() {
        ((Animator) this.f2619b).end();
    }

    public final void d(boolean z3) {
        z0.j0 j0Var = (z0.j0) this.f2620c;
        Context context = j0Var.f5137p.f5263g;
        z0.r rVar = j0Var.f5139r;
        if (rVar != null) {
            rVar.k().f5134m.d(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final void e(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.e(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final void f(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.f(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final void g(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.g(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final void h(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.h(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final void i(boolean z3) {
        z0.j0 j0Var = (z0.j0) this.f2620c;
        Context context = j0Var.f5137p.f5263g;
        z0.r rVar = j0Var.f5139r;
        if (rVar != null) {
            rVar.k().f5134m.i(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final void j(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.j(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final void k(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.k(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final void l(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.l(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[DONT_INVERT] */
    @Override // k0.t
    public final k0.h2 m(View view, k0.h2 h2Var) {
        boolean z3;
        a0.m mVar = (a0.m) this.f2619b;
        f1.p0 p0Var = (f1.p0) this.f2620c;
        int i4 = p0Var.f1768a;
        int i5 = p0Var.f1770c;
        int i6 = p0Var.f1771d;
        mVar.getClass();
        k0.f2 f2Var = h2Var.f3068a;
        d0.c cVarF = f2Var.f(7);
        d0.c cVarF2 = f2Var.f(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) mVar.f96b;
        bottomSheetBehavior.f804w = cVarF.f1214b;
        boolean zG = e2.a.G(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.f796o) {
            int iA = h2Var.a();
            bottomSheetBehavior.f803v = iA;
            paddingBottom = iA + i6;
        }
        boolean z4 = bottomSheetBehavior.f797p;
        int i7 = cVarF.f1213a;
        if (z4) {
            paddingLeft = (zG ? i5 : i4) + i7;
        }
        boolean z5 = bottomSheetBehavior.f798q;
        int i8 = cVarF.f1215c;
        if (z5) {
            if (!zG) {
                i4 = i5;
            }
            paddingRight = i4 + i8;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z6 = true;
        if (!bottomSheetBehavior.f800s || marginLayoutParams.leftMargin == i7) {
            z3 = false;
        } else {
            marginLayoutParams.leftMargin = i7;
            z3 = true;
        }
        if (!bottomSheetBehavior.f801t || marginLayoutParams.rightMargin == i8) {
            z6 = z3;
        } else {
            marginLayoutParams.rightMargin = i8;
        }
        if (bottomSheetBehavior.f802u) {
            int i9 = marginLayoutParams.topMargin;
            int i10 = cVarF.f1214b;
            if (i9 != i10) {
                marginLayoutParams.topMargin = i10;
            } else if (z6) {
            }
            view.setLayoutParams(marginLayoutParams);
        } else if (z6) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z7 = mVar.f95a;
        if (z7) {
            bottomSheetBehavior.f794m = cVarF2.f1216d;
        }
        if (bottomSheetBehavior.f796o || z7) {
            bottomSheetBehavior.P();
        }
        return h2Var;
    }

    public final void n(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.n(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final void o(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.o(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final void p(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.p(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final void q(boolean z3) {
        z0.r rVar = ((z0.j0) this.f2620c).f5139r;
        if (rVar != null) {
            rVar.k().f5134m.q(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2619b).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            if (!z3) {
                throw null;
            }
            throw null;
        }
    }

    public final KeyListener r(KeyListener keyListener) {
        return (keyListener instanceof NumberKeyListener) ^ true ? ((x0.b) this.f2620c).f4964a.r(keyListener) : keyListener;
    }

    public final void s(AttributeSet attributeSet, int i4) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f2619b).getContext().obtainStyledAttributes(attributeSet, e.a.f1330i, i4, 0);
        try {
            boolean z3 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            ((x0.b) this.f2620c).f4964a.o(z3);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final InputConnection t(InputConnection inputConnection, EditorInfo editorInfo) {
        x0.b bVar = (x0.b) this.f2620c;
        if (inputConnection != null) {
            return bVar.f4964a.s(inputConnection, editorInfo);
        }
        bVar.getClass();
        return null;
    }

    public final String toString() {
        switch (this.f2618a) {
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return "Bounds{lower=" + ((d0.c) this.f2619b) + " upper=" + ((d0.c) this.f2620c) + "}";
            default:
                return super.toString();
        }
    }

    public final void u(h0.g gVar) {
        int i4 = gVar.f2155b;
        if (i4 != 0) {
            ((Handler) this.f2620c).post(new a.h(i4, 3, this, (f.r0) this.f2619b));
        } else {
            f.r0 r0Var = (f.r0) this.f2619b;
            ((Handler) this.f2620c).post(new h0.a(this, r0Var, gVar.f2154a, 0));
        }
    }

    public final void v(int i4, int i5, int i6, int i7) {
        ((CardView) this.f2620c).f357d.set(i4, i5, i6, i7);
        Object obj = this.f2620c;
        super/*android.widget.FrameLayout*/.setPadding(i4 + ((CardView) obj).f356c.left, i5 + ((CardView) obj).f356c.top, i6 + ((CardView) obj).f356c.right, i7 + ((CardView) obj).f356c.bottom);
    }

    public /* synthetic */ a0(Object obj, int i4, Object obj2) {
        this.f2618a = i4;
        this.f2619b = obj;
        this.f2620c = obj2;
    }

    public /* synthetic */ a0(Object obj, Animator animator) {
        this.f2618a = 6;
        this.f2620c = obj;
        this.f2619b = animator;
    }

    public a0(TextView textView) {
        this.f2618a = 1;
        textView.getClass();
        this.f2619b = textView;
    }

    public a0(EditText editText) {
        this.f2618a = 0;
        this.f2619b = editText;
        this.f2620c = new x0.b(editText);
    }

    public a0(z0.j0 j0Var) {
        this.f2618a = 7;
        this.f2619b = new CopyOnWriteArrayList();
        this.f2620c = j0Var;
    }

    public a0(ArrayList arrayList, ArrayList arrayList2) {
        this.f2618a = 3;
        int size = arrayList.size();
        this.f2619b = new int[size];
        this.f2620c = new float[size];
        for (int i4 = 0; i4 < size; i4++) {
            ((int[]) this.f2619b)[i4] = ((Integer) arrayList.get(i4)).intValue();
            ((float[]) this.f2620c)[i4] = ((Float) arrayList2.get(i4)).floatValue();
        }
    }

    public a0(int i4, int i5) {
        this.f2618a = 3;
        this.f2619b = new int[]{i4, i5};
        this.f2620c = new float[]{0.0f, 1.0f};
    }

    public a0(int i4, int i5, int i6) {
        this.f2618a = 3;
        this.f2619b = new int[]{i4, i5, i6};
        this.f2620c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public a0(CardView cardView) {
        this.f2618a = 2;
        this.f2620c = cardView;
    }

    public a0(ArrayList arrayList) {
        this.f2618a = 12;
        this.f2619b = new HashMap();
        this.f2620c = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            HashMap map = (HashMap) this.f2619b;
            String name = file.getName();
            g2.j.p(name, "getName(...)");
            Locale locale = Locale.ROOT;
            String lowerCase = name.toLowerCase(locale);
            g2.j.p(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, file);
            HashMap map2 = (HashMap) this.f2620c;
            String name2 = file.getName();
            g2.j.p(name2, "getName(...)");
            String name3 = file.getName();
            g2.j.p(name3, "getName(...)");
            String lowerCase2 = j3.m.a1(name2, name3).toLowerCase(locale);
            g2.j.p(lowerCase2, "toLowerCase(...)");
            map2.put(lowerCase2, file);
        }
    }

    public a0(s1.e eVar, s1.e eVar2) {
        this.f2618a = 8;
        eVar.getClass();
        eVar2.getClass();
        if (0.0f > 0.0f) {
            throw new IllegalArgumentException();
        }
        this.f2619b = eVar;
        this.f2620c = eVar2;
    }
}
