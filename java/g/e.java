package g;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import k.x2;
import k1.p;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class e extends k {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f1942p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g2.j f1943q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1944r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1945s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1946t;

    public e(b bVar, Resources resources) {
        this.f1980e = 255;
        this.f1982g = -1;
        this.f1944r = -1;
        this.f1945s = -1;
        d(new b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    public static e e(Context context, Resources.Theme theme, Resources resources, AttributeSet attributeSet, XmlResourceParser xmlResourceParser) throws Throwable {
        int depth;
        int next;
        int next2;
        Context context2 = context;
        Resources.Theme theme2 = theme;
        Resources resources2 = resources;
        String name = xmlResourceParser.getName();
        if (!name.equals("animated-selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid animated-selector tag " + name);
        }
        e eVar = new e(null, null);
        TypedArray typedArrayS = d3.g.s(resources2, theme2, attributeSet, h.c.f2139a);
        int i4 = 1;
        eVar.setVisible(typedArrayS.getBoolean(1, true), true);
        b bVar = eVar.f1942p;
        bVar.f1952d |= h.b.b(typedArrayS);
        int i5 = 2;
        bVar.f1957i = typedArrayS.getBoolean(2, bVar.f1957i);
        int i6 = 3;
        bVar.f1960l = typedArrayS.getBoolean(3, bVar.f1960l);
        bVar.f1973y = typedArrayS.getInt(4, bVar.f1973y);
        bVar.f1974z = typedArrayS.getInt(5, bVar.f1974z);
        boolean z3 = false;
        eVar.setDither(typedArrayS.getBoolean(0, bVar.f1971w));
        g gVar = eVar.f1976a;
        if (resources2 != null) {
            gVar.f1950b = resources2;
            int i7 = resources.getDisplayMetrics().densityDpi;
            if (i7 == 0) {
                i7 = 160;
            }
            int i8 = gVar.f1951c;
            gVar.f1951c = i7;
            if (i8 != i7) {
                gVar.f1961m = false;
                gVar.f1958j = false;
            }
        } else {
            gVar.getClass();
        }
        typedArrayS.recycle();
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next3 = xmlResourceParser.next();
            if (next3 == i4 || ((depth = xmlResourceParser.getDepth()) < depth2 && next3 == i6)) {
                break;
            }
            if (next3 == i5 && depth <= depth2) {
                if (xmlResourceParser.getName().equals("item")) {
                    TypedArray typedArrayS2 = d3.g.s(resources2, theme2, attributeSet, h.c.f2140b);
                    int resourceId = typedArrayS2.getResourceId(z3 ? 1 : 0, z3 ? 1 : 0);
                    int resourceId2 = typedArrayS2.getResourceId(i4, -1);
                    Drawable drawableF = resourceId2 > 0 ? x2.d().f(context2, resourceId2) : null;
                    typedArrayS2.recycle();
                    int attributeCount = attributeSet.getAttributeCount();
                    int[] iArr = new int[attributeCount];
                    int i9 = z3 ? 1 : 0;
                    for (int i10 = i9 == true ? 1 : 0; i10 < attributeCount; i10++) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i10);
                        if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                            int i11 = (i9 == true ? 1 : 0) + 1;
                            if (!attributeSet.getAttributeBooleanValue(i10, z3)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr[i9 == true ? 1 : 0] = attributeNameResource;
                            i9 = i11;
                        }
                    }
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr, i9 == true ? 1 : 0);
                    if (drawableF == null) {
                        do {
                            next2 = xmlResourceParser.next();
                        } while (next2 == 4);
                        if (next2 != 2) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        if (xmlResourceParser.getName().equals("vector")) {
                            drawableF = new p();
                            drawableF.inflate(resources2, xmlResourceParser, attributeSet, theme2);
                        } else {
                            drawableF = h.b.a(resources2, xmlResourceParser, attributeSet, theme2);
                        }
                    }
                    if (drawableF == null) {
                        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                    b bVar2 = eVar.f1942p;
                    int iA = bVar2.a(drawableF);
                    bVar2.H[iA] = iArrTrimStateSet;
                    bVar2.J.d(iA, Integer.valueOf(resourceId));
                } else {
                    if (xmlResourceParser.getName().equals("transition")) {
                        TypedArray typedArrayS3 = d3.g.s(resources2, theme2, attributeSet, h.c.f2141c);
                        int resourceId3 = typedArrayS3.getResourceId(2, -1);
                        int resourceId4 = typedArrayS3.getResourceId(1, -1);
                        int resourceId5 = typedArrayS3.getResourceId(z3 ? 1 : 0, -1);
                        Drawable drawableF2 = resourceId5 > 0 ? x2.d().f(context2, resourceId5) : null;
                        boolean z4 = typedArrayS3.getBoolean(3, z3);
                        typedArrayS3.recycle();
                        if (drawableF2 == null) {
                            do {
                                next = xmlResourceParser.next();
                            } while (next == 4);
                            if (next != 2) {
                                throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                            }
                            if (xmlResourceParser.getName().equals("animated-vector")) {
                                drawableF2 = new k1.e(context2);
                                drawableF2.inflate(resources2, xmlResourceParser, attributeSet, theme2);
                            } else {
                                drawableF2 = h.b.a(resources2, xmlResourceParser, attributeSet, theme2);
                            }
                        }
                        if (drawableF2 == null) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        if (resourceId3 == -1 || resourceId4 == -1) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
                        }
                        b bVar3 = eVar.f1942p;
                        int iA2 = bVar3.a(drawableF2);
                        long j4 = resourceId3;
                        long j5 = resourceId4;
                        long j6 = (j4 << 32) | j5;
                        long j7 = z4 ? 8589934592L : 0L;
                        long j8 = iA2;
                        bVar3.I.a(j6, Long.valueOf(j8 | j7));
                        if (z4) {
                            bVar3.I.a((j5 << 32) | j4, Long.valueOf(j8 | 4294967296L | j7));
                        }
                        context2 = context;
                        theme2 = theme;
                        resources2 = resources;
                        i4 = 1;
                        z3 = false;
                    } else {
                        context2 = context;
                        theme2 = theme;
                        resources2 = resources;
                    }
                    i5 = 2;
                    i6 = 3;
                }
                i4 = 1;
                i5 = 2;
                i6 = 3;
            }
        }
        eVar.onStateChange(eVar.getState());
        return eVar;
    }

    @Override // g.h
    public final void d(b bVar) {
        this.f1976a = bVar;
        int i4 = this.f1982g;
        if (i4 >= 0) {
            Drawable drawableD = bVar.d(i4);
            this.f1978c = drawableD;
            if (drawableD != null) {
                b(drawableD);
            }
        }
        this.f1979d = null;
        this.f1989n = bVar;
        this.f1942p = bVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // g.h, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        g2.j jVar = this.f1943q;
        if (jVar != null) {
            jVar.I0();
            this.f1943q = null;
            c(this.f1944r);
            this.f1944r = -1;
            this.f1945s = -1;
        }
    }

    @Override // g.k, g.h, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f1946t) {
            super.mutate();
            b bVar = this.f1942p;
            bVar.I = bVar.I.clone();
            bVar.J = bVar.J.clone();
            this.f1946t = true;
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:62:0x011f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0125  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // g.k, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        b bVar;
        int iIntValue;
        int iIntValue2;
        g2.j aVar;
        b bVar2 = this.f1942p;
        int[][] iArr2 = bVar2.H;
        int i4 = bVar2.f1956h;
        boolean z3 = false;
        z3 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                i5 = -1;
                break;
            }
            if (StateSet.stateSetMatches(iArr2[i5], iArr)) {
                break;
            }
            i5++;
        }
        if (i5 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            int[][] iArr4 = bVar2.H;
            int i6 = bVar2.f1956h;
            i5 = 0;
            while (true) {
                if (i5 >= i6) {
                    i5 = -1;
                    break;
                }
                if (StateSet.stateSetMatches(iArr4[i5], iArr3)) {
                    break;
                }
                i5++;
            }
        }
        int i7 = this.f1982g;
        if (i5 != i7) {
            g2.j jVar = this.f1943q;
            int i8 = 1;
            if (jVar == null) {
                this.f1943q = null;
                this.f1945s = -1;
                this.f1944r = -1;
                bVar = this.f1942p;
                if (i7 < 0) {
                    bVar.getClass();
                    iIntValue = 0;
                } else {
                    iIntValue = ((Integer) bVar.J.c(i7, 0)).intValue();
                }
                if (i5 < 0) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = ((Integer) bVar.J.c(i5, 0)).intValue();
                }
                if (iIntValue2 == 0 && iIntValue != 0) {
                    int i9 = b.K;
                    long j4 = ((long) iIntValue2) | (((long) iIntValue) << 32);
                    int iLongValue = (int) ((Long) bVar.I.e(j4, -1L)).longValue();
                    if (iLongValue >= 0) {
                        boolean z4 = (((Long) bVar.I.e(j4, -1L)).longValue() & 8589934592L) != 0;
                        c(iLongValue);
                        Drawable drawable = this.f1978c;
                        if (drawable instanceof AnimationDrawable) {
                            aVar = new c((AnimationDrawable) drawable, (((Long) bVar.I.e(j4, -1L)).longValue() & 4294967296L) != 0, z4);
                        } else if (drawable instanceof k1.e) {
                            aVar = new a((k1.e) drawable, i8);
                        } else if (drawable instanceof Animatable) {
                            aVar = new a((Animatable) drawable, false ? 1 : 0);
                        } else if (c(i5)) {
                            z3 = true;
                        }
                        aVar.H0();
                        this.f1943q = aVar;
                        this.f1945s = i7;
                        this.f1944r = i5;
                        z3 = true;
                    } else if (c(i5)) {
                        z3 = true;
                    }
                } else if (c(i5)) {
                    z3 = true;
                }
            } else {
                if (i5 != this.f1944r) {
                    if (i5 == this.f1945s && jVar.j()) {
                        jVar.C0();
                        this.f1944r = this.f1945s;
                        this.f1945s = i5;
                    } else {
                        i7 = this.f1944r;
                        jVar.I0();
                        this.f1943q = null;
                        this.f1945s = -1;
                        this.f1944r = -1;
                        bVar = this.f1942p;
                        if (i7 < 0) {
                            bVar.getClass();
                            iIntValue = 0;
                        } else {
                            iIntValue = ((Integer) bVar.J.c(i7, 0)).intValue();
                        }
                        if (i5 < 0) {
                            iIntValue2 = 0;
                        } else {
                            iIntValue2 = ((Integer) bVar.J.c(i5, 0)).intValue();
                        }
                        if (iIntValue2 == 0) {
                            if (c(i5)) {
                            }
                        } else if (c(i5)) {
                        }
                    }
                }
                z3 = true;
            }
        }
        Drawable drawable2 = this.f1978c;
        return drawable2 != null ? z3 | (drawable2.setState(iArr) ? 1 : 0) : z3;
    }

    @Override // g.h, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z4) {
        boolean visible = super.setVisible(z3, z4);
        g2.j jVar = this.f1943q;
        if (jVar != null && (visible || z4)) {
            if (z3) {
                jVar.H0();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
