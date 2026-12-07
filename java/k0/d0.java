package k0;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f3040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3042d;

    public d0(int i4, Class cls, int i5, int i6) {
        this.f3039a = i4;
        this.f3040b = cls;
        this.f3042d = i5;
        this.f3041c = i6;
    }

    public final Object a(View view) {
        if (Build.VERSION.SDK_INT < this.f3041c) {
            Object tag = view.getTag(this.f3039a);
            if (this.f3040b.isInstance(tag)) {
                return tag;
            }
            return null;
        }
        int i4 = ((b0) this).f3023e;
        switch (i4) {
            case 0:
                switch (i4) {
                    case 0:
                        return Boolean.valueOf(p0.d(view));
                    default:
                        return Boolean.valueOf(p0.c(view));
                }
            case 1:
                switch (i4) {
                    case 1:
                        return p0.b(view);
                    default:
                        return r0.b(view);
                }
            case 2:
                switch (i4) {
                    case 1:
                        return p0.b(view);
                    default:
                        return r0.b(view);
                }
            default:
                switch (i4) {
                    case 0:
                        return Boolean.valueOf(p0.d(view));
                    default:
                        return Boolean.valueOf(p0.c(view));
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0065. Please report as an issue. */
    public final void b(View view, Object obj) {
        boolean zEquals;
        boolean z3;
        if (Build.VERSION.SDK_INT >= this.f3041c) {
            int i4 = ((b0) this).f3023e;
            switch (i4) {
                case 0:
                    Boolean bool = (Boolean) obj;
                    switch (i4) {
                        case 0:
                            p0.j(view, bool.booleanValue());
                            break;
                        default:
                            p0.g(view, bool.booleanValue());
                            break;
                    }
                    break;
                case 1:
                    CharSequence charSequence = (CharSequence) obj;
                    switch (i4) {
                        case 1:
                            p0.h(view, charSequence);
                            break;
                        default:
                            r0.f(view, charSequence);
                            break;
                    }
                    break;
                case 2:
                    CharSequence charSequence2 = (CharSequence) obj;
                    switch (i4) {
                        case 1:
                            p0.h(view, charSequence2);
                            break;
                        default:
                            r0.f(view, charSequence2);
                            break;
                    }
                    break;
                default:
                    Boolean bool2 = (Boolean) obj;
                    switch (i4) {
                        case 0:
                            p0.j(view, bool2.booleanValue());
                            break;
                        default:
                            p0.g(view, bool2.booleanValue());
                            break;
                    }
                    break;
            }
        }
        Object objA = a(view);
        boolean z4 = false;
        int i5 = ((b0) this).f3023e;
        switch (i5) {
            case 0:
                Boolean bool3 = (Boolean) objA;
                Boolean bool4 = (Boolean) obj;
                switch (i5) {
                    case 0:
                        if ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue())) {
                            z4 = true;
                        }
                        break;
                    default:
                        if ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue())) {
                            z4 = true;
                        }
                        break;
                }
                z3 = !z4;
                break;
            case 1:
                CharSequence charSequence3 = (CharSequence) objA;
                CharSequence charSequence4 = (CharSequence) obj;
                switch (i5) {
                    case 1:
                        zEquals = TextUtils.equals(charSequence3, charSequence4);
                        break;
                    default:
                        zEquals = TextUtils.equals(charSequence3, charSequence4);
                        break;
                }
                z3 = !zEquals;
                break;
            case 2:
                CharSequence charSequence5 = (CharSequence) objA;
                CharSequence charSequence6 = (CharSequence) obj;
                switch (i5) {
                    case 1:
                        zEquals = TextUtils.equals(charSequence5, charSequence6);
                        break;
                    default:
                        zEquals = TextUtils.equals(charSequence5, charSequence6);
                        break;
                }
                z3 = !zEquals;
                break;
            default:
                Boolean bool5 = (Boolean) objA;
                Boolean bool6 = (Boolean) obj;
                switch (i5) {
                    case 0:
                        if ((bool5 != null && bool5.booleanValue()) == (bool6 != null && bool6.booleanValue())) {
                            z4 = true;
                        }
                        break;
                    default:
                        if ((bool5 != null && bool5.booleanValue()) == (bool6 != null && bool6.booleanValue())) {
                            z4 = true;
                        }
                        break;
                }
                z3 = !z4;
                break;
        }
        if (z3) {
            View.AccessibilityDelegate accessibilityDelegateC = w0.c(view);
            c cVar = accessibilityDelegateC == null ? null : accessibilityDelegateC instanceof a ? ((a) accessibilityDelegateC).f3012a : new c(accessibilityDelegateC);
            if (cVar == null) {
                cVar = new c();
            }
            w0.l(view, cVar);
            view.setTag(this.f3039a, obj);
            w0.g(view, this.f3042d);
        }
    }
}
