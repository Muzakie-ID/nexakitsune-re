package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import c.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import t.a;
import t.d;
import t.e;
import t.h;
import t.j;
import t.l;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;
import top.niunaijun.blackbox.proxy.ProxyManifest;
import u.i;
import u.m;
import u.p;
import w.c;
import w.f;
import w.g;
import w.n;
import w.o;
import w.r;
import w.s;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static s f360r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f371k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f372l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap f373m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final SparseArray f374n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final u.n f375o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f376p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f377q;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f361a = new SparseArray();
        this.f362b = new ArrayList(4);
        this.f363c = new e();
        this.f364d = 0;
        this.f365e = 0;
        this.f366f = Integer.MAX_VALUE;
        this.f367g = Integer.MAX_VALUE;
        this.f368h = true;
        this.f369i = 257;
        this.f370j = null;
        this.f371k = null;
        this.f372l = -1;
        this.f373m = new HashMap();
        this.f374n = new SparseArray();
        this.f375o = new u.n(this, this);
        this.f376p = 0;
        this.f377q = 0;
        i(attributeSet, 0);
    }

    public static w.e g() {
        w.e eVar = new w.e(-2, -2);
        eVar.f4792a = -1;
        eVar.f4794b = -1;
        eVar.f4796c = -1.0f;
        eVar.f4798d = true;
        eVar.f4800e = -1;
        eVar.f4802f = -1;
        eVar.f4804g = -1;
        eVar.f4806h = -1;
        eVar.f4808i = -1;
        eVar.f4810j = -1;
        eVar.f4812k = -1;
        eVar.f4814l = -1;
        eVar.f4816m = -1;
        eVar.f4818n = -1;
        eVar.f4820o = -1;
        eVar.f4822p = -1;
        eVar.f4824q = 0;
        eVar.f4825r = 0.0f;
        eVar.f4826s = -1;
        eVar.f4827t = -1;
        eVar.f4828u = -1;
        eVar.f4829v = -1;
        eVar.f4830w = Integer.MIN_VALUE;
        eVar.f4831x = Integer.MIN_VALUE;
        eVar.f4832y = Integer.MIN_VALUE;
        eVar.f4833z = Integer.MIN_VALUE;
        eVar.A = Integer.MIN_VALUE;
        eVar.B = Integer.MIN_VALUE;
        eVar.C = Integer.MIN_VALUE;
        eVar.D = 0;
        eVar.E = 0.5f;
        eVar.F = 0.5f;
        eVar.G = null;
        eVar.H = -1.0f;
        eVar.I = -1.0f;
        eVar.J = 0;
        eVar.K = 0;
        eVar.L = 0;
        eVar.M = 0;
        eVar.N = 0;
        eVar.O = 0;
        eVar.P = 0;
        eVar.Q = 0;
        eVar.R = 1.0f;
        eVar.S = 1.0f;
        eVar.T = -1;
        eVar.U = -1;
        eVar.V = -1;
        eVar.W = false;
        eVar.X = false;
        eVar.Y = null;
        eVar.Z = 0;
        eVar.f4793a0 = true;
        eVar.f4795b0 = true;
        eVar.f4797c0 = false;
        eVar.f4799d0 = false;
        eVar.f4801e0 = false;
        eVar.f4803f0 = -1;
        eVar.f4805g0 = -1;
        eVar.f4807h0 = -1;
        eVar.f4809i0 = -1;
        eVar.f4811j0 = Integer.MIN_VALUE;
        eVar.f4813k0 = Integer.MIN_VALUE;
        eVar.f4815l0 = 0.5f;
        eVar.f4823p0 = new d();
        return eVar;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static s getSharedValues() {
        if (f360r == null) {
            s sVar = new s();
            new SparseIntArray();
            new HashMap();
            f360r = sVar;
        }
        return f360r;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof w.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f362b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                ((c) arrayList.get(i4)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i6 = Integer.parseInt(strArrSplit[0]);
                        int i7 = Integer.parseInt(strArrSplit[1]);
                        int i8 = Integer.parseInt(strArrSplit[2]);
                        int i9 = (int) ((i6 / 1080.0f) * width);
                        int i10 = (int) ((i7 / 1920.0f) * height);
                        int i11 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f4 = i9;
                        float f5 = i10;
                        float f6 = i9 + ((int) ((i8 / 1080.0f) * width));
                        canvas.drawLine(f4, f5, f6, f5, paint);
                        float f7 = i10 + i11;
                        canvas.drawLine(f6, f5, f6, f7, paint);
                        canvas.drawLine(f6, f7, f4, f7, paint);
                        canvas.drawLine(f4, f7, f4, f5, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f4, f5, f6, f7, paint);
                        canvas.drawLine(f4, f7, f6, f5, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f368h = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        w.e eVar = new w.e(context, attributeSet);
        eVar.f4792a = -1;
        eVar.f4794b = -1;
        eVar.f4796c = -1.0f;
        eVar.f4798d = true;
        eVar.f4800e = -1;
        eVar.f4802f = -1;
        eVar.f4804g = -1;
        eVar.f4806h = -1;
        eVar.f4808i = -1;
        eVar.f4810j = -1;
        eVar.f4812k = -1;
        eVar.f4814l = -1;
        eVar.f4816m = -1;
        eVar.f4818n = -1;
        eVar.f4820o = -1;
        eVar.f4822p = -1;
        eVar.f4824q = 0;
        eVar.f4825r = 0.0f;
        eVar.f4826s = -1;
        eVar.f4827t = -1;
        eVar.f4828u = -1;
        eVar.f4829v = -1;
        eVar.f4830w = Integer.MIN_VALUE;
        eVar.f4831x = Integer.MIN_VALUE;
        eVar.f4832y = Integer.MIN_VALUE;
        eVar.f4833z = Integer.MIN_VALUE;
        eVar.A = Integer.MIN_VALUE;
        eVar.B = Integer.MIN_VALUE;
        eVar.C = Integer.MIN_VALUE;
        eVar.D = 0;
        eVar.E = 0.5f;
        eVar.F = 0.5f;
        eVar.G = null;
        eVar.H = -1.0f;
        eVar.I = -1.0f;
        eVar.J = 0;
        eVar.K = 0;
        eVar.L = 0;
        eVar.M = 0;
        eVar.N = 0;
        eVar.O = 0;
        eVar.P = 0;
        eVar.Q = 0;
        eVar.R = 1.0f;
        eVar.S = 1.0f;
        eVar.T = -1;
        eVar.U = -1;
        eVar.V = -1;
        eVar.W = false;
        eVar.X = false;
        eVar.Y = null;
        eVar.Z = 0;
        eVar.f4793a0 = true;
        eVar.f4795b0 = true;
        eVar.f4797c0 = false;
        eVar.f4799d0 = false;
        eVar.f4801e0 = false;
        eVar.f4803f0 = -1;
        eVar.f4805g0 = -1;
        eVar.f4807h0 = -1;
        eVar.f4809i0 = -1;
        eVar.f4811j0 = Integer.MIN_VALUE;
        eVar.f4813k0 = Integer.MIN_VALUE;
        eVar.f4815l0 = 0.5f;
        eVar.f4823p0 = new d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f4937b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i4);
            int i5 = w.d.f4791a.get(index);
            switch (i5) {
                case 1:
                    eVar.V = typedArrayObtainStyledAttributes.getInt(index, eVar.V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4822p);
                    eVar.f4822p = resourceId;
                    if (resourceId == -1) {
                        eVar.f4822p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    eVar.f4824q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f4824q);
                    break;
                case 4:
                    float f4 = typedArrayObtainStyledAttributes.getFloat(index, eVar.f4825r) % 360.0f;
                    eVar.f4825r = f4;
                    if (f4 < 0.0f) {
                        eVar.f4825r = (360.0f - f4) % 360.0f;
                    }
                    break;
                case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                    eVar.f4792a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.f4792a);
                    break;
                case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                    eVar.f4794b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.f4794b);
                    break;
                case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                    eVar.f4796c = typedArrayObtainStyledAttributes.getFloat(index, eVar.f4796c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4800e);
                    eVar.f4800e = resourceId2;
                    if (resourceId2 == -1) {
                        eVar.f4800e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4802f);
                    eVar.f4802f = resourceId3;
                    if (resourceId3 == -1) {
                        eVar.f4802f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case JarConfig.MAX_CACHE_SIZE /* 10 */:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4804g);
                    eVar.f4804g = resourceId4;
                    if (resourceId4 == -1) {
                        eVar.f4804g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4806h);
                    eVar.f4806h = resourceId5;
                    if (resourceId5 == -1) {
                        eVar.f4806h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4808i);
                    eVar.f4808i = resourceId6;
                    if (resourceId6 == -1) {
                        eVar.f4808i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4810j);
                    eVar.f4810j = resourceId7;
                    if (resourceId7 == -1) {
                        eVar.f4810j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4812k);
                    eVar.f4812k = resourceId8;
                    if (resourceId8 == -1) {
                        eVar.f4812k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4814l);
                    eVar.f4814l = resourceId9;
                    if (resourceId9 == -1) {
                        eVar.f4814l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4816m);
                    eVar.f4816m = resourceId10;
                    if (resourceId10 == -1) {
                        eVar.f4816m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4826s);
                    eVar.f4826s = resourceId11;
                    if (resourceId11 == -1) {
                        eVar.f4826s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4827t);
                    eVar.f4827t = resourceId12;
                    if (resourceId12 == -1) {
                        eVar.f4827t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4828u);
                    eVar.f4828u = resourceId13;
                    if (resourceId13 == -1) {
                        eVar.f4828u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4829v);
                    eVar.f4829v = resourceId14;
                    if (resourceId14 == -1) {
                        eVar.f4829v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    eVar.f4830w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f4830w);
                    break;
                case 22:
                    eVar.f4831x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f4831x);
                    break;
                case 23:
                    eVar.f4832y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f4832y);
                    break;
                case 24:
                    eVar.f4833z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f4833z);
                    break;
                case 25:
                    eVar.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.A);
                    break;
                case 26:
                    eVar.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.B);
                    break;
                case 27:
                    eVar.W = typedArrayObtainStyledAttributes.getBoolean(index, eVar.W);
                    break;
                case 28:
                    eVar.X = typedArrayObtainStyledAttributes.getBoolean(index, eVar.X);
                    break;
                case 29:
                    eVar.E = typedArrayObtainStyledAttributes.getFloat(index, eVar.E);
                    break;
                case 30:
                    eVar.F = typedArrayObtainStyledAttributes.getFloat(index, eVar.F);
                    break;
                case 31:
                    int i6 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    eVar.L = i6;
                    if (i6 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i7 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    eVar.M = i7;
                    if (i7 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        eVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.N) == -2) {
                            eVar.N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        eVar.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.P) == -2) {
                            eVar.P = -2;
                        }
                    }
                    break;
                case 35:
                    eVar.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, eVar.R));
                    eVar.L = 2;
                    break;
                case 36:
                    try {
                        eVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.O) == -2) {
                            eVar.O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        eVar.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.Q) == -2) {
                            eVar.Q = -2;
                        }
                    }
                    break;
                case 38:
                    eVar.S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, eVar.S));
                    eVar.M = 2;
                    break;
                default:
                    switch (i5) {
                        case 44:
                            n.h(eVar, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            eVar.H = typedArrayObtainStyledAttributes.getFloat(index, eVar.H);
                            break;
                        case 46:
                            eVar.I = typedArrayObtainStyledAttributes.getFloat(index, eVar.I);
                            break;
                        case 47:
                            eVar.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            eVar.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            eVar.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.T);
                            break;
                        case ProxyManifest.FREE_COUNT /* 50 */:
                            eVar.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.U);
                            break;
                        case 51:
                            eVar.Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4818n);
                            eVar.f4818n = resourceId15;
                            if (resourceId15 == -1) {
                                eVar.f4818n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f4820o);
                            eVar.f4820o = resourceId16;
                            if (resourceId16 == -1) {
                                eVar.f4820o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            eVar.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.D);
                            break;
                        case 55:
                            eVar.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.C);
                            break;
                        default:
                            switch (i5) {
                                case 64:
                                    n.g(eVar, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    n.g(eVar, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    eVar.Z = typedArrayObtainStyledAttributes.getInt(index, eVar.Z);
                                    break;
                                case 67:
                                    eVar.f4798d = typedArrayObtainStyledAttributes.getBoolean(index, eVar.f4798d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        eVar.a();
        return eVar;
    }

    public int getMaxHeight() {
        return this.f367g;
    }

    public int getMaxWidth() {
        return this.f366f;
    }

    public int getMinHeight() {
        return this.f365e;
    }

    public int getMinWidth() {
        return this.f364d;
    }

    public int getOptimizationLevel() {
        return this.f363c.D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        e eVar = this.f363c;
        if (eVar.f4461j == null) {
            int id2 = getId();
            if (id2 != -1) {
                eVar.f4461j = getContext().getResources().getResourceEntryName(id2);
            } else {
                eVar.f4461j = "parent";
            }
        }
        if (eVar.f4458h0 == null) {
            eVar.f4458h0 = eVar.f4461j;
            Log.v("ConstraintLayout", " setDebugName " + eVar.f4458h0);
        }
        for (d dVar : eVar.f4531q0) {
            View view = (View) dVar.f4454f0;
            if (view != null) {
                if (dVar.f4461j == null && (id = view.getId()) != -1) {
                    dVar.f4461j = getContext().getResources().getResourceEntryName(id);
                }
                if (dVar.f4458h0 == null) {
                    dVar.f4458h0 = dVar.f4461j;
                    Log.v("ConstraintLayout", " setDebugName " + dVar.f4458h0);
                }
            }
        }
        eVar.o(sb);
        return sb.toString();
    }

    public final d h(View view) {
        if (view == this) {
            return this.f363c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof w.e) {
            return ((w.e) view.getLayoutParams()).f4823p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof w.e) {
            return ((w.e) view.getLayoutParams()).f4823p0;
        }
        return null;
    }

    public final void i(AttributeSet attributeSet, int i4) {
        e eVar = this.f363c;
        eVar.f4454f0 = this;
        u.n nVar = this.f375o;
        eVar.f4488u0 = nVar;
        eVar.f4486s0.f4600f = nVar;
        this.f361a.put(getId(), this);
        this.f370j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.f4937b, i4, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == 16) {
                    this.f364d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f364d);
                } else if (index == 17) {
                    this.f365e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f365e);
                } else if (index == 14) {
                    this.f366f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f366f);
                } else if (index == 15) {
                    this.f367g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f367g);
                } else if (index == 113) {
                    this.f369i = typedArrayObtainStyledAttributes.getInt(index, this.f369i);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            j(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f371k = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        n nVar2 = new n();
                        this.f370j = nVar2;
                        nVar2.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f370j = null;
                    }
                    this.f372l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        eVar.D0 = this.f369i;
        r.d.f4276p = eVar.X(512);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0071  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void j(int i4) {
        Context context = getContext();
        g gVar = new g();
        gVar.f4839a = new SparseArray();
        gVar.f4840b = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i4);
        try {
            int eventType = xml.getEventType();
            k kVar = null;
            while (true) {
                byte b4 = 1;
                if (eventType != 1) {
                    if (eventType == 0) {
                        xml.getName();
                    } else if (eventType == 2) {
                        String name = xml.getName();
                        switch (name.hashCode()) {
                            case -1349929691:
                                if (!name.equals("ConstraintSet")) {
                                    b4 = -1;
                                } else {
                                    b4 = 4;
                                }
                                break;
                            case 80204913:
                                if (!name.equals("State")) {
                                    b4 = -1;
                                } else {
                                    b4 = 2;
                                }
                                break;
                            case 1382829617:
                                if (!name.equals("StateSet")) {
                                    b4 = -1;
                                }
                                break;
                            case 1657696882:
                                if (!name.equals("layoutDescription")) {
                                    b4 = -1;
                                } else {
                                    b4 = 0;
                                }
                                break;
                            case 1901439077:
                                if (!name.equals("Variant")) {
                                    b4 = -1;
                                } else {
                                    b4 = 3;
                                }
                                break;
                            default:
                                b4 = -1;
                                break;
                        }
                        if (b4 == 2) {
                            kVar = new k(context, xml);
                            gVar.f4839a.put(kVar.f697a, kVar);
                        } else if (b4 == 3) {
                            f fVar = new f(context, xml);
                            if (kVar != null) {
                                ((ArrayList) kVar.f699c).add(fVar);
                            }
                        } else if (b4 == 4) {
                            gVar.a(context, xml);
                        }
                    }
                    eventType = xml.next();
                }
                this.f371k = gVar;
                return;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e5) {
            e5.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:161:0x0308  */
    /* JADX WARN: Code duplicated, block: B:163:0x030b  */
    /* JADX WARN: Code duplicated, block: B:168:0x032d  */
    /* JADX WARN: Code duplicated, block: B:177:0x034a  */
    /* JADX WARN: Code duplicated, block: B:288:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:408:0x0379 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x04db A[SYNTHETIC] */
    public final void k(e eVar, int i4, int i5, int i6) {
        int iMin;
        int iMax;
        int iMin2;
        int iMax2;
        int i7;
        int i8;
        boolean z3;
        u.n nVar;
        int i9;
        int i10;
        boolean zV;
        int i11;
        e eVar2;
        int i12;
        u.n nVar2;
        u.n nVar3;
        boolean z4;
        u.k kVar;
        m mVar;
        int i13;
        int i14;
        int i15;
        boolean zV2;
        int i16;
        int i17;
        int[] iArr;
        int i18;
        int i19;
        boolean z5;
        Iterator it;
        boolean z6;
        p pVar;
        e eVar3 = eVar;
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        int mode2 = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i6);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i20 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        u.n nVar4 = this.f375o;
        nVar4.f4622a = iMax3;
        nVar4.f4623b = iMax4;
        nVar4.f4624c = paddingWidth;
        nVar4.f4625d = i20;
        nVar4.f4626e = i5;
        nVar4.f4627f = i6;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        int i21 = 1;
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            iMax5 = iMax6;
        }
        int i22 = size - paddingWidth;
        int i23 = size2 - i20;
        int i24 = nVar4.f4625d;
        int i25 = nVar4.f4624c;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax = Math.max(0, this.f364d);
                iMin = iMax;
            } else {
                iMin = i22;
            }
            i21 = 2;
        } else if (mode == 0) {
            if (childCount == 0) {
                iMax = Math.max(0, this.f364d);
                iMin = iMax;
            } else {
                iMin = 0;
            }
            i21 = 2;
        } else if (mode != 1073741824) {
            iMin = 0;
        } else {
            iMin = Math.min(this.f366f - i25, i22);
            i21 = 1;
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.f365e);
                iMin2 = iMax2;
            } else {
                iMin2 = i23;
            }
            i7 = 2;
        } else if (mode2 != 0) {
            iMin2 = mode2 != 1073741824 ? 0 : Math.min(this.f367g - i24, i23);
            i7 = 1;
        } else {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.f365e);
                iMin2 = iMax2;
            } else {
                iMin2 = 0;
            }
            i7 = 2;
        }
        int iR = eVar.r();
        u.e eVar4 = eVar3.f4486s0;
        int i26 = iMin;
        if (i26 != iR || iMin2 != eVar.l()) {
            eVar4.f4597c = true;
        }
        eVar3.Y = 0;
        eVar3.Z = 0;
        int i27 = this.f366f - i25;
        int[] iArr2 = eVar3.C;
        iArr2[0] = i27;
        iArr2[1] = this.f367g - i24;
        eVar3.f4446b0 = 0;
        eVar3.f4448c0 = 0;
        eVar3.N(i21);
        eVar3.P(i26);
        eVar3.O(i7);
        eVar3.M(iMin2);
        int i28 = this.f364d - i25;
        if (i28 < 0) {
            eVar3.f4446b0 = 0;
        } else {
            eVar3.f4446b0 = i28;
        }
        int i29 = this.f365e - i24;
        if (i29 < 0) {
            eVar3.f4448c0 = 0;
        } else {
            eVar3.f4448c0 = i29;
        }
        eVar3.f4491x0 = iMax5;
        eVar3.f4492y0 = iMax3;
        f.c cVar = eVar3.f4485r0;
        cVar.getClass();
        u.n nVar5 = eVar3.f4488u0;
        int size3 = eVar3.f4531q0.size();
        int iR2 = eVar.r();
        int iL = eVar.l();
        boolean zB = t.k.b(i4, 128);
        boolean z7 = zB || t.k.b(i4, 64);
        if (z7) {
            int i30 = 0;
            while (true) {
                if (i30 < size3) {
                    d dVar = (d) eVar3.f4531q0.get(i30);
                    int[] iArr3 = dVar.f4474p0;
                    boolean z8 = (iArr3[0] == 3) && (iArr3[1] == 3) && dVar.W > 0.0f;
                    if ((dVar.y() && z8) || ((dVar.z() && z8) || (dVar instanceof t.g) || dVar.y() || dVar.z())) {
                        i8 = 1073741824;
                        z7 = false;
                    } else {
                        i30++;
                    }
                } else {
                    i8 = 1073741824;
                }
            }
        } else {
            i8 = 1073741824;
        }
        boolean z9 = ((mode == i8 && mode2 == i8) || zB) & z7;
        if (z9) {
            int iMin3 = Math.min(iArr2[0], i22);
            int iMin4 = Math.min(iArr2[1], i23);
            if (mode == 1073741824 && eVar.r() != iMin3) {
                eVar3.P(iMin3);
                eVar3.f4486s0.f4596b = true;
            }
            if (mode2 == 1073741824 && eVar.l() != iMin4) {
                eVar3.M(iMin4);
                eVar3.f4486s0.f4596b = true;
            }
            if (mode == 1073741824 && mode2 == 1073741824) {
                boolean z10 = zB & true;
                boolean z11 = eVar4.f4596b;
                e eVar5 = eVar4.f4595a;
                if (z11 || eVar4.f4597c) {
                    for (d dVar2 : eVar5.f4531q0) {
                        dVar2.i();
                        dVar2.f4443a = false;
                        dVar2.f4449d.n();
                        dVar2.f4451e.m();
                    }
                    i16 = 0;
                    eVar5.i();
                    eVar5.f4443a = false;
                    eVar5.f4449d.n();
                    eVar5.f4451e.m();
                    eVar4.f4597c = false;
                } else {
                    i16 = 0;
                }
                eVar4.b(eVar4.f4598d);
                eVar5.Y = i16;
                eVar5.Z = i16;
                int iK = eVar5.k(i16);
                int iK2 = eVar5.k(1);
                if (eVar4.f4596b) {
                    eVar4.c();
                }
                int iS = eVar5.s();
                int iT = eVar5.t();
                z3 = z9;
                eVar5.f4449d.f4643h.d(iS);
                eVar5.f4451e.f4643h.d(iT);
                eVar4.g();
                ArrayList<p> arrayList = eVar4.f4599e;
                nVar = nVar5;
                if (iK == 2 || iK2 == 2) {
                    if (z10) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (!((p) it2.next()).k()) {
                                z10 = false;
                                break;
                            }
                        }
                    }
                    if (z10 && iK == 2) {
                        eVar5.N(1);
                        eVar5.P(eVar4.d(eVar5, 0));
                        eVar5.f4449d.f4640e.d(eVar5.r());
                    }
                    if (z10 && iK2 == 2) {
                        i17 = 1;
                        eVar5.O(1);
                        eVar5.M(eVar4.d(eVar5, 1));
                        eVar5.f4451e.f4640e.d(eVar5.l());
                    }
                    iArr = eVar5.f4474p0;
                    i9 = iL;
                    i18 = iArr[0];
                    if (i18 != i17 || i18 == 4) {
                        int iR3 = eVar5.r() + iS;
                        eVar5.f4449d.f4644i.d(iR3);
                        eVar5.f4449d.f4640e.d(iR3 - iS);
                        eVar4.g();
                        i19 = iArr[1];
                        if (i19 != 1 || i19 == 4) {
                            int iL2 = eVar5.l() + iT;
                            eVar5.f4451e.f4644i.d(iL2);
                            eVar5.f4451e.f4640e.d(iL2 - iT);
                        }
                        eVar4.g();
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    for (p pVar2 : arrayList) {
                        if (pVar2.f4637b == eVar5 || pVar2.f4642g) {
                            pVar2.e();
                        }
                    }
                    it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z6 = true;
                            break;
                        }
                        pVar = (p) it.next();
                        if (!z5 || pVar.f4637b != eVar5) {
                            if (pVar.f4643h.f4612j || ((!pVar.f4644i.f4612j && !(pVar instanceof i)) || (!pVar.f4640e.f4612j && !(pVar instanceof u.c) && !(pVar instanceof i)))) {
                                z6 = false;
                                break;
                            }
                        }
                    }
                    eVar5.N(iK);
                    eVar5.O(iK2);
                    zV = z6;
                    i14 = 1073741824;
                    i10 = 2;
                } else {
                    iR2 = iR2;
                }
                i17 = 1;
                iArr = eVar5.f4474p0;
                i9 = iL;
                i18 = iArr[0];
                if (i18 != i17) {
                    int iR4 = eVar5.r() + iS;
                    eVar5.f4449d.f4644i.d(iR4);
                    eVar5.f4449d.f4640e.d(iR4 - iS);
                    eVar4.g();
                    i19 = iArr[1];
                    if (i19 != 1) {
                        int iL3 = eVar5.l() + iT;
                        eVar5.f4451e.f4644i.d(iL3);
                        eVar5.f4451e.f4640e.d(iL3 - iT);
                    } else {
                        int iL4 = eVar5.l() + iT;
                        eVar5.f4451e.f4644i.d(iL4);
                        eVar5.f4451e.f4640e.d(iL4 - iT);
                    }
                    eVar4.g();
                    z5 = true;
                } else {
                    int iR5 = eVar5.r() + iS;
                    eVar5.f4449d.f4644i.d(iR5);
                    eVar5.f4449d.f4640e.d(iR5 - iS);
                    eVar4.g();
                    i19 = iArr[1];
                    if (i19 != 1) {
                        int iL5 = eVar5.l() + iT;
                        eVar5.f4451e.f4644i.d(iL5);
                        eVar5.f4451e.f4640e.d(iL5 - iT);
                    } else {
                        int iL6 = eVar5.l() + iT;
                        eVar5.f4451e.f4644i.d(iL6);
                        eVar5.f4451e.f4640e.d(iL6 - iT);
                    }
                    eVar4.g();
                    z5 = true;
                }
                while (r8.hasNext()) {
                    if (pVar2.f4637b == eVar5) {
                    }
                    pVar2.e();
                }
                it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        z6 = true;
                        break;
                    }
                    pVar = (p) it.next();
                    if (!z5) {
                    }
                    if (pVar.f4643h.f4612j) {
                    }
                    z6 = false;
                    break;
                }
                eVar5.N(iK);
                eVar5.O(iK2);
                zV = z6;
                i14 = 1073741824;
                i10 = 2;
            } else {
                z3 = z9;
                nVar = nVar5;
                iR2 = iR2;
                i9 = iL;
                boolean z12 = eVar4.f4596b;
                e eVar6 = eVar4.f4595a;
                if (z12) {
                    for (d dVar3 : eVar6.f4531q0) {
                        dVar3.i();
                        dVar3.f4443a = false;
                        u.k kVar2 = dVar3.f4449d;
                        kVar2.f4640e.f4612j = false;
                        kVar2.f4642g = false;
                        kVar2.n();
                        m mVar2 = dVar3.f4451e;
                        mVar2.f4640e.f4612j = false;
                        mVar2.f4642g = false;
                        mVar2.m();
                    }
                    i13 = 0;
                    eVar6.i();
                    eVar6.f4443a = false;
                    u.k kVar3 = eVar6.f4449d;
                    kVar3.f4640e.f4612j = false;
                    kVar3.f4642g = false;
                    kVar3.n();
                    m mVar3 = eVar6.f4451e;
                    mVar3.f4640e.f4612j = false;
                    mVar3.f4642g = false;
                    mVar3.m();
                    eVar4.c();
                } else {
                    i13 = 0;
                }
                eVar4.b(eVar4.f4598d);
                eVar6.Y = i13;
                eVar6.Z = i13;
                eVar6.f4449d.f4643h.d(i13);
                eVar6.f4451e.f4643h.d(i13);
                i14 = 1073741824;
                if (mode == 1073741824) {
                    i15 = 1;
                    zV2 = eVar3.V(i13, zB) & true;
                    i10 = 1;
                } else {
                    i15 = 1;
                    zV2 = true;
                    i10 = 0;
                }
                if (mode2 == 1073741824) {
                    zV = zV2 & eVar3.V(i15, zB);
                    i10++;
                } else {
                    zV = zV2;
                }
            }
            if (zV) {
                eVar3.Q(mode == i14, mode2 == i14);
            }
        } else {
            z3 = z9;
            nVar = nVar5;
            iR2 = iR2;
            i9 = iL;
            i10 = 0;
            zV = false;
        }
        if (zV && i10 == 2) {
            return;
        }
        int i31 = eVar3.D0;
        if (size3 > 0) {
            int size4 = eVar3.f4531q0.size();
            boolean zX = eVar3.X(64);
            u.n nVar6 = eVar3.f4488u0;
            for (int i32 = 0; i32 < size4; i32++) {
                d dVar4 = (d) eVar3.f4531q0.get(i32);
                if (!(dVar4 instanceof h) && !(dVar4 instanceof a) && !dVar4.F && (!zX || (kVar = dVar4.f4449d) == null || (mVar = dVar4.f4451e) == null || !kVar.f4640e.f4612j || !mVar.f4640e.f4612j)) {
                    int iK3 = dVar4.k(0);
                    int iK4 = dVar4.k(1);
                    boolean z13 = iK3 == 3 && dVar4.f4476r != 1 && iK4 == 3 && dVar4.f4477s != 1;
                    if (!z13 && eVar3.X(1) && !(dVar4 instanceof t.g)) {
                        if (iK3 == 3 && dVar4.f4476r == 0 && iK4 != 3 && !dVar4.y()) {
                            z13 = true;
                        }
                        if (iK4 == 3 && dVar4.f4477s == 0 && iK3 != 3 && !dVar4.y()) {
                            z13 = true;
                        }
                        if (iK3 == 3 || iK4 == 3) {
                            if (dVar4.W > 0.0f) {
                            }
                        }
                        if (z13) {
                            cVar.v(0, dVar4, nVar6);
                        }
                    }
                    if (z13) {
                        cVar.v(0, dVar4, nVar6);
                    }
                }
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) nVar6.f4628g;
            int childCount2 = constraintLayout.getChildCount();
            for (int i33 = 0; i33 < childCount2; i33++) {
                constraintLayout.getChildAt(i33);
            }
            ArrayList arrayList2 = constraintLayout.f362b;
            int size5 = arrayList2.size();
            if (size5 > 0) {
                for (int i34 = 0; i34 < size5; i34++) {
                    ((c) arrayList2.get(i34)).getClass();
                }
            }
        }
        cVar.B(eVar3);
        int size6 = ((ArrayList) cVar.f1370b).size();
        int i35 = iR2;
        int i36 = i9;
        if (size3 > 0) {
            cVar.z(eVar3, 0, i35, i36);
        }
        if (size6 > 0) {
            int[] iArr4 = eVar3.f4474p0;
            boolean z14 = iArr4[0] == 2;
            boolean z15 = iArr4[1] == 2;
            int iMax7 = Math.max(eVar.r(), ((e) cVar.f1372d).f4446b0);
            int iMax8 = Math.max(eVar.l(), ((e) cVar.f1372d).f4448c0);
            int i37 = 0;
            boolean z16 = false;
            while (i37 < size6) {
                d dVar5 = (d) ((ArrayList) cVar.f1370b).get(i37);
                if (dVar5 instanceof t.g) {
                    int iR6 = dVar5.r();
                    int iL7 = dVar5.l();
                    nVar3 = nVar;
                    boolean zV3 = z16 | cVar.v(1, dVar5, nVar3);
                    int iR7 = dVar5.r();
                    boolean z17 = zV3;
                    int iL8 = dVar5.l();
                    if (iR7 != iR6) {
                        dVar5.P(iR7);
                        if (z14 && dVar5.s() + dVar5.U > iMax7) {
                            iMax7 = Math.max(iMax7, dVar5.j(4).e() + dVar5.s() + dVar5.U);
                        }
                        z17 = true;
                    }
                    if (iL8 != iL7) {
                        dVar5.M(iL8);
                        if (z15 && dVar5.t() + dVar5.V > iMax8) {
                            iMax8 = Math.max(iMax8, dVar5.j(5).e() + dVar5.t() + dVar5.V);
                        }
                        z4 = true;
                    } else {
                        z4 = z17;
                    }
                    z16 = ((t.g) dVar5).f4520y0 | z4;
                } else {
                    nVar3 = nVar;
                }
                i37++;
                nVar = nVar3;
                i31 = i31;
            }
            i11 = i31;
            u.n nVar7 = nVar;
            int i38 = 0;
            while (true) {
                if (i38 < 2) {
                    boolean z18 = z16;
                    int i39 = 0;
                    while (i39 < size6) {
                        d dVar6 = (d) ((ArrayList) cVar.f1370b).get(i39);
                        if (((dVar6 instanceof t.i) && !(dVar6 instanceof t.g)) || (dVar6 instanceof h) || dVar6.f4456g0 == 8 || ((z3 && dVar6.f4449d.f4640e.f4612j && dVar6.f4451e.f4640e.f4612j) || (dVar6 instanceof t.g))) {
                            nVar2 = nVar7;
                            i12 = size6;
                        } else {
                            int iR8 = dVar6.r();
                            int iL9 = dVar6.l();
                            i12 = size6;
                            int i40 = dVar6.f4444a0;
                            boolean zV4 = cVar.v(i38 == 1 ? 2 : 1, dVar6, nVar7) | z18;
                            int iR9 = dVar6.r();
                            nVar2 = nVar7;
                            int iL10 = dVar6.l();
                            if (iR9 != iR8) {
                                dVar6.P(iR9);
                                if (z14 && dVar6.s() + dVar6.U > iMax7) {
                                    iMax7 = Math.max(iMax7, dVar6.j(4).e() + dVar6.s() + dVar6.U);
                                }
                                zV4 = true;
                            }
                            if (iL10 != iL9) {
                                dVar6.M(iL10);
                                if (z15 && dVar6.t() + dVar6.V > iMax8) {
                                    iMax8 = Math.max(iMax8, dVar6.j(5).e() + dVar6.t() + dVar6.V);
                                }
                                zV4 = true;
                            }
                            z18 = (!dVar6.E || i40 == dVar6.f4444a0) ? zV4 : true;
                        }
                        i39++;
                        size6 = i12;
                        nVar7 = nVar2;
                    }
                    u.n nVar8 = nVar7;
                    int i41 = size6;
                    if (!z18) {
                        eVar2 = eVar;
                        break;
                    }
                    i38++;
                    cVar.z(eVar, i38, i35, i36);
                    eVar3 = eVar;
                    size6 = i41;
                    nVar7 = nVar8;
                    z16 = false;
                }
            }
            eVar2.D0 = i11;
            r.d.f4276p = eVar2.X(512);
        }
        i11 = i31;
        eVar2 = eVar3;
        eVar2.D0 = i11;
        r.d.f4276p = eVar2.X(512);
    }

    public final void l(String str, Integer num) {
        if ((str instanceof String) && (num instanceof Integer)) {
            if (this.f373m == null) {
                this.f373m = new HashMap();
            }
            int iIndexOf = str.indexOf("/");
            if (iIndexOf != -1) {
                str = str.substring(iIndexOf + 1);
            }
            this.f373m.put(str, Integer.valueOf(num.intValue()));
        }
    }

    public final void m(d dVar, w.e eVar, SparseArray sparseArray, int i4, int i5) {
        View view = (View) this.f361a.get(i4);
        d dVar2 = (d) sparseArray.get(i4);
        if (dVar2 == null || view == null || !(view.getLayoutParams() instanceof w.e)) {
            return;
        }
        eVar.f4797c0 = true;
        if (i5 == 6) {
            w.e eVar2 = (w.e) view.getLayoutParams();
            eVar2.f4797c0 = true;
            eVar2.f4823p0.E = true;
        }
        dVar.j(6).b(dVar2.j(i5), eVar.D, eVar.C, true);
        dVar.E = true;
        dVar.j(3).j();
        dVar.j(5).j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            w.e eVar = (w.e) childAt.getLayoutParams();
            d dVar = eVar.f4823p0;
            if (childAt.getVisibility() != 8 || eVar.f4799d0 || eVar.f4801e0 || zIsInEditMode) {
                int iS = dVar.s();
                int iT = dVar.t();
                childAt.layout(iS, iT, dVar.r() + iS, dVar.l() + iT);
            }
        }
        ArrayList arrayList = this.f362b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                ((c) arrayList.get(i9)).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:159:0x0319  */
    /* JADX WARN: Code duplicated, block: B:161:0x0323  */
    /* JADX WARN: Code duplicated, block: B:162:0x0336  */
    /* JADX WARN: Code duplicated, block: B:169:0x035d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0367  */
    /* JADX WARN: Code duplicated, block: B:172:0x037b  */
    /* JADX WARN: Code duplicated, block: B:179:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:181:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:183:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:184:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:186:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:189:0x03da  */
    /* JADX WARN: Code duplicated, block: B:190:0x03df  */
    /* JADX WARN: Code duplicated, block: B:193:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:267:0x050c  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a0  */
    @Override // android.view.View
    public void onMeasure(int i4, int i5) {
        boolean z3;
        int i6;
        int i7;
        d dVar;
        int i8;
        int i9;
        d dVar2;
        int i10;
        int i11;
        d dVar3;
        int i12;
        w.e eVar;
        d dVar4;
        int i13;
        int i14;
        int i15;
        d dVar5;
        float f4;
        d dVar6;
        d dVar7;
        d dVar8;
        int i16;
        int i17;
        int i18;
        float fAbs;
        int i19;
        ArrayList arrayList;
        d dVar9;
        ConstraintLayout constraintLayout = this;
        if (constraintLayout.f376p == i4) {
            int i20 = constraintLayout.f377q;
        }
        int i21 = 0;
        if (!constraintLayout.f368h) {
            int childCount = getChildCount();
            for (int i22 = 0; i22 < childCount; i22++) {
                if (constraintLayout.getChildAt(i22).isLayoutRequested()) {
                    constraintLayout.f368h = true;
                    break;
                }
            }
        }
        constraintLayout.f376p = i4;
        constraintLayout.f377q = i5;
        boolean z4 = (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
        e eVar2 = constraintLayout.f363c;
        eVar2.f4489v0 = z4;
        if (constraintLayout.f368h) {
            constraintLayout.f368h = false;
            int childCount2 = getChildCount();
            int i23 = 0;
            while (true) {
                if (i23 >= childCount2) {
                    z3 = false;
                    break;
                } else {
                    if (constraintLayout.getChildAt(i23).isLayoutRequested()) {
                        z3 = true;
                        break;
                    }
                    i23++;
                }
            }
            if (z3) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i24 = 0; i24 < childCount3; i24++) {
                    d dVarH = constraintLayout.h(constraintLayout.getChildAt(i24));
                    if (dVarH != null) {
                        dVarH.D();
                    }
                }
                Object obj = null;
                if (zIsInEditMode) {
                    for (int i25 = 0; i25 < childCount3; i25++) {
                        View childAt = constraintLayout.getChildAt(i25);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            constraintLayout.l(resourceName, Integer.valueOf(childAt.getId()));
                            int iIndexOf = resourceName.indexOf(47);
                            if (iIndexOf != -1) {
                                resourceName = resourceName.substring(iIndexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id != 0) {
                                View viewFindViewById = (View) constraintLayout.f361a.get(id);
                                if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                                    constraintLayout.onViewAdded(viewFindViewById);
                                }
                                dVar9 = viewFindViewById == constraintLayout ? eVar2 : viewFindViewById == null ? null : ((w.e) viewFindViewById.getLayoutParams()).f4823p0;
                            }
                            dVar9.f4458h0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (constraintLayout.f372l != -1) {
                    for (int i26 = 0; i26 < childCount3; i26++) {
                        constraintLayout.getChildAt(i26).getId();
                    }
                }
                n nVar = constraintLayout.f370j;
                if (nVar != null) {
                    nVar.a(constraintLayout);
                }
                eVar2.f4531q0.clear();
                ArrayList arrayList2 = constraintLayout.f362b;
                int size = arrayList2.size();
                if (size > 0) {
                    int i27 = 0;
                    while (i27 < size) {
                        c cVar = (c) arrayList2.get(i27);
                        if (cVar.isInEditMode()) {
                            cVar.setIds(cVar.f4788e);
                        }
                        j jVar = cVar.f4787d;
                        if (jVar == null) {
                            arrayList = arrayList2;
                        } else {
                            jVar.f4529r0 = i21;
                            Arrays.fill(jVar.f4528q0, obj);
                            int i28 = i21;
                            while (i28 < cVar.f4785b) {
                                int i29 = cVar.f4784a[i28];
                                View view = (View) constraintLayout.f361a.get(i29);
                                if (view == null) {
                                    Integer numValueOf = Integer.valueOf(i29);
                                    HashMap map = cVar.f4790g;
                                    String str = (String) map.get(numValueOf);
                                    int iF = cVar.f(constraintLayout, str);
                                    if (iF != 0) {
                                        cVar.f4784a[i28] = iF;
                                        map.put(Integer.valueOf(iF), str);
                                        view = (View) constraintLayout.f361a.get(iF);
                                    }
                                }
                                if (view != null) {
                                    j jVar2 = cVar.f4787d;
                                    d dVarH2 = constraintLayout.h(view);
                                    jVar2.getClass();
                                    if (dVarH2 != jVar2 && dVarH2 != null) {
                                        int i30 = jVar2.f4529r0 + 1;
                                        d[] dVarArr = jVar2.f4528q0;
                                        if (i30 > dVarArr.length) {
                                            jVar2.f4528q0 = (d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
                                        }
                                        d[] dVarArr2 = jVar2.f4528q0;
                                        int i31 = jVar2.f4529r0;
                                        dVarArr2[i31] = dVarH2;
                                        jVar2.f4529r0 = i31 + 1;
                                    }
                                }
                                i28++;
                                arrayList2 = arrayList2;
                            }
                            arrayList = arrayList2;
                            cVar.f4787d.a();
                        }
                        i27++;
                        arrayList2 = arrayList;
                        obj = null;
                        i21 = 0;
                    }
                }
                int i32 = 2;
                for (int i33 = 0; i33 < childCount3; i33++) {
                    constraintLayout.getChildAt(i33);
                }
                SparseArray sparseArray = constraintLayout.f374n;
                sparseArray.clear();
                sparseArray.put(0, eVar2);
                sparseArray.put(getId(), eVar2);
                for (int i34 = 0; i34 < childCount3; i34++) {
                    View childAt2 = constraintLayout.getChildAt(i34);
                    sparseArray.put(childAt2.getId(), constraintLayout.h(childAt2));
                }
                int i35 = 0;
                while (i35 < childCount3) {
                    View childAt3 = constraintLayout.getChildAt(i35);
                    d dVarH3 = constraintLayout.h(childAt3);
                    if (dVarH3 == null) {
                        i13 = i32;
                        i6 = childCount3;
                    } else {
                        w.e eVar3 = (w.e) childAt3.getLayoutParams();
                        eVar2.f4531q0.add(dVarH3);
                        d dVar10 = dVarH3.T;
                        if (dVar10 != null) {
                            ((l) dVar10).f4531q0.remove(dVarH3);
                            dVarH3.D();
                        }
                        dVarH3.T = eVar2;
                        eVar3.a();
                        dVarH3.f4456g0 = childAt3.getVisibility();
                        dVarH3.f4454f0 = childAt3;
                        if (childAt3 instanceof c) {
                            ((c) childAt3).h(dVarH3, eVar2.f4489v0);
                        }
                        if (eVar3.f4799d0) {
                            h hVar = (h) dVarH3;
                            int i36 = eVar3.f4817m0;
                            int i37 = eVar3.f4819n0;
                            float f5 = eVar3.f4821o0;
                            if (f5 != -1.0f) {
                                if (f5 > -1.0f) {
                                    hVar.f4522q0 = f5;
                                    hVar.f4523r0 = -1;
                                    hVar.f4524s0 = -1;
                                }
                            } else if (i36 != -1) {
                                if (i36 > -1) {
                                    hVar.f4522q0 = -1.0f;
                                    hVar.f4523r0 = i36;
                                    hVar.f4524s0 = -1;
                                }
                            } else if (i37 != -1 && i37 > -1) {
                                hVar.f4522q0 = -1.0f;
                                hVar.f4523r0 = -1;
                                hVar.f4524s0 = i37;
                            }
                            i13 = i32;
                            i6 = childCount3;
                        } else {
                            int i38 = eVar3.f4803f0;
                            int i39 = eVar3.f4805g0;
                            int i40 = eVar3.f4807h0;
                            int i41 = eVar3.f4809i0;
                            int i42 = eVar3.f4811j0;
                            i6 = childCount3;
                            int i43 = eVar3.f4813k0;
                            float f6 = eVar3.f4815l0;
                            int i44 = eVar3.f4822p;
                            if (i44 != -1) {
                                d dVar11 = (d) sparseArray.get(i44);
                                if (dVar11 != null) {
                                    float f7 = eVar3.f4825r;
                                    dVarH3.w(7, dVar11, 7, eVar3.f4824q, 0);
                                    dVarH3.D = f7;
                                }
                                eVar = eVar3;
                                dVar5 = dVarH3;
                                i13 = 2;
                            } else {
                                if (i38 != -1) {
                                    d dVar12 = (d) sparseArray.get(i38);
                                    if (dVar12 != null) {
                                        dVarH3.w(2, dVar12, 2, ((ViewGroup.MarginLayoutParams) eVar3).leftMargin, i42);
                                    }
                                } else {
                                    i7 = -1;
                                    if (i39 == -1) {
                                        if (i40 != i7) {
                                            dVar8 = (d) sparseArray.get(i40);
                                            if (dVar8 != null) {
                                                dVarH3.w(4, dVar8, 2, ((ViewGroup.MarginLayoutParams) eVar3).rightMargin, i43);
                                            }
                                        } else if (i41 != i7 && (dVar = (d) sparseArray.get(i41)) != null) {
                                            dVarH3.w(4, dVar, 4, ((ViewGroup.MarginLayoutParams) eVar3).rightMargin, i43);
                                        }
                                        i8 = eVar3.f4808i;
                                        if (i8 != -1) {
                                            dVar7 = (d) sparseArray.get(i8);
                                            if (dVar7 != null) {
                                                dVarH3.w(3, dVar7, 3, ((ViewGroup.MarginLayoutParams) eVar3).topMargin, eVar3.f4831x);
                                            }
                                        } else {
                                            i9 = eVar3.f4810j;
                                            if (i9 != -1 && (dVar2 = (d) sparseArray.get(i9)) != null) {
                                                dVarH3.w(3, dVar2, 5, ((ViewGroup.MarginLayoutParams) eVar3).topMargin, eVar3.f4831x);
                                            }
                                        }
                                        i10 = eVar3.f4812k;
                                        if (i10 != -1) {
                                            dVar6 = (d) sparseArray.get(i10);
                                            if (dVar6 != null) {
                                                dVarH3.w(5, dVar6, 3, ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin, eVar3.f4833z);
                                            }
                                        } else {
                                            i11 = eVar3.f4814l;
                                            if (i11 != -1 && (dVar3 = (d) sparseArray.get(i11)) != null) {
                                                dVarH3.w(5, dVar3, 5, ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin, eVar3.f4833z);
                                            }
                                        }
                                        i12 = eVar3.f4816m;
                                        if (i12 != -1) {
                                            eVar = eVar3;
                                            dVar4 = dVarH3;
                                            i13 = 2;
                                            m(dVarH3, eVar3, sparseArray, i12, 6);
                                        } else {
                                            eVar = eVar3;
                                            dVar4 = dVarH3;
                                            i13 = 2;
                                            i14 = eVar.f4818n;
                                            if (i14 != -1) {
                                                m(dVar4, eVar, sparseArray, i14, 3);
                                            } else {
                                                i15 = eVar.f4820o;
                                                if (i15 != -1) {
                                                    m(dVar4, eVar, sparseArray, i15, 5);
                                                }
                                            }
                                        }
                                        if (f6 >= 0.0f) {
                                            dVar5 = dVar4;
                                            dVar5.f4450d0 = f6;
                                        } else {
                                            dVar5 = dVar4;
                                        }
                                        f4 = eVar.F;
                                        if (f4 >= 0.0f) {
                                            dVar5.f4452e0 = f4;
                                        }
                                    } else {
                                        d dVar13 = (d) sparseArray.get(i39);
                                        if (dVar13 != null) {
                                            dVarH3.w(2, dVar13, 4, ((ViewGroup.MarginLayoutParams) eVar3).leftMargin, i42);
                                        }
                                    }
                                }
                                i7 = -1;
                                if (i40 != i7) {
                                    dVar8 = (d) sparseArray.get(i40);
                                    if (dVar8 != null) {
                                        dVarH3.w(4, dVar8, 2, ((ViewGroup.MarginLayoutParams) eVar3).rightMargin, i43);
                                    }
                                } else if (i41 != i7) {
                                    dVarH3.w(4, dVar, 4, ((ViewGroup.MarginLayoutParams) eVar3).rightMargin, i43);
                                }
                                i8 = eVar3.f4808i;
                                if (i8 != -1) {
                                    dVar7 = (d) sparseArray.get(i8);
                                    if (dVar7 != null) {
                                        dVarH3.w(3, dVar7, 3, ((ViewGroup.MarginLayoutParams) eVar3).topMargin, eVar3.f4831x);
                                    }
                                } else {
                                    i9 = eVar3.f4810j;
                                    if (i9 != -1) {
                                        dVarH3.w(3, dVar2, 5, ((ViewGroup.MarginLayoutParams) eVar3).topMargin, eVar3.f4831x);
                                    }
                                }
                                i10 = eVar3.f4812k;
                                if (i10 != -1) {
                                    dVar6 = (d) sparseArray.get(i10);
                                    if (dVar6 != null) {
                                        dVarH3.w(5, dVar6, 3, ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin, eVar3.f4833z);
                                    }
                                } else {
                                    i11 = eVar3.f4814l;
                                    if (i11 != -1) {
                                        dVarH3.w(5, dVar3, 5, ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin, eVar3.f4833z);
                                    }
                                }
                                i12 = eVar3.f4816m;
                                if (i12 != -1) {
                                    eVar = eVar3;
                                    dVar4 = dVarH3;
                                    i13 = 2;
                                    m(dVarH3, eVar3, sparseArray, i12, 6);
                                } else {
                                    eVar = eVar3;
                                    dVar4 = dVarH3;
                                    i13 = 2;
                                    i14 = eVar.f4818n;
                                    if (i14 != -1) {
                                        m(dVar4, eVar, sparseArray, i14, 3);
                                    } else {
                                        i15 = eVar.f4820o;
                                        if (i15 != -1) {
                                            m(dVar4, eVar, sparseArray, i15, 5);
                                        }
                                    }
                                }
                                if (f6 >= 0.0f) {
                                    dVar5 = dVar4;
                                    dVar5.f4450d0 = f6;
                                } else {
                                    dVar5 = dVar4;
                                }
                                f4 = eVar.F;
                                if (f4 >= 0.0f) {
                                    dVar5.f4452e0 = f4;
                                }
                            }
                            if (zIsInEditMode && ((i19 = eVar.T) != -1 || eVar.U != -1)) {
                                int i45 = eVar.U;
                                dVar5.Y = i19;
                                dVar5.Z = i45;
                            }
                            if (eVar.f4793a0) {
                                dVar5.N(1);
                                dVar5.P(((ViewGroup.MarginLayoutParams) eVar).width);
                                if (((ViewGroup.MarginLayoutParams) eVar).width == -2) {
                                    dVar5.N(i13);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) eVar).width == -1) {
                                if (eVar.W) {
                                    dVar5.N(3);
                                } else {
                                    dVar5.N(4);
                                }
                                dVar5.j(2).f4440g = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
                                dVar5.j(4).f4440g = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
                            } else {
                                dVar5.N(3);
                                dVar5.P(0);
                            }
                            if (eVar.f4795b0) {
                                i16 = -1;
                                dVar5.O(1);
                                dVar5.M(((ViewGroup.MarginLayoutParams) eVar).height);
                                if (((ViewGroup.MarginLayoutParams) eVar).height == -2) {
                                    dVar5.O(i13);
                                }
                            } else {
                                i16 = -1;
                                if (((ViewGroup.MarginLayoutParams) eVar).height == -1) {
                                    if (eVar.X) {
                                        dVar5.O(3);
                                    } else {
                                        dVar5.O(4);
                                    }
                                    dVar5.j(3).f4440g = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                                    dVar5.j(5).f4440g = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                                } else {
                                    dVar5.O(3);
                                    dVar5.M(0);
                                }
                            }
                            String str2 = eVar.G;
                            if (str2 == null || str2.length() == 0) {
                                dVar5.W = 0.0f;
                            } else {
                                int length = str2.length();
                                int iIndexOf2 = str2.indexOf(44);
                                if (iIndexOf2 <= 0 || iIndexOf2 >= length - 1) {
                                    i17 = i16;
                                    i18 = 0;
                                } else {
                                    String strSubstring = str2.substring(0, iIndexOf2);
                                    i17 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : i16;
                                    i18 = iIndexOf2 + 1;
                                }
                                int iIndexOf3 = str2.indexOf(58);
                                if (iIndexOf3 < 0 || iIndexOf3 >= length - 1) {
                                    String strSubstring2 = str2.substring(i18);
                                    if (strSubstring2.length() > 0) {
                                        fAbs = Float.parseFloat(strSubstring2);
                                    } else {
                                        fAbs = 0.0f;
                                    }
                                } else {
                                    String strSubstring3 = str2.substring(i18, iIndexOf3);
                                    String strSubstring4 = str2.substring(iIndexOf3 + 1);
                                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                        fAbs = 0.0f;
                                    } else {
                                        try {
                                            float f8 = Float.parseFloat(strSubstring3);
                                            float f9 = Float.parseFloat(strSubstring4);
                                            if (f8 <= 0.0f || f9 <= 0.0f) {
                                                fAbs = 0.0f;
                                            } else {
                                                fAbs = i17 == 1 ? Math.abs(f9 / f8) : Math.abs(f8 / f9);
                                            }
                                        } catch (NumberFormatException unused2) {
                                        }
                                    }
                                }
                                if (fAbs > 0.0f) {
                                    dVar5.W = fAbs;
                                    dVar5.X = i17;
                                }
                            }
                            float f10 = eVar.H;
                            float[] fArr = dVar5.f4464k0;
                            fArr[0] = f10;
                            fArr[1] = eVar.I;
                            dVar5.f4460i0 = eVar.J;
                            dVar5.f4462j0 = eVar.K;
                            int i46 = eVar.Z;
                            if (i46 >= 0 && i46 <= 3) {
                                dVar5.f4475q = i46;
                            }
                            int i47 = eVar.L;
                            int i48 = eVar.N;
                            int i49 = eVar.P;
                            float f11 = eVar.R;
                            dVar5.f4476r = i47;
                            dVar5.f4479u = i48;
                            if (i49 == Integer.MAX_VALUE) {
                                i49 = 0;
                            }
                            dVar5.f4480v = i49;
                            dVar5.f4481w = f11;
                            if (f11 > 0.0f && f11 < 1.0f && i47 == 0) {
                                dVar5.f4476r = i13;
                            }
                            int i50 = eVar.M;
                            int i51 = eVar.O;
                            int i52 = eVar.Q;
                            float f12 = eVar.S;
                            dVar5.f4477s = i50;
                            dVar5.f4482x = i51;
                            if (i52 == Integer.MAX_VALUE) {
                                i52 = 0;
                            }
                            dVar5.f4483y = i52;
                            dVar5.f4484z = f12;
                            if (f12 > 0.0f && f12 < 1.0f && i50 == 0) {
                                dVar5.f4477s = i13;
                            }
                        }
                    }
                    i35++;
                    i32 = i13;
                    childCount3 = i6;
                    constraintLayout = this;
                }
            }
            if (z3) {
                eVar2.f4485r0.B(eVar2);
            }
        }
        k(eVar2, this.f369i, i4, i5);
        int iR = eVar2.r();
        int iL = eVar2.l();
        boolean z5 = eVar2.E0;
        boolean z6 = eVar2.F0;
        u.n nVar2 = this.f375o;
        int i53 = nVar2.f4625d;
        int iResolveSizeAndState = View.resolveSizeAndState(iR + nVar2.f4624c, i4, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iL + i53, i5, 0) & 16777215;
        int iMin = Math.min(this.f366f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f367g, iResolveSizeAndState2);
        if (z5) {
            iMin |= 16777216;
        }
        if (z6) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        d dVarH = h(view);
        if ((view instanceof w.p) && !(dVarH instanceof h)) {
            w.e eVar = (w.e) view.getLayoutParams();
            h hVar = new h();
            eVar.f4823p0 = hVar;
            eVar.f4799d0 = true;
            hVar.T(eVar.V);
        }
        if (view instanceof c) {
            c cVar = (c) view;
            cVar.i();
            ((w.e) view.getLayoutParams()).f4801e0 = true;
            ArrayList arrayList = this.f362b;
            if (!arrayList.contains(cVar)) {
                arrayList.add(cVar);
            }
        }
        this.f361a.put(view.getId(), view);
        this.f368h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f361a.remove(view.getId());
        d dVarH = h(view);
        this.f363c.f4531q0.remove(dVarH);
        dVarH.D();
        this.f362b.remove(view);
        this.f368h = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f368h = true;
        super.requestLayout();
    }

    public void setConstraintSet(n nVar) {
        this.f370j = nVar;
    }

    @Override // android.view.View
    public void setId(int i4) {
        int id = getId();
        SparseArray sparseArray = this.f361a;
        sparseArray.remove(id);
        super.setId(i4);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i4) {
        if (i4 == this.f367g) {
            return;
        }
        this.f367g = i4;
        requestLayout();
    }

    public void setMaxWidth(int i4) {
        if (i4 == this.f366f) {
            return;
        }
        this.f366f = i4;
        requestLayout();
    }

    public void setMinHeight(int i4) {
        if (i4 == this.f365e) {
            return;
        }
        this.f365e = i4;
        requestLayout();
    }

    public void setMinWidth(int i4) {
        if (i4 == this.f364d) {
            return;
        }
        this.f364d = i4;
        requestLayout();
    }

    public void setOnConstraintsChanged(o oVar) {
        g gVar = this.f371k;
        if (gVar != null) {
            gVar.getClass();
        }
    }

    public void setOptimizationLevel(int i4) {
        this.f369i = i4;
        e eVar = this.f363c;
        eVar.D0 = i4;
        r.d.f4276p = eVar.X(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f361a = new SparseArray();
        this.f362b = new ArrayList(4);
        this.f363c = new e();
        this.f364d = 0;
        this.f365e = 0;
        this.f366f = Integer.MAX_VALUE;
        this.f367g = Integer.MAX_VALUE;
        this.f368h = true;
        this.f369i = 257;
        this.f370j = null;
        this.f371k = null;
        this.f372l = -1;
        this.f373m = new HashMap();
        this.f374n = new SparseArray();
        this.f375o = new u.n(this, this);
        this.f376p = 0;
        this.f377q = 0;
        i(attributeSet, i4);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        w.e eVar = new w.e(layoutParams);
        eVar.f4792a = -1;
        eVar.f4794b = -1;
        eVar.f4796c = -1.0f;
        eVar.f4798d = true;
        eVar.f4800e = -1;
        eVar.f4802f = -1;
        eVar.f4804g = -1;
        eVar.f4806h = -1;
        eVar.f4808i = -1;
        eVar.f4810j = -1;
        eVar.f4812k = -1;
        eVar.f4814l = -1;
        eVar.f4816m = -1;
        eVar.f4818n = -1;
        eVar.f4820o = -1;
        eVar.f4822p = -1;
        eVar.f4824q = 0;
        eVar.f4825r = 0.0f;
        eVar.f4826s = -1;
        eVar.f4827t = -1;
        eVar.f4828u = -1;
        eVar.f4829v = -1;
        eVar.f4830w = Integer.MIN_VALUE;
        eVar.f4831x = Integer.MIN_VALUE;
        eVar.f4832y = Integer.MIN_VALUE;
        eVar.f4833z = Integer.MIN_VALUE;
        eVar.A = Integer.MIN_VALUE;
        eVar.B = Integer.MIN_VALUE;
        eVar.C = Integer.MIN_VALUE;
        eVar.D = 0;
        eVar.E = 0.5f;
        eVar.F = 0.5f;
        eVar.G = null;
        eVar.H = -1.0f;
        eVar.I = -1.0f;
        eVar.J = 0;
        eVar.K = 0;
        eVar.L = 0;
        eVar.M = 0;
        eVar.N = 0;
        eVar.O = 0;
        eVar.P = 0;
        eVar.Q = 0;
        eVar.R = 1.0f;
        eVar.S = 1.0f;
        eVar.T = -1;
        eVar.U = -1;
        eVar.V = -1;
        eVar.W = false;
        eVar.X = false;
        eVar.Y = null;
        eVar.Z = 0;
        eVar.f4793a0 = true;
        eVar.f4795b0 = true;
        eVar.f4797c0 = false;
        eVar.f4799d0 = false;
        eVar.f4801e0 = false;
        eVar.f4803f0 = -1;
        eVar.f4805g0 = -1;
        eVar.f4807h0 = -1;
        eVar.f4809i0 = -1;
        eVar.f4811j0 = Integer.MIN_VALUE;
        eVar.f4813k0 = Integer.MIN_VALUE;
        eVar.f4815l0 = 0.5f;
        eVar.f4823p0 = new d();
        return eVar;
    }
}
