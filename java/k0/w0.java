package k0;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import top.niunaijun.blackbox.R;
import top.niunaijun.blackbox.utils.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap f3122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f3123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f3124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f3125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a0 f3126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c0 f3127f;

    static {
        new AtomicInteger(1);
        f3122a = null;
        f3124c = false;
        f3125d = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        f3126e = new a0();
        f3127f = new c0();
    }

    public static j1 a(View view) {
        if (f3122a == null) {
            f3122a = new WeakHashMap();
        }
        j1 j1Var = (j1) f3122a.get(view);
        if (j1Var != null) {
            return j1Var;
        }
        j1 j1Var2 = new j1(view);
        f3122a.put(view, j1Var2);
        return j1Var2;
    }

    public static boolean b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = v0.f3111d;
        v0 v0Var = (v0) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (v0Var == null) {
            v0Var = new v0();
            v0Var.f3112a = null;
            v0Var.f3113b = null;
            v0Var.f3114c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, v0Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = v0Var.f3112a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = v0.f3111d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (v0Var.f3112a == null) {
                            v0Var.f3112a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = v0.f3111d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                v0Var.f3112a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    v0Var.f3112a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        View viewA = v0Var.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (v0Var.f3113b == null) {
                    v0Var.f3113b = new SparseArray();
                }
                v0Var.f3113b.put(keyCode, new WeakReference(viewA));
            }
        }
        return viewA != null;
    }

    public static View.AccessibilityDelegate c(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return q0.a(view);
        }
        if (f3124c) {
            return null;
        }
        if (f3123b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f3123b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f3124c = true;
                return null;
            }
        }
        try {
            Object obj = f3123b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f3124c = true;
            return null;
        }
    }

    public static CharSequence d(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = p0.b(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] f(View view) {
        return Build.VERSION.SDK_INT >= 31 ? s0.a(view) : (String[]) view.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void g(View view, int i4) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z3 = d(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (i0.a(view) != 0 || z3) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z3 ? 32 : FileUtils.FileMode.MODE_ISUID);
                i0.g(accessibilityEventObtain, i4);
                if (z3) {
                    accessibilityEventObtain.getText().add(d(view));
                    if (f0.c(view) == 0) {
                        f0.s(view, 1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i4 != 32) {
                if (view.getParent() != null) {
                    try {
                        i0.e(view.getParent(), view, view, i4);
                        return;
                    } catch (AbstractMethodError e4) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e4);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            i0.g(accessibilityEventObtain2, i4);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(d(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h h(View view, h hVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + hVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return s0.b(view, hVar);
        }
        u uVar = (u) view.getTag(R.id.tag_on_receive_content_listener);
        v vVar = f3126e;
        if (uVar == null) {
            if (view instanceof v) {
                vVar = (v) view;
            }
            return vVar.a(hVar);
        }
        h hVarA = ((o0.u) uVar).a(view, hVar);
        if (hVarA == null) {
            return null;
        }
        if (view instanceof v) {
            vVar = (v) view;
        }
        return vVar.a(hVarA);
    }

    public static void i(View view, int i4) {
        ArrayList arrayListE = e(view);
        for (int i5 = 0; i5 < arrayListE.size(); i5++) {
            if (((l0.i) arrayListE.get(i5)).a() == i4) {
                arrayListE.remove(i5);
                return;
            }
        }
    }

    public static void j(View view, l0.i iVar, l0.d0 d0Var) {
        c cVar;
        if (d0Var == null) {
            i(view, iVar.a());
            g(view, 0);
            return;
        }
        l0.i iVar2 = new l0.i(null, iVar.f3465b, null, d0Var, iVar.f3466c);
        View.AccessibilityDelegate accessibilityDelegateC = c(view);
        if (accessibilityDelegateC == null) {
            cVar = null;
        } else {
            cVar = accessibilityDelegateC instanceof a ? ((a) accessibilityDelegateC).f3012a : new c(accessibilityDelegateC);
        }
        if (cVar == null) {
            cVar = new c();
        }
        l(view, cVar);
        i(view, iVar2.a());
        e(view).add(iVar2);
        g(view, 0);
    }

    public static void k(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i4) {
        if (Build.VERSION.SDK_INT >= 29) {
            q0.d(view, context, iArr, attributeSet, typedArray, i4, 0);
        }
    }

    public static void l(View view, c cVar) {
        if (cVar == null && (c(view) instanceof a)) {
            cVar = new c();
        }
        if (f0.c(view) == 0) {
            f0.s(view, 1);
        }
        view.setAccessibilityDelegate(cVar == null ? null : cVar.f3029b);
    }

    public static void m(View view, CharSequence charSequence) {
        new b0(R.id.tag_accessibility_pane_title, 8, 28, 1 == true ? 1 : 0).b(view, charSequence);
        c0 c0Var = f3127f;
        if (charSequence == null) {
            c0Var.f3030a.remove(view);
            view.removeOnAttachStateChangeListener(c0Var);
            f0.o(view.getViewTreeObserver(), c0Var);
        } else {
            c0Var.f3030a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(c0Var);
            if (i0.b(view)) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(c0Var);
            }
        }
    }
}
