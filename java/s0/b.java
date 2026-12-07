package s0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import k0.f0;
import k0.g0;
import k0.w0;
import l0.q;
import l0.v;
import p.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends k0.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Rect f4355n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final g2.e f4356o = new g2.e(9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final g2.e f4357p = new g2.e(10);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f4362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f4363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f4364j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f4358d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f4359e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f4360f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f4361g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4365k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4366l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4367m = Integer.MIN_VALUE;

    public b(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f4363i = view;
        this.f4362h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = w0.f3122a;
        if (f0.c(view) == 0) {
            f0.s(view, 1);
        }
    }

    @Override // k0.c
    public final d.a b(View view) {
        if (this.f4364j == null) {
            this.f4364j = new a(this);
        }
        return this.f4364j;
    }

    @Override // k0.c
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
    }

    @Override // k0.c
    public final void d(View view, q qVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f3028a;
        AccessibilityNodeInfo accessibilityNodeInfo = qVar.f3470a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = ((u1.d) this).f4665q;
        accessibilityNodeInfo.setCheckable(chip.d());
        accessibilityNodeInfo.setClickable(chip.isClickable());
        qVar.i(chip.getAccessibilityClassName());
        qVar.k(chip.getText());
    }

    public final boolean j(int i4) {
        if (this.f4366l != i4) {
            return false;
        }
        this.f4366l = Integer.MIN_VALUE;
        u1.d dVar = (u1.d) this;
        if (i4 == 1) {
            Chip chip = dVar.f4665q;
            chip.f848m = false;
            chip.refreshDrawableState();
        }
        q(i4, 8);
        return true;
    }

    public final q k(int i4) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        q qVar = new q(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        qVar.i("android.view.View");
        Rect rect = f4355n;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        qVar.f3471b = -1;
        View view = this.f4363i;
        accessibilityNodeInfoObtain.setParent(view);
        o(i4, qVar);
        if (qVar.g() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f4359e;
        qVar.f(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
        qVar.f3472c = i4;
        accessibilityNodeInfoObtain.setSource(view, i4);
        if (this.f4365k == i4) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            qVar.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            qVar.a(64);
        }
        boolean z3 = this.f4366l == i4;
        if (z3) {
            qVar.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            qVar.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z3);
        int[] iArr = this.f4361g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.f4358d;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            qVar.f(rect3);
            if (qVar.f3471b != -1) {
                q qVar2 = new q(AccessibilityNodeInfo.obtain());
                for (int i5 = qVar.f3471b; i5 != -1; i5 = qVar2.f3471b) {
                    qVar2.f3471b = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo = qVar2.f3470a;
                    accessibilityNodeInfo.setParent(view, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    o(i5, qVar2);
                    qVar2.f(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f4360f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = qVar.f3470a;
                accessibilityNodeInfo2.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > 0.0f && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null) {
                        accessibilityNodeInfo2.setVisibleToUser(true);
                    }
                }
            }
        }
        return qVar;
    }

    public abstract void l(ArrayList arrayList);

    /* JADX WARN: Code duplicated, block: B:115:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:54:0x0112  */
    /* JADX WARN: Code duplicated, block: B:57:0x011f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a8  */
    public final boolean m(int i4, Rect rect) {
        int i5;
        int i6;
        Object obj;
        q qVar;
        int i7;
        Rect rect2;
        int i8;
        Rect rect3;
        int i9;
        q qVar2;
        int i10;
        int iM;
        int iO;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        l lVar = new l();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            lVar.d(((Integer) arrayList.get(i11)).intValue(), k(((Integer) arrayList.get(i11)).intValue()));
        }
        int i12 = this.f4366l;
        int i13 = Integer.MIN_VALUE;
        q qVar3 = i12 == Integer.MIN_VALUE ? null : (q) lVar.c(i12, null);
        g2.e eVar = f4356o;
        g2.e eVar2 = f4357p;
        View view = this.f4363i;
        if (i4 == 1 || i4 == 2) {
            i5 = 0;
            i6 = -1;
            WeakHashMap weakHashMap = w0.f3122a;
            boolean z3 = g0.d(view) == 1;
            eVar2.getClass();
            int i14 = lVar.f4010e;
            ArrayList arrayList2 = new ArrayList(i14);
            for (int i15 = 0; i15 < i14; i15++) {
                arrayList2.add((q) lVar.f4009d[i15]);
            }
            Collections.sort(arrayList2, new c(z3, eVar));
            if (i4 == 1) {
                int size = arrayList2.size();
                if (qVar3 != null) {
                    size = arrayList2.indexOf(qVar3);
                }
                int i16 = size - 1;
                if (i16 >= 0) {
                    obj = arrayList2.get(i16);
                } else {
                    obj = null;
                }
            } else {
                if (i4 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (qVar3 == null ? -1 : arrayList2.lastIndexOf(qVar3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            qVar = (q) obj;
        } else {
            if (i4 != 17 && i4 != 33 && i4 != 66 && i4 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i17 = this.f4366l;
            if (i17 != Integer.MIN_VALUE) {
                n(i17).f(rect4);
            } else {
                if (rect != null) {
                    rect4.set(rect);
                } else {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    if (i4 == 17) {
                        i6 = -1;
                        rect4.set(width, 0, width, height);
                    } else if (i4 == 33) {
                        i6 = -1;
                        rect4.set(0, height, width, height);
                    } else if (i4 == 66) {
                        rect4.set(-1, 0, -1, height);
                        i6 = -1;
                    } else {
                        if (i4 != 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        rect4.set(0, -1, width, -1);
                        i6 = -1;
                    }
                }
                rect2 = new Rect(rect4);
                if (i4 != 17) {
                    i5 = 0;
                    rect2.offset(rect4.width() + 1, 0);
                } else if (i4 != 33) {
                    i5 = 0;
                    rect2.offset(0, rect4.height() + 1);
                } else if (i4 != 66) {
                    i5 = 0;
                    rect2.offset(-(rect4.width() + 1), 0);
                } else {
                    if (i4 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i5 = 0;
                    rect2.offset(0, -(rect4.height() + 1));
                }
                eVar2.getClass();
                i8 = lVar.f4010e;
                rect3 = new Rect();
                qVar = null;
                for (i9 = i5; i9 < i8; i9++) {
                    qVar2 = (q) lVar.f4009d[i9];
                    if (qVar2 == qVar3) {
                        eVar.getClass();
                        qVar2.f(rect3);
                        if (e2.a.D(i4, rect4, rect3)) {
                            if (e2.a.D(i4, rect4, rect2) || e2.a.f(i4, rect4, rect3, rect2)) {
                                rect2.set(rect3);
                                qVar = qVar2;
                            } else if (e2.a.f(i4, rect4, rect2, rect3)) {
                                int iM2 = e2.a.M(i4, rect4, rect3);
                                int iO2 = e2.a.O(i4, rect4, rect3);
                                i10 = (iO2 * iO2) + (iM2 * 13 * iM2);
                                iM = e2.a.M(i4, rect4, rect2);
                                iO = e2.a.O(i4, rect4, rect2);
                                if (i10 < (iO * iO) + (iM * 13 * iM)) {
                                    rect2.set(rect3);
                                    qVar = qVar2;
                                }
                            }
                        }
                    }
                }
            }
            i6 = -1;
            rect2 = new Rect(rect4);
            if (i4 != 17) {
                i5 = 0;
                rect2.offset(rect4.width() + 1, 0);
            } else if (i4 != 33) {
                i5 = 0;
                rect2.offset(0, rect4.height() + 1);
            } else if (i4 != 66) {
                i5 = 0;
                rect2.offset(-(rect4.width() + 1), 0);
            } else {
                if (i4 == 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                i5 = 0;
                rect2.offset(0, -(rect4.height() + 1));
            }
            eVar2.getClass();
            i8 = lVar.f4010e;
            rect3 = new Rect();
            qVar = null;
            while (i9 < i8) {
                qVar2 = (q) lVar.f4009d[i9];
                if (qVar2 == qVar3) {
                    eVar.getClass();
                    qVar2.f(rect3);
                    if (e2.a.D(i4, rect4, rect3)) {
                        if (e2.a.D(i4, rect4, rect2)) {
                            rect2.set(rect3);
                            qVar = qVar2;
                        } else if (e2.a.f(i4, rect4, rect2, rect3)) {
                            int iM3 = e2.a.M(i4, rect4, rect3);
                            int iO3 = e2.a.O(i4, rect4, rect3);
                            i10 = (iO3 * iO3) + (iM3 * 13 * iM3);
                            iM = e2.a.M(i4, rect4, rect2);
                            iO = e2.a.O(i4, rect4, rect2);
                            if (i10 < (iO * iO) + (iM * 13 * iM)) {
                                rect2.set(rect3);
                                qVar = qVar2;
                            }
                        }
                    }
                }
            }
        }
        q qVar4 = qVar;
        if (qVar4 != null) {
            int i18 = i5;
            while (true) {
                if (i18 >= lVar.f4010e) {
                    i7 = i6;
                    break;
                }
                if (lVar.f4009d[i18] == qVar4) {
                    i7 = i18;
                    break;
                }
                i18++;
            }
            i13 = lVar.f4008c[i7];
        }
        return p(i13);
    }

    public final q n(int i4) {
        if (i4 != -1) {
            return k(i4);
        }
        View view = this.f4363i;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        q qVar = new q(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = w0.f3122a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            qVar.f3470a.addChild(view, ((Integer) arrayList.get(i5)).intValue());
        }
        return qVar;
    }

    public abstract void o(int i4, q qVar);

    public final boolean p(int i4) {
        int i5;
        View view = this.f4363i;
        if ((!view.isFocused() && !view.requestFocus()) || (i5 = this.f4366l) == i4) {
            return false;
        }
        if (i5 != Integer.MIN_VALUE) {
            j(i5);
        }
        if (i4 == Integer.MIN_VALUE) {
            return false;
        }
        this.f4366l = i4;
        u1.d dVar = (u1.d) this;
        if (i4 == 1) {
            Chip chip = dVar.f4665q;
            chip.f848m = true;
            chip.refreshDrawableState();
        }
        q(i4, 8);
        return true;
    }

    public final void q(int i4, int i5) {
        View view;
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i4 == Integer.MIN_VALUE || !this.f4362h.isEnabled() || (parent = (view = this.f4363i).getParent()) == null) {
            return;
        }
        if (i4 != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i5);
            q qVarN = n(i4);
            accessibilityEventObtain.getText().add(qVarN.g());
            AccessibilityNodeInfo accessibilityNodeInfo = qVarN.f3470a;
            accessibilityEventObtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            accessibilityEventObtain.setScrollable(accessibilityNodeInfo.isScrollable());
            accessibilityEventObtain.setPassword(accessibilityNodeInfo.isPassword());
            accessibilityEventObtain.setEnabled(accessibilityNodeInfo.isEnabled());
            accessibilityEventObtain.setChecked(accessibilityNodeInfo.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(accessibilityNodeInfo.getClassName());
            v.a(accessibilityEventObtain, view, i4);
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i5);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }
}
