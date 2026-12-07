package g2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h f2079m = new h(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f2080a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f2081b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f2082c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f2083d = new i();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f2084e = new a(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f2085f = new a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f2086g = new a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f2087h = new a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f2088i = e2.a.r();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f2089j = e2.a.r();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f2090k = e2.a.r();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f2091l = e2.a.r();

    public static k a(Context context, int i4, int i5, c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i4);
        if (i5 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i5);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(m1.a.f3528w);
        try {
            int i6 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i7 = typedArrayObtainStyledAttributes.getInt(3, i6);
            int i8 = typedArrayObtainStyledAttributes.getInt(4, i6);
            int i9 = typedArrayObtainStyledAttributes.getInt(2, i6);
            int i10 = typedArrayObtainStyledAttributes.getInt(1, i6);
            c cVarC = c(typedArrayObtainStyledAttributes, 5, cVar);
            c cVarC2 = c(typedArrayObtainStyledAttributes, 8, cVarC);
            c cVarC3 = c(typedArrayObtainStyledAttributes, 9, cVarC);
            c cVarC4 = c(typedArrayObtainStyledAttributes, 7, cVarC);
            c cVarC5 = c(typedArrayObtainStyledAttributes, 6, cVarC);
            k kVar = new k();
            j jVarQ = e2.a.q(i7);
            kVar.f2067a = jVarQ;
            k.b(jVarQ);
            kVar.f2071e = cVarC2;
            j jVarQ2 = e2.a.q(i8);
            kVar.f2068b = jVarQ2;
            k.b(jVarQ2);
            kVar.f2072f = cVarC3;
            j jVarQ3 = e2.a.q(i9);
            kVar.f2069c = jVarQ3;
            k.b(jVarQ3);
            kVar.f2073g = cVarC4;
            j jVarQ4 = e2.a.q(i10);
            kVar.f2070d = jVarQ4;
            k.b(jVarQ4);
            kVar.f2074h = cVarC5;
            return kVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static k b(Context context, AttributeSet attributeSet, int i4, int i5) {
        a aVar = new a(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m1.a.f3522q, i4, i5);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public static c c(TypedArray typedArray, int i4, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i4);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i5 = typedValuePeekValue.type;
        if (i5 == 5) {
            return new a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i5 == 6 ? new h(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public final boolean d(RectF rectF) {
        boolean z3 = this.f2091l.getClass().equals(e.class) && this.f2089j.getClass().equals(e.class) && this.f2088i.getClass().equals(e.class) && this.f2090k.getClass().equals(e.class);
        float fA = this.f2084e.a(rectF);
        return z3 && ((this.f2085f.a(rectF) > fA ? 1 : (this.f2085f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f2087h.a(rectF) > fA ? 1 : (this.f2087h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f2086g.a(rectF) > fA ? 1 : (this.f2086g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f2081b instanceof i) && (this.f2080a instanceof i) && (this.f2082c instanceof i) && (this.f2083d instanceof i));
    }

    public final k e() {
        k kVar = new k();
        kVar.f2067a = new i();
        kVar.f2068b = new i();
        kVar.f2069c = new i();
        kVar.f2070d = new i();
        kVar.f2071e = new a(0.0f);
        kVar.f2072f = new a(0.0f);
        kVar.f2073g = new a(0.0f);
        kVar.f2074h = new a(0.0f);
        kVar.f2075i = e2.a.r();
        kVar.f2076j = e2.a.r();
        kVar.f2077k = e2.a.r();
        kVar.f2067a = this.f2080a;
        kVar.f2068b = this.f2081b;
        kVar.f2069c = this.f2082c;
        kVar.f2070d = this.f2083d;
        kVar.f2071e = this.f2084e;
        kVar.f2072f = this.f2085f;
        kVar.f2073g = this.f2086g;
        kVar.f2074h = this.f2087h;
        kVar.f2075i = this.f2088i;
        kVar.f2076j = this.f2089j;
        kVar.f2077k = this.f2090k;
        kVar.f2078l = this.f2091l;
        return kVar;
    }
}
