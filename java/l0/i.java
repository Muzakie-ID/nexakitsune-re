package l0;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.utils.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f3454e = new i(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f3455f = new i(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f3456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f3457h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f3458i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f3459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i f3460k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i f3461l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i f3462m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i f3463n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f3466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f3467d;

    static {
        new i(4);
        new i(8);
        f3456g = new i(16);
        new i(32);
        new i(64);
        new i(128);
        new i(256, w.class);
        new i(512, w.class);
        new i(1024, x.class);
        new i(FileUtils.FileMode.MODE_ISUID, x.class);
        f3457h = new i(4096);
        f3458i = new i(JarConfig.DEFAULT_BUFFER_SIZE);
        new i(16384);
        new i(JarConfig.MAX_BUFFER_SIZE);
        new i(65536);
        new i(131072, b0.class);
        f3459j = new i(262144);
        f3460k = new i(524288);
        f3461l = new i(1048576);
        new i(2097152, c0.class);
        int i4 = Build.VERSION.SDK_INT;
        new i(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new i(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, z.class);
        f3462m = new i(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new i(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f3463n = new i(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new i(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        new i(i4 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new i(i4 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new i(i4 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new i(i4 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new i(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new i(i4 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, null, a0.class);
        new i(i4 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, y.class);
        new i(i4 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new i(i4 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new i(i4 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new i(i4 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new i(i4 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new i(i4 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new i(i4 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new i(i4 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new i(i4 >= 34 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION : null, R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public i(int i4) {
        this(null, i4, null, null, null);
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f3464a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof i)) {
            return false;
        }
        Object obj2 = ((i) obj).f3464a;
        Object obj3 = this.f3464a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f3464a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strD = q.d(this.f3465b);
        if (strD.equals("ACTION_UNKNOWN")) {
            Object obj = this.f3464a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strD = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strD);
        return sb.toString();
    }

    public i(int i4, Class cls) {
        this(null, i4, null, null, cls);
    }

    public i(Object obj, int i4, String str, d0 d0Var, Class cls) {
        this.f3465b = i4;
        this.f3467d = d0Var;
        if (obj == null) {
            this.f3464a = new AccessibilityNodeInfo.AccessibilityAction(i4, str);
        } else {
            this.f3464a = obj;
        }
        this.f3466c = cls;
    }
}
