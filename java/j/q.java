package j;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import f.r0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q implements f0.b {
    public r A;
    public MenuItem.OnActionExpandListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f2460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f2461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f2462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f2463h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f2465j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f2467l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final o f2469n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public i0 f2470o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f2471p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f2472q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f2473r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2480y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f2481z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2464i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2466k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2468m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f2474s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f2475t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2476u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2477v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f2478w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2479x = 16;
    public boolean C = false;

    public q(o oVar, int i4, int i5, int i6, int i7, CharSequence charSequence, int i8) {
        this.f2469n = oVar;
        this.f2456a = i5;
        this.f2457b = i4;
        this.f2458c = i6;
        this.f2459d = i7;
        this.f2460e = charSequence;
        this.f2480y = i8;
    }

    public static void c(int i4, int i5, String str, StringBuilder sb) {
        if ((i4 & i5) == i5) {
            sb.append(str);
        }
    }

    @Override // f0.b
    public final r a() {
        return this.A;
    }

    @Override // f0.b
    public final f0.b b(r rVar) {
        r rVar2 = this.A;
        if (rVar2 != null) {
            rVar2.getClass();
        }
        this.f2481z = null;
        this.A = rVar;
        this.f2469n.p(true);
        r rVar3 = this.A;
        if (rVar3 != null) {
            rVar3.d(new r0(3, this));
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f2480y & 8) == 0) {
            return false;
        }
        if (this.f2481z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f2469n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f2478w && (this.f2476u || this.f2477v)) {
            drawable = drawable.mutate();
            if (this.f2476u) {
                e0.b.h(drawable, this.f2474s);
            }
            if (this.f2477v) {
                e0.b.i(drawable, this.f2475t);
            }
            this.f2478w = false;
        }
        return drawable;
    }

    public final boolean e() {
        r rVar;
        if ((this.f2480y & 8) == 0) {
            return false;
        }
        if (this.f2481z == null && (rVar = this.A) != null) {
            this.f2481z = rVar.b(this);
        }
        return this.f2481z != null;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f2469n.f(this);
        }
        return false;
    }

    public final boolean f() {
        return (this.f2479x & 32) == 32;
    }

    public final void g(boolean z3) {
        if (z3) {
            this.f2479x |= 32;
        } else {
            this.f2479x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f2481z;
        if (view != null) {
            return view;
        }
        r rVar = this.A;
        if (rVar == null) {
            return null;
        }
        View viewB = rVar.b(this);
        this.f2481z = viewB;
        return viewB;
    }

    @Override // f0.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f2466k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f2465j;
    }

    @Override // f0.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f2472q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f2457b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f2467l;
        if (drawable != null) {
            return d(drawable);
        }
        int i4 = this.f2468m;
        if (i4 == 0) {
            return null;
        }
        Drawable drawableJ = d3.g.j(this.f2469n.f2429a, i4);
        this.f2468m = 0;
        this.f2467l = drawableJ;
        return d(drawableJ);
    }

    @Override // f0.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f2474s;
    }

    @Override // f0.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f2475t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f2462g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f2456a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // f0.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f2464i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f2463h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f2458c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f2470o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f2460e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2461f;
        return charSequence != null ? charSequence : this.f2460e;
    }

    @Override // f0.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f2473r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f2470o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f2479x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f2479x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f2479x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        r rVar = this.A;
        if (rVar == null || !rVar.c()) {
            return (this.f2479x & 8) == 0;
        }
        return (this.f2479x & 8) == 0 && this.A.a();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i4;
        this.f2481z = view;
        this.A = null;
        if (view != null && view.getId() == -1 && (i4 = this.f2456a) > 0) {
            view.setId(i4);
        }
        o oVar = this.f2469n;
        oVar.f2439k = true;
        oVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c4) {
        if (this.f2465j == c4) {
            return this;
        }
        this.f2465j = Character.toLowerCase(c4);
        this.f2469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z3) {
        int i4 = this.f2479x;
        int i5 = (z3 ? 1 : 0) | (i4 & (-2));
        this.f2479x = i5;
        if (i4 != i5) {
            this.f2469n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z3) {
        int i4 = this.f2479x;
        if ((i4 & 4) != 0) {
            o oVar = this.f2469n;
            oVar.getClass();
            ArrayList arrayList = oVar.f2434f;
            int size = arrayList.size();
            oVar.w();
            for (int i5 = 0; i5 < size; i5++) {
                q qVar = (q) arrayList.get(i5);
                if (qVar.f2457b == this.f2457b && (qVar.f2479x & 4) != 0 && qVar.isCheckable()) {
                    boolean z4 = qVar == this;
                    int i6 = qVar.f2479x;
                    int i7 = (z4 ? 2 : 0) | (i6 & (-3));
                    qVar.f2479x = i7;
                    if (i6 != i7) {
                        qVar.f2469n.p(false);
                    }
                }
            }
            oVar.v();
        } else {
            int i8 = (i4 & (-3)) | (z3 ? 2 : 0);
            this.f2479x = i8;
            if (i4 != i8) {
                this.f2469n.p(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z3) {
        if (z3) {
            this.f2479x |= 16;
        } else {
            this.f2479x &= -17;
        }
        this.f2469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f2468m = 0;
        this.f2467l = drawable;
        this.f2478w = true;
        this.f2469n.p(false);
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2474s = colorStateList;
        this.f2476u = true;
        this.f2478w = true;
        this.f2469n.p(false);
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2475t = mode;
        this.f2477v = true;
        this.f2478w = true;
        this.f2469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f2462g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c4) {
        if (this.f2463h == c4) {
            return this;
        }
        this.f2463h = c4;
        this.f2469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2471p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c4, char c5) {
        this.f2463h = c4;
        this.f2465j = Character.toLowerCase(c5);
        this.f2469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i4) {
        int i5 = i4 & 3;
        if (i5 != 0 && i5 != 1 && i5 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f2480y = i4;
        o oVar = this.f2469n;
        oVar.f2439k = true;
        oVar.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i4) {
        setShowAsAction(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f2460e = charSequence;
        this.f2469n.p(false);
        i0 i0Var = this.f2470o;
        if (i0Var != null) {
            i0Var.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2461f = charSequence;
        this.f2469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z3) {
        int i4 = this.f2479x;
        int i5 = (z3 ? 0 : 8) | (i4 & (-9));
        this.f2479x = i5;
        if (i4 != i5) {
            o oVar = this.f2469n;
            oVar.f2436h = true;
            oVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f2460e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // f0.b, android.view.MenuItem
    public final f0.b setContentDescription(CharSequence charSequence) {
        this.f2472q = charSequence;
        this.f2469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i4) {
        this.f2467l = null;
        this.f2468m = i4;
        this.f2478w = true;
        this.f2469n.p(false);
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c4, int i4) {
        if (this.f2463h == c4 && this.f2464i == i4) {
            return this;
        }
        this.f2463h = c4;
        this.f2464i = KeyEvent.normalizeMetaState(i4);
        this.f2469n.p(false);
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final f0.b setTooltipText(CharSequence charSequence) {
        this.f2473r = charSequence;
        this.f2469n.p(false);
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c4, int i4) {
        if (this.f2465j == c4 && this.f2466k == i4) {
            return this;
        }
        this.f2465j = Character.toLowerCase(c4);
        this.f2466k = KeyEvent.normalizeMetaState(i4);
        this.f2469n.p(false);
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final MenuItem setShortcut(char c4, char c5, int i4, int i5) {
        this.f2463h = c4;
        this.f2464i = KeyEvent.normalizeMetaState(i4);
        this.f2465j = Character.toLowerCase(c5);
        this.f2466k = KeyEvent.normalizeMetaState(i5);
        this.f2469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i4) {
        setTitle(this.f2469n.f2429a.getString(i4));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i4) {
        int i5;
        Context context = this.f2469n.f2429a;
        View viewInflate = LayoutInflater.from(context).inflate(i4, (ViewGroup) new LinearLayout(context), false);
        this.f2481z = viewInflate;
        this.A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i5 = this.f2456a) > 0) {
            viewInflate.setId(i5);
        }
        o oVar = this.f2469n;
        oVar.f2439k = true;
        oVar.p(true);
        return this;
    }
}
