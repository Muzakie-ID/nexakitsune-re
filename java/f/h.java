package f;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public final int A;
    public final int B;
    public final boolean C;
    public final f D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f1442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f1443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f1445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AlertController$RecycleListView f1446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f1447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1448h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Button f1450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Button f1451k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f1452l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Message f1453m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f1454n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f1455o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public NestedScrollView f1456p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f1458r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ImageView f1459s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TextView f1460t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f1461u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f1462v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ListAdapter f1463w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f1465y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f1466z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1449i = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1457q = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1464x = -1;
    public final b E = new b(0, this);

    public h(Context context, i0 i0Var, Window window) {
        this.f1441a = context;
        this.f1442b = i0Var;
        this.f1443c = window;
        this.D = new f(i0Var);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, e.a.f1326e, R.attr.alertDialogStyle, 0);
        this.f1465y = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f1466z = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.A = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.B = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.C = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f1444d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        i0Var.f().i(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void b(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    public static ViewGroup c(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }
}
