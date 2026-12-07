package k0;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f3027c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f3028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f3029b;

    public c() {
        this(f3027c);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f3028a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public d.a b(View view) {
        AccessibilityNodeProvider accessibilityNodeProviderA = b.a(this.f3028a, view);
        if (accessibilityNodeProviderA != null) {
            return new d.a(accessibilityNodeProviderA);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f3028a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, l0.q qVar) {
        this.f3028a.onInitializeAccessibilityNodeInfo(view, qVar.f3470a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f3028a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f3028a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean g(View view, int i4, Bundle bundle) {
        boolean zB;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            if (i5 < listEmptyList.size()) {
                l0.i iVar = (l0.i) listEmptyList.get(i5);
                if (iVar.a() == i4) {
                    l0.d0 d0Var = iVar.f3467d;
                    if (d0Var != null) {
                        Class cls = iVar.f3466c;
                        if (cls != null) {
                            try {
                                androidx.lifecycle.x.q(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                                throw null;
                            } catch (Exception e4) {
                                Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e4);
                            }
                        }
                        zB = d0Var.c(view);
                        break;
                    }
                } else {
                    i5++;
                }
            }
            zB = false;
            break;
        }
        if (!zB) {
            zB = b.b(this.f3028a, view, i4, bundle);
        }
        if (zB || i4 != R.id.accessibility_action_clickable_span || bundle == null) {
            return zB;
        }
        int i6 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i6)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i7 = 0; clickableSpanArr != null && i7 < clickableSpanArr.length; i7++) {
                if (clickableSpan.equals(clickableSpanArr[i7])) {
                    clickableSpan.onClick(view);
                    z3 = true;
                    break;
                }
            }
        }
        return z3;
    }

    public void h(View view, int i4) {
        this.f3028a.sendAccessibilityEvent(view, i4);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f3028a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public c(View.AccessibilityDelegate accessibilityDelegate) {
        this.f3028a = accessibilityDelegate;
        this.f3029b = new a(this);
    }
}
