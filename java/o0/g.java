package o0;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;
import k0.f0;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f3583r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f3585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f3586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a.k f3587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f3588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f3589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f3592i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f3593j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f3594k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3595l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3596m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3597n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3598o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3599p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ListView f3600q;

    public g(ListView listView) {
        a aVar = new a();
        aVar.f3578e = Long.MIN_VALUE;
        aVar.f3580g = -1L;
        aVar.f3579f = 0L;
        this.f3584a = aVar;
        this.f3585b = new AccelerateInterpolator();
        this.f3588e = new float[]{0.0f, 0.0f};
        this.f3589f = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.f3592i = new float[]{0.0f, 0.0f};
        this.f3593j = new float[]{0.0f, 0.0f};
        this.f3594k = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.f3586c = listView;
        float f4 = Resources.getSystem().getDisplayMetrics().density;
        float[] fArr = this.f3594k;
        float f5 = ((int) ((1575.0f * f4) + 0.5f)) / 1000.0f;
        fArr[0] = f5;
        fArr[1] = f5;
        float[] fArr2 = this.f3593j;
        float f6 = ((int) ((f4 * 315.0f) + 0.5f)) / 1000.0f;
        fArr2[0] = f6;
        fArr2[1] = f6;
        this.f3590g = 1;
        float[] fArr3 = this.f3589f;
        fArr3[0] = Float.MAX_VALUE;
        fArr3[1] = Float.MAX_VALUE;
        float[] fArr4 = this.f3588e;
        fArr4[0] = 0.2f;
        fArr4[1] = 0.2f;
        float[] fArr5 = this.f3592i;
        fArr5[0] = 0.001f;
        fArr5[1] = 0.001f;
        this.f3591h = f3583r;
        aVar.f3574a = 500;
        aVar.f3575b = 500;
        this.f3600q = listView;
    }

    public static float b(float f4, float f5, float f6) {
        if (f4 > f6) {
            return f6;
        }
        return f4 < f5 ? f5 : f4;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final float a(float f4, float f5, float f6, int i4) {
        float fB;
        float interpolation;
        float fB2 = b(this.f3588e[i4] * f5, 0.0f, this.f3589f[i4]);
        float fC = c(f5 - f4, fB2) - c(f4, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f3585b;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f7 = this.f3592i[i4];
            float f8 = this.f3593j[i4];
            float f9 = this.f3594k[i4];
            float f10 = f7 * f6;
            return fB > 0.0f ? b(fB * f10, f8, f9) : -b((-fB) * f10, f8, f9);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f11 = this.f3592i[i4];
        float f12 = this.f3593j[i4];
        float f13 = this.f3594k[i4];
        float f14 = f11 * f6;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f4, float f5) {
        if (f5 == 0.0f) {
            return 0.0f;
        }
        int i4 = this.f3590g;
        if (i4 != 0 && i4 != 1) {
            if (i4 == 2 && f4 < 0.0f) {
                return f4 / (-f5);
            }
            return 0.0f;
        }
        if (f4 >= f5) {
            return 0.0f;
        }
        if (f4 >= 0.0f) {
            return 1.0f - (f4 / f5);
        }
        return (this.f3598o && i4 == 1) ? 1.0f : 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    public final boolean d(View view, MotionEvent motionEvent) {
        int i4;
        if (!this.f3599p) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                e();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    e();
                }
            }
            return false;
        }
        this.f3597n = true;
        this.f3595l = false;
        float x3 = motionEvent.getX();
        float width = view.getWidth();
        View view2 = this.f3586c;
        float fA = a(x3, width, view2.getWidth(), 0);
        float fA2 = a(motionEvent.getY(), view.getHeight(), view2.getHeight(), 1);
        a aVar = this.f3584a;
        aVar.f3576c = fA;
        aVar.f3577d = fA2;
        if (!this.f3598o && f()) {
            if (this.f3587d == null) {
                this.f3587d = new a.k(4, this);
            }
            this.f3598o = true;
            this.f3596m = true;
            if (this.f3595l || (i4 = this.f3591h) <= 0) {
                this.f3587d.run();
            } else {
                a.k kVar = this.f3587d;
                long j4 = i4;
                WeakHashMap weakHashMap = w0.f3122a;
                f0.n(view2, kVar, j4);
            }
            this.f3595l = true;
        }
        return false;
    }

    public final void e() {
        int i4 = 0;
        if (this.f3596m) {
            this.f3598o = false;
            return;
        }
        a aVar = this.f3584a;
        aVar.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i5 = (int) (jCurrentAnimationTimeMillis - aVar.f3578e);
        int i6 = aVar.f3575b;
        if (i5 > i6) {
            i4 = i6;
        } else if (i5 >= 0) {
            i4 = i5;
        }
        aVar.f3582i = i4;
        aVar.f3581h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f3580g = jCurrentAnimationTimeMillis;
    }

    public final boolean f() {
        ListView listView;
        int count;
        a aVar = this.f3584a;
        float f4 = aVar.f3577d;
        int iAbs = (int) (f4 / Math.abs(f4));
        Math.abs(aVar.f3576c);
        if (iAbs == 0 || (count = (listView = this.f3600q).getCount()) == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i4 = firstVisiblePosition + childCount;
        if (iAbs > 0) {
            if (i4 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (iAbs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final /* bridge */ /* synthetic */ boolean onTouch(View view, MotionEvent motionEvent) {
        d(view, motionEvent);
        return false;
    }
}
