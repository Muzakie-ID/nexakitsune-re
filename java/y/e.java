package y;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f5001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5010j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f5011k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f5012l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5013m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5014n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5015o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5016p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f5017q;

    public e() {
        super(-2, -2);
        this.f5002b = false;
        this.f5003c = 0;
        this.f5004d = 0;
        this.f5005e = -1;
        this.f5006f = -1;
        this.f5007g = 0;
        this.f5008h = 0;
        this.f5017q = new Rect();
    }

    public final boolean a(int i4) {
        if (i4 == 0) {
            return this.f5014n;
        }
        if (i4 != 1) {
            return false;
        }
        return this.f5015o;
    }

    public e(Context context, AttributeSet attributeSet) {
        b bVar;
        super(context, attributeSet);
        this.f5002b = false;
        this.f5003c = 0;
        this.f5004d = 0;
        this.f5005e = -1;
        this.f5006f = -1;
        this.f5007g = 0;
        this.f5008h = 0;
        this.f5017q = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x.a.f4961b);
        this.f5003c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f5006f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f5004d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f5005e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f5007g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f5008h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f5002b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f378t;
            if (TextUtils.isEmpty(string)) {
                bVar = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f378t;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f380v;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f379u);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    bVar = (b) constructor.newInstance(context, attributeSet);
                } catch (Exception e4) {
                    throw new RuntimeException("Could not inflate Behavior subclass " + string, e4);
                }
            }
            this.f5001a = bVar;
        }
        typedArrayObtainStyledAttributes.recycle();
        b bVar2 = this.f5001a;
        if (bVar2 != null) {
            bVar2.g(this);
        }
    }

    public e(e eVar) {
        super((ViewGroup.MarginLayoutParams) eVar);
        this.f5002b = false;
        this.f5003c = 0;
        this.f5004d = 0;
        this.f5005e = -1;
        this.f5006f = -1;
        this.f5007g = 0;
        this.f5008h = 0;
        this.f5017q = new Rect();
    }

    public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f5002b = false;
        this.f5003c = 0;
        this.f5004d = 0;
        this.f5005e = -1;
        this.f5006f = -1;
        this.f5007g = 0;
        this.f5008h = 0;
        this.f5017q = new Rect();
    }

    public e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f5002b = false;
        this.f5003c = 0;
        this.f5004d = 0;
        this.f5005e = -1;
        this.f5006f = -1;
        this.f5007g = 0;
        this.f5008h = 0;
        this.f5017q = new Rect();
    }
}
