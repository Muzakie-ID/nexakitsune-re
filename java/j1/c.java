package j1;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;
import k0.w0;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2500a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Class cls, String str, int i4) {
        super(cls, str);
        this.f2500a = i4;
    }

    public final Float a(View view) {
        switch (this.f2500a) {
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return Float.valueOf(z.f2588a.d(view));
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
            default:
                WeakHashMap weakHashMap = w0.f3122a;
                return Float.valueOf(k0.g0.e(view));
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return Float.valueOf(view.getLayoutParams().width);
            case 8:
                return Float.valueOf(view.getLayoutParams().height);
            case 9:
                WeakHashMap weakHashMap2 = w0.f3122a;
                return Float.valueOf(k0.g0.f(view));
        }
    }

    public final void b(View view, PointF pointF) {
        switch (this.f2500a) {
            case 2:
                z.a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
                break;
            case 3:
                z.a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
                break;
            default:
                int iRound = Math.round(pointF.x);
                int iRound2 = Math.round(pointF.y);
                z.a(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
                break;
        }
    }

    public final void c(View view, Float f4) {
        switch (this.f2500a) {
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                z.f2588a.e(view, f4.floatValue());
                break;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
            default:
                WeakHashMap weakHashMap = w0.f3122a;
                k0.g0.k(view, k0.g0.f(view), view.getPaddingTop(), f4.intValue(), view.getPaddingBottom());
                break;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                view.getLayoutParams().width = f4.intValue();
                view.requestLayout();
                break;
            case 8:
                view.getLayoutParams().height = f4.intValue();
                view.requestLayout();
                break;
            case 9:
                int iIntValue = f4.intValue();
                int paddingTop = view.getPaddingTop();
                WeakHashMap weakHashMap2 = w0.f3122a;
                k0.g0.k(view, iIntValue, paddingTop, k0.g0.e(view), view.getPaddingBottom());
                break;
        }
    }

    public final void d(f fVar, PointF pointF) {
        switch (this.f2500a) {
            case 0:
                fVar.getClass();
                fVar.f2505a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                fVar.f2506b = iRound;
                int i4 = fVar.f2510f + 1;
                fVar.f2510f = i4;
                if (i4 == fVar.f2511g) {
                    z.a(fVar.f2509e, fVar.f2505a, iRound, fVar.f2507c, fVar.f2508d);
                    fVar.f2510f = 0;
                    fVar.f2511g = 0;
                }
                break;
            default:
                fVar.getClass();
                fVar.f2507c = Math.round(pointF.x);
                int iRound2 = Math.round(pointF.y);
                fVar.f2508d = iRound2;
                int i5 = fVar.f2511g + 1;
                fVar.f2511g = i5;
                if (fVar.f2510f == i5) {
                    z.a(fVar.f2509e, fVar.f2505a, fVar.f2506b, fVar.f2507c, iRound2);
                    fVar.f2510f = 0;
                    fVar.f2511g = 0;
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f2500a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return a((View) obj);
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                WeakHashMap weakHashMap = w0.f3122a;
                return k0.h0.a((View) obj);
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                return a((View) obj);
            case 8:
                return a((View) obj);
            case 9:
                return a((View) obj);
            default:
                return a((View) obj);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f2500a) {
            case 0:
                d((f) obj, (PointF) obj2);
                break;
            case 1:
                d((f) obj, (PointF) obj2);
                break;
            case 2:
                b((View) obj, (PointF) obj2);
                break;
            case 3:
                b((View) obj, (PointF) obj2);
                break;
            case 4:
                b((View) obj, (PointF) obj2);
                break;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                c((View) obj, (Float) obj2);
                break;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                WeakHashMap weakHashMap = w0.f3122a;
                k0.h0.c((View) obj, (Rect) obj2);
                break;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                c((View) obj, (Float) obj2);
                break;
            case 8:
                c((View) obj, (Float) obj2);
                break;
            case 9:
                c((View) obj, (Float) obj2);
                break;
            default:
                c((View) obj, (Float) obj2);
                break;
        }
    }
}
