package i;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.x;
import j.r;
import j.w;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ l E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f2208a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f2218k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f2219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2220m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f2221n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2222o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f2223p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2224q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2225r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2226s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2227t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2228u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2229v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2230w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f2231x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f2232y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public r f2233z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2209b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2210c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2211d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2212e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2213f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2214g = true;

    public k(l lVar, Menu menu) {
        this.E = lVar;
        this.f2208a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.f2238c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e4) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e4);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z3 = false;
        menuItem.setChecked(this.f2226s).setVisible(this.f2227t).setEnabled(this.f2228u).setCheckable(this.f2225r >= 1).setTitleCondensed(this.f2219l).setIcon(this.f2220m);
        int i4 = this.f2229v;
        if (i4 >= 0) {
            menuItem.setShowAsAction(i4);
        }
        String str = this.f2232y;
        l lVar = this.E;
        if (str != null) {
            if (lVar.f2238c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (lVar.f2239d == null) {
                lVar.f2239d = l.a(lVar.f2238c);
            }
            Object obj = lVar.f2239d;
            String str2 = this.f2232y;
            j jVar = new j();
            jVar.f2206a = obj;
            Class<?> cls = obj.getClass();
            try {
                jVar.f2207b = cls.getMethod(str2, j.f2205c);
                menuItem.setOnMenuItemClickListener(jVar);
            } catch (Exception e4) {
                StringBuilder sbI = x.i("Couldn't resolve menu item onClick handler ", str2, " in class ");
                sbI.append(cls.getName());
                InflateException inflateException = new InflateException(sbI.toString());
                inflateException.initCause(e4);
                throw inflateException;
            }
        }
        if (this.f2225r >= 2) {
            if (menuItem instanceof j.q) {
                j.q qVar = (j.q) menuItem;
                qVar.f2479x = (qVar.f2479x & (-5)) | 4;
            } else if (menuItem instanceof w) {
                w wVar = (w) menuItem;
                try {
                    Method method = wVar.f2491e;
                    f0.b bVar = wVar.f2490d;
                    if (method == null) {
                        wVar.f2491e = bVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    wVar.f2491e.invoke(bVar, Boolean.TRUE);
                } catch (Exception e5) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e5);
                }
            }
        }
        String str3 = this.f2231x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, l.f2234e, lVar.f2236a));
            z3 = true;
        }
        int i5 = this.f2230w;
        if (i5 > 0) {
            if (z3) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i5);
            }
        }
        r rVar = this.f2233z;
        if (rVar != null) {
            if (menuItem instanceof f0.b) {
                ((f0.b) menuItem).b(rVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z4 = menuItem instanceof f0.b;
        if (z4) {
            ((f0.b) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            k0.o.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z4) {
            ((f0.b) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            k0.o.m(menuItem, charSequence2);
        }
        char c4 = this.f2221n;
        int i6 = this.f2222o;
        if (z4) {
            ((f0.b) menuItem).setAlphabeticShortcut(c4, i6);
        } else if (Build.VERSION.SDK_INT >= 26) {
            k0.o.g(menuItem, c4, i6);
        }
        char c5 = this.f2223p;
        int i7 = this.f2224q;
        if (z4) {
            ((f0.b) menuItem).setNumericShortcut(c5, i7);
        } else if (Build.VERSION.SDK_INT >= 26) {
            k0.o.k(menuItem, c5, i7);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z4) {
                ((f0.b) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                k0.o.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z4) {
                ((f0.b) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                k0.o.i(menuItem, colorStateList);
            }
        }
    }
}
