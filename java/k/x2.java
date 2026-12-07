package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class x2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static x2 f2975i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f2977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p.k f2978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p.l f2979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap f2980d = new WeakHashMap(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f2981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w f2983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PorterDuff.Mode f2974h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final v2 f2976j = new v2(6);

    public static synchronized x2 d() {
        try {
            if (f2975i == null) {
                x2 x2Var = new x2();
                f2975i = x2Var;
                j(x2Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2975i;
    }

    public static synchronized PorterDuffColorFilter h(int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        v2 v2Var = f2976j;
        v2Var.getClass();
        int i5 = (31 + i4) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) v2Var.a(Integer.valueOf(mode.hashCode() + i5));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i4, mode);
        }
        return porterDuffColorFilter;
    }

    public static void j(x2 x2Var) {
        if (Build.VERSION.SDK_INT < 24) {
            x2Var.a("vector", new u2(3));
            x2Var.a("animated-vector", new u2(1));
            x2Var.a("animated-selector", new u2(0));
            x2Var.a("drawable", new u2(2));
        }
    }

    public final void a(String str, u2 u2Var) {
        if (this.f2978b == null) {
            this.f2978b = new p.k();
        }
        this.f2978b.put(str, u2Var);
    }

    public final synchronized void b(Context context, long j4, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                p.e eVar = (p.e) this.f2980d.get(context);
                if (eVar == null) {
                    eVar = new p.e();
                    this.f2980d.put(context, eVar);
                }
                eVar.f(j4, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Drawable c(Context context, int i4) {
        if (this.f2981e == null) {
            this.f2981e = new TypedValue();
        }
        TypedValue typedValue = this.f2981e;
        context.getResources().getValue(i4, typedValue, true);
        long j4 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableE = e(context, j4);
        if (drawableE != null) {
            return drawableE;
        }
        LayerDrawable layerDrawableC = null;
        if (this.f2983g != null) {
            if (i4 == R.drawable.abc_cab_background_top_material) {
                layerDrawableC = new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i4 == R.drawable.abc_ratingbar_material) {
                layerDrawableC = w.c(this, context, R.dimen.abc_star_big);
            } else if (i4 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableC = w.c(this, context, R.dimen.abc_star_medium);
            } else if (i4 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableC = w.c(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableC != null) {
            layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j4, layerDrawableC);
        }
        return layerDrawableC;
    }

    public final synchronized Drawable e(Context context, long j4) {
        p.e eVar = (p.e) this.f2980d.get(context);
        if (eVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) eVar.e(j4, null);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int iB = p.d.b(eVar.f3980d, eVar.f3982f, j4);
            if (iB >= 0) {
                Object[] objArr = eVar.f3981e;
                Object obj = objArr[iB];
                Object obj2 = p.e.f3978g;
                if (obj != obj2) {
                    objArr[iB] = obj2;
                    eVar.f3979c = true;
                }
            }
        }
        return null;
    }

    public final synchronized Drawable f(Context context, int i4) {
        return g(context, i4, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:83:0x018c A[Catch: all -> 0x00e8, TryCatch #1 {all -> 0x00e8, blocks: (B:3:0x0001, B:12:0x0026, B:14:0x002b, B:16:0x0031, B:18:0x0037, B:21:0x0045, B:25:0x0057, B:27:0x005b, B:28:0x0062, B:54:0x00e3, B:58:0x00ed, B:60:0x00f5, B:62:0x00fb, B:69:0x0112, B:67:0x010e, B:71:0x0118, B:75:0x012f, B:82:0x0165, B:83:0x018c, B:90:0x0199, B:31:0x007c, B:33:0x0080, B:35:0x008c, B:36:0x0094, B:41:0x00a0, B:43:0x00b3, B:47:0x00c2, B:48:0x00cb, B:49:0x00d2, B:50:0x00d3, B:52:0x00dc, B:24:0x0050, B:6:0x0007, B:8:0x0012, B:10:0x0016, B:94:0x019f, B:95:0x01a8), top: B:99:0x0001, inners: #0 }] */
    public final synchronized Drawable g(Context context, int i4, boolean z3) {
        Drawable drawableB;
        int next;
        try {
            if (!this.f2982f) {
                this.f2982f = true;
                Drawable drawableF = f(context, R.drawable.abc_vector_test);
                if (drawableF == null || (!(drawableF instanceof k1.p) && !"android.graphics.drawable.VectorDrawable".equals(drawableF.getClass().getName()))) {
                    this.f2982f = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            p.k kVar = this.f2978b;
            Drawable drawable = null;
            mode = null;
            PorterDuff.Mode mode = null;
            if (kVar == null || kVar.isEmpty()) {
                drawableB = null;
            } else {
                p.l lVar = this.f2979c;
                if (lVar != null) {
                    String str = (String) lVar.c(i4, null);
                    if ("appcompat_skip_skip".equals(str) || (str != null && this.f2978b.getOrDefault(str, null) == null)) {
                        drawableB = null;
                    }
                } else {
                    this.f2979c = new p.l();
                }
                if (this.f2981e == null) {
                    this.f2981e = new TypedValue();
                }
                TypedValue typedValue = this.f2981e;
                Resources resources = context.getResources();
                resources.getValue(i4, typedValue, true);
                long j4 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
                drawableB = e(context, j4);
                if (drawableB == null) {
                    CharSequence charSequence = typedValue.string;
                    if (charSequence != null && charSequence.toString().endsWith(".xml")) {
                        try {
                            XmlResourceParser xml = resources.getXml(i4);
                            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                            do {
                                next = xml.next();
                                if (next == 2) {
                                    break;
                                }
                            } while (next != 1);
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found");
                            }
                            String name = xml.getName();
                            this.f2979c.a(i4, name);
                            w2 w2Var = (w2) this.f2978b.getOrDefault(name, null);
                            if (w2Var != null) {
                                drawableB = ((u2) w2Var).a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                            }
                            if (drawableB != null) {
                                drawableB.setChangingConfigurations(typedValue.changingConfigurations);
                                b(context, j4, drawableB);
                            }
                        } catch (Exception e4) {
                            Log.e("ResourceManagerInternal", "Exception while inflating drawable", e4);
                        }
                    }
                    if (drawableB == null) {
                        this.f2979c.a(i4, "appcompat_skip_skip");
                    }
                }
            }
            if (drawableB == null) {
                drawableB = c(context, i4);
            }
            if (drawableB == null) {
                Object obj = b0.e.f632a;
                drawableB = b0.c.b(context, i4);
            }
            if (drawableB != null) {
                ColorStateList colorStateListI = i(context, i4);
                if (colorStateListI != null) {
                    int[] iArr = u1.f2939a;
                    Drawable drawableMutate = drawableB.mutate();
                    e0.b.h(drawableMutate, colorStateListI);
                    if (this.f2983g != null && i4 == R.drawable.abc_switch_thumb_material) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    }
                    if (mode != null) {
                        e0.b.i(drawableMutate, mode);
                    }
                    drawable = drawableMutate;
                } else if (this.f2983g != null) {
                    if (i4 == R.drawable.abc_seekbar_track_material) {
                        LayerDrawable layerDrawable = (LayerDrawable) drawableB;
                        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                        int iC = q3.c(context, R.attr.colorControlNormal);
                        PorterDuff.Mode mode2 = x.f2971b;
                        w.e(drawableFindDrawableByLayerId, iC, mode2);
                        w.e(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), q3.c(context, R.attr.colorControlNormal), mode2);
                        w.e(layerDrawable.findDrawableByLayerId(android.R.id.progress), q3.c(context, R.attr.colorControlActivated), mode2);
                    } else if (i4 == R.drawable.abc_ratingbar_material || i4 == R.drawable.abc_ratingbar_indicator_material || i4 == R.drawable.abc_ratingbar_small_material) {
                        LayerDrawable layerDrawable2 = (LayerDrawable) drawableB;
                        Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                        int iB = q3.b(context, R.attr.colorControlNormal);
                        PorterDuff.Mode mode3 = x.f2971b;
                        w.e(drawableFindDrawableByLayerId2, iB, mode3);
                        w.e(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), q3.c(context, R.attr.colorControlActivated), mode3);
                        w.e(layerDrawable2.findDrawableByLayerId(android.R.id.progress), q3.c(context, R.attr.colorControlActivated), mode3);
                    } else if (!m(context, i4, drawableB)) {
                    }
                    drawable = drawableB;
                } else if (!m(context, i4, drawableB) || !z3) {
                    drawable = drawableB;
                }
                drawableB = drawable;
            }
            if (drawableB != null) {
                u1.a(drawableB);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableB;
    }

    public final synchronized ColorStateList i(Context context, int i4) {
        ColorStateList colorStateList;
        p.l lVar;
        WeakHashMap weakHashMap = this.f2977a;
        ColorStateList colorStateListD = null;
        colorStateList = (weakHashMap == null || (lVar = (p.l) weakHashMap.get(context)) == null) ? null : (ColorStateList) lVar.c(i4, null);
        if (colorStateList == null) {
            w wVar = this.f2983g;
            if (wVar != null) {
                colorStateListD = wVar.d(context, i4);
            }
            if (colorStateListD != null) {
                if (this.f2977a == null) {
                    this.f2977a = new WeakHashMap();
                }
                p.l lVar2 = (p.l) this.f2977a.get(context);
                if (lVar2 == null) {
                    lVar2 = new p.l();
                    this.f2977a.put(context, lVar2);
                }
                lVar2.a(i4, colorStateListD);
            }
            colorStateList = colorStateListD;
        }
        return colorStateList;
    }

    public final synchronized void k(Context context) {
        p.e eVar = (p.e) this.f2980d.get(context);
        if (eVar != null) {
            eVar.b();
        }
    }

    public final synchronized void l(w wVar) {
        this.f2983g = wVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    public final boolean m(Context context, int i4, Drawable drawable) {
        int i5;
        boolean z3;
        int iRound;
        Drawable drawableMutate;
        w wVar = this.f2983g;
        if (wVar == null) {
            return false;
        }
        PorterDuff.Mode mode = x.f2971b;
        if (w.a(wVar.f2952a, i4)) {
            i5 = R.attr.colorControlNormal;
        } else if (w.a(wVar.f2954c, i4)) {
            i5 = R.attr.colorControlActivated;
        } else {
            if (!w.a(wVar.f2955d, i4)) {
                if (i4 == R.drawable.abc_list_divider_mtrl_alpha) {
                    z3 = true;
                    iRound = Math.round(40.8f);
                    i5 = 16842800;
                } else {
                    if (i4 != R.drawable.abc_dialog_material_background) {
                        i5 = 0;
                        z3 = false;
                    }
                    iRound = -1;
                }
                if (z3) {
                    return false;
                }
                int[] iArr = u1.f2939a;
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(x.c(q3.c(context, i5), mode));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            mode = PorterDuff.Mode.MULTIPLY;
            i5 = 16842801;
        }
        z3 = true;
        iRound = -1;
        if (z3) {
            return false;
        }
        int[] iArr2 = u1.f2939a;
        drawableMutate = drawable.mutate();
        drawableMutate.setColorFilter(x.c(q3.c(context, i5), mode));
        if (iRound != -1) {
            drawableMutate.setAlpha(iRound);
        }
        return true;
    }
}
