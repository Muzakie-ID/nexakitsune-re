package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import e.a;
import f.c;
import j.d0;
import j.o;
import j.q;
import java.util.WeakHashMap;
import k0.f0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements d0, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f210k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f211l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f212m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Drawable f213n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f214o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutInflater f215p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f216q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c cVarW = c.w(getContext(), attributeSet, a.f1339r, R.attr.listMenuViewStyle);
        this.f209j = cVarW.m(5);
        this.f210k = cVarW.r(1, -1);
        this.f212m = cVarW.i(7, false);
        this.f211l = context;
        this.f213n = cVarW.m(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f214o = typedArrayObtainStyledAttributes.hasValue(0);
        cVarW.x();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f215p == null) {
            this.f215p = LayoutInflater.from(getContext());
        }
        return this.f215p;
    }

    private void setSubMenuArrowVisible(boolean z3) {
        ImageView imageView = this.f206g;
        if (imageView != null) {
            imageView.setVisibility(z3 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f207h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f207h.getLayoutParams();
        rect.top = this.f207h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    @Override // j.d0
    public final void c(q qVar) {
        boolean z3;
        int i4;
        String string;
        this.f200a = qVar;
        setVisibility(qVar.isVisible() ? 0 : 8);
        setTitle(qVar.f2460e);
        setCheckable(qVar.isCheckable());
        if (qVar.f2469n.o()) {
            if ((qVar.f2469n.n() ? qVar.f2465j : qVar.f2463h) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        qVar.f2469n.n();
        if (z3) {
            q qVar2 = this.f200a;
            if (qVar2.f2469n.o()) {
                i4 = (qVar2.f2469n.n() ? qVar2.f2465j : qVar2.f2463h) == 0 ? 8 : 0;
            }
        }
        if (i4 == 0) {
            TextView textView = this.f205f;
            q qVar3 = this.f200a;
            char c4 = qVar3.f2469n.n() ? qVar3.f2465j : qVar3.f2463h;
            if (c4 == 0) {
                string = "";
            } else {
                o oVar = qVar3.f2469n;
                Resources resources = oVar.f2429a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(oVar.f2429a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i5 = oVar.n() ? qVar3.f2466k : qVar3.f2464i;
                q.c(i5, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb);
                q.c(i5, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb);
                q.c(i5, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb);
                q.c(i5, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb);
                q.c(i5, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb);
                q.c(i5, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb);
                if (c4 == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c4 == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c4 != ' ') {
                    sb.append(c4);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f205f.getVisibility() != i4) {
            this.f205f.setVisibility(i4);
        }
        setIcon(qVar.getIcon());
        setEnabled(qVar.isEnabled());
        setSubMenuArrowVisible(qVar.hasSubMenu());
        setContentDescription(qVar.f2472q);
    }

    @Override // j.d0
    public q getItemData() {
        return this.f200a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = w0.f3122a;
        f0.q(this, this.f209j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f203d = textView;
        int i4 = this.f210k;
        if (i4 != -1) {
            textView.setTextAppearance(this.f211l, i4);
        }
        this.f205f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f206g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f213n);
        }
        this.f207h = (ImageView) findViewById(R.id.group_divider);
        this.f208i = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        if (this.f201b != null && this.f212m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f201b.getLayoutParams();
            int i6 = layoutParams.height;
            if (i6 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i6;
            }
        }
        super.onMeasure(i4, i5);
    }

    public void setCheckable(boolean z3) {
        CompoundButton compoundButton;
        View view;
        if (!z3 && this.f202c == null && this.f204e == null) {
            return;
        }
        if ((this.f200a.f2479x & 4) != 0) {
            if (this.f202c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f202c = radioButton;
                LinearLayout linearLayout = this.f208i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f202c;
            view = this.f204e;
        } else {
            if (this.f204e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f204e = checkBox;
                LinearLayout linearLayout2 = this.f208i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f204e;
            view = this.f202c;
        }
        if (z3) {
            compoundButton.setChecked(this.f200a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f204e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f202c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z3) {
        CompoundButton compoundButton;
        if ((this.f200a.f2479x & 4) != 0) {
            if (this.f202c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f202c = radioButton;
                LinearLayout linearLayout = this.f208i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f202c;
        } else {
            if (this.f204e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f204e = checkBox;
                LinearLayout linearLayout2 = this.f208i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f204e;
        }
        compoundButton.setChecked(z3);
    }

    public void setForceShowIcon(boolean z3) {
        this.f216q = z3;
        this.f212m = z3;
    }

    public void setGroupDividerEnabled(boolean z3) {
        ImageView imageView = this.f207h;
        if (imageView != null) {
            imageView.setVisibility((this.f214o || !z3) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f200a.f2469n.getClass();
        boolean z3 = this.f216q;
        if (z3 || this.f212m) {
            ImageView imageView = this.f201b;
            if (imageView == null && drawable == null && !this.f212m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f201b = imageView2;
                LinearLayout linearLayout = this.f208i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f212m) {
                this.f201b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f201b;
            if (!z3) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f201b.getVisibility() != 0) {
                this.f201b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f203d.getVisibility() != 8) {
                this.f203d.setVisibility(8);
            }
        } else {
            this.f203d.setText(charSequence);
            if (this.f203d.getVisibility() != 0) {
                this.f203d.setVisibility(0);
            }
        }
    }
}
