package u0;

import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.WeakHashMap;
import k0.f0;
import k0.g0;
import k0.w0;
import l0.i;
import l0.q;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f4646d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f4647e;

    public b(DrawerLayout drawerLayout) {
        this.f4647e = drawerLayout;
    }

    @Override // k0.c
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            return this.f3028a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
        accessibilityEvent.getText();
        DrawerLayout drawerLayout = this.f4647e;
        View viewF = drawerLayout.f();
        if (viewF == null) {
            return true;
        }
        int iH = drawerLayout.h(viewF);
        drawerLayout.getClass();
        WeakHashMap weakHashMap = w0.f3122a;
        Gravity.getAbsoluteGravity(iH, g0.d(drawerLayout));
        return true;
    }

    @Override // k0.c
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
    }

    @Override // k0.c
    public final void d(View view, q qVar) {
        boolean z3 = DrawerLayout.E;
        AccessibilityNodeInfo accessibilityNodeInfo = qVar.f3470a;
        View.AccessibilityDelegate accessibilityDelegate = this.f3028a;
        if (z3) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        } else {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoObtain);
            qVar.f3472c = -1;
            accessibilityNodeInfo.setSource(view);
            WeakHashMap weakHashMap = w0.f3122a;
            Object objF = f0.f(view);
            if (objF instanceof View) {
                qVar.f3471b = -1;
                accessibilityNodeInfo.setParent((View) objF);
            }
            Rect rect = this.f4646d;
            accessibilityNodeInfoObtain.getBoundsInScreen(rect);
            accessibilityNodeInfo.setBoundsInScreen(rect);
            accessibilityNodeInfo.setVisibleToUser(accessibilityNodeInfoObtain.isVisibleToUser());
            accessibilityNodeInfo.setPackageName(accessibilityNodeInfoObtain.getPackageName());
            qVar.i(accessibilityNodeInfoObtain.getClassName());
            accessibilityNodeInfo.setContentDescription(accessibilityNodeInfoObtain.getContentDescription());
            accessibilityNodeInfo.setEnabled(accessibilityNodeInfoObtain.isEnabled());
            accessibilityNodeInfo.setFocused(accessibilityNodeInfoObtain.isFocused());
            accessibilityNodeInfo.setAccessibilityFocused(accessibilityNodeInfoObtain.isAccessibilityFocused());
            accessibilityNodeInfo.setSelected(accessibilityNodeInfoObtain.isSelected());
            qVar.a(accessibilityNodeInfoObtain.getActions());
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup.getChildAt(i4);
                if (DrawerLayout.j(childAt)) {
                    accessibilityNodeInfo.addChild(childAt);
                }
            }
        }
        qVar.i("androidx.drawerlayout.widget.DrawerLayout");
        accessibilityNodeInfo.setFocusable(false);
        accessibilityNodeInfo.setFocused(false);
        accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) i.f3454e.f3464a);
        accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) i.f3455f.f3464a);
    }

    @Override // k0.c
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        if (DrawerLayout.E || DrawerLayout.j(view)) {
            return this.f3028a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
        return false;
    }
}
