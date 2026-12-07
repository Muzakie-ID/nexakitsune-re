package j;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f2323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f2324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent f2325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f2326d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f2328f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f2330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f2331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f2332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f2333k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2327e = 4096;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2329g = 4096;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f2334l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f2335m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2336n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2337o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2338p = 16;

    public a(Context context, CharSequence charSequence) {
        this.f2331i = context;
        this.f2323a = charSequence;
    }

    @Override // f0.b
    public final r a() {
        return null;
    }

    @Override // f0.b
    public final f0.b b(r rVar) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f2330h;
        if (drawable != null) {
            if (this.f2336n || this.f2337o) {
                this.f2330h = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f2330h = drawableMutate;
                if (this.f2336n) {
                    e0.b.h(drawableMutate, this.f2334l);
                }
                if (this.f2337o) {
                    e0.b.i(this.f2330h, this.f2335m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // f0.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f2329g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f2328f;
    }

    @Override // f0.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f2332j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f2330h;
    }

    @Override // f0.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f2334l;
    }

    @Override // f0.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f2335m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f2325c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // f0.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f2327e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f2326d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f2323a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2324b;
        return charSequence != null ? charSequence : this.f2323a;
    }

    @Override // f0.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f2333k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f2338p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f2338p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f2338p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f2338p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c4) {
        this.f2328f = Character.toLowerCase(c4);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z3) {
        this.f2338p = (z3 ? 1 : 0) | (this.f2338p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z3) {
        this.f2338p = (z3 ? 2 : 0) | (this.f2338p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f2332j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z3) {
        this.f2338p = (z3 ? 16 : 0) | (this.f2338p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f2330h = drawable;
        c();
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2334l = colorStateList;
        this.f2336n = true;
        c();
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2335m = mode;
        this.f2337o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f2325c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c4) {
        this.f2326d = c4;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c4, char c5) {
        this.f2326d = c4;
        this.f2328f = Character.toLowerCase(c5);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i4) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i4) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f2323a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2324b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f2333k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z3) {
        this.f2338p = (this.f2338p & 8) | (z3 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i4) {
        throw new UnsupportedOperationException();
    }

    @Override // f0.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c4, int i4) {
        this.f2328f = Character.toLowerCase(c4);
        this.f2329g = KeyEvent.normalizeMetaState(i4);
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final f0.b setContentDescription(CharSequence charSequence) {
        this.f2332j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i4) {
        Context context = this.f2331i;
        Object obj = b0.e.f632a;
        this.f2330h = b0.c.b(context, i4);
        c();
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c4, int i4) {
        this.f2326d = c4;
        this.f2327e = KeyEvent.normalizeMetaState(i4);
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final MenuItem setShortcut(char c4, char c5, int i4, int i5) {
        this.f2326d = c4;
        this.f2327e = KeyEvent.normalizeMetaState(i4);
        this.f2328f = Character.toLowerCase(c5);
        this.f2329g = KeyEvent.normalizeMetaState(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i4) {
        this.f2323a = this.f2331i.getResources().getString(i4);
        return this;
    }

    @Override // f0.b, android.view.MenuItem
    public final f0.b setTooltipText(CharSequence charSequence) {
        this.f2333k = charSequence;
        return this;
    }
}
