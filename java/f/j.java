package f;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import java.util.WeakHashMap;
import k.e2;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i0 implements DialogInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f1472f;

    public j(Context context, int i4) {
        super(context, j(context, i4));
        this.f1472f = new h(getContext(), this, getWindow());
    }

    public static int j(Context context, int i4) {
        if (((i4 >>> 24) & 255) >= 1) {
            return i4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // f.i0, a.q, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i4;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        h hVar = this.f1472f;
        hVar.f1442b.setContentView(hVar.f1465y);
        Window window = hVar.f1443c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        View viewInflate = hVar.f1447g;
        Context context = hVar.f1441a;
        if (viewInflate == null) {
            viewInflate = hVar.f1448h != 0 ? LayoutInflater.from(context).inflate(hVar.f1448h, viewGroup, false) : null;
        }
        boolean z3 = viewInflate != null;
        if (!z3 || !h.a(viewInflate)) {
            window.setFlags(131072, 131072);
        }
        if (z3) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (hVar.f1449i) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (hVar.f1446f != null) {
                ((LinearLayout.LayoutParams) ((e2) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupC = h.c(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupC2 = h.c(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupC3 = h.c(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        hVar.f1456p = nestedScrollView;
        nestedScrollView.setFocusable(false);
        hVar.f1456p.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupC2.findViewById(android.R.id.message);
        hVar.f1461u = textView;
        if (textView != null) {
            textView.setVisibility(8);
            hVar.f1456p.removeView(hVar.f1461u);
            if (hVar.f1446f != null) {
                ViewGroup viewGroup2 = (ViewGroup) hVar.f1456p.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(hVar.f1456p);
                viewGroup2.removeViewAt(iIndexOfChild);
                viewGroup2.addView(hVar.f1446f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroupC2.setVisibility(8);
            }
        }
        Button button = (Button) viewGroupC3.findViewById(android.R.id.button1);
        hVar.f1450j = button;
        b bVar = hVar.E;
        button.setOnClickListener(bVar);
        hVar.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        int i5 = hVar.f1444d;
        if (zIsEmpty) {
            hVar.getClass();
            hVar.f1450j.setVisibility(8);
            i4 = 0;
        } else {
            Button button2 = hVar.f1450j;
            hVar.getClass();
            button2.setText((CharSequence) null);
            hVar.getClass();
            hVar.f1450j.setVisibility(0);
            i4 = 1;
        }
        Button button3 = (Button) viewGroupC3.findViewById(android.R.id.button2);
        hVar.f1451k = button3;
        button3.setOnClickListener(bVar);
        if (TextUtils.isEmpty(hVar.f1452l) && hVar.f1454n == null) {
            hVar.f1451k.setVisibility(8);
        } else {
            hVar.f1451k.setText(hVar.f1452l);
            Drawable drawable = hVar.f1454n;
            if (drawable != null) {
                drawable.setBounds(0, 0, i5, i5);
                hVar.f1451k.setCompoundDrawables(hVar.f1454n, null, null, null);
            }
            hVar.f1451k.setVisibility(0);
            i4 |= 2;
        }
        Button button4 = (Button) viewGroupC3.findViewById(android.R.id.button3);
        hVar.f1455o = button4;
        button4.setOnClickListener(bVar);
        hVar.getClass();
        if (TextUtils.isEmpty(null)) {
            hVar.getClass();
            hVar.f1455o.setVisibility(8);
        } else {
            Button button5 = hVar.f1455o;
            hVar.getClass();
            button5.setText((CharSequence) null);
            hVar.getClass();
            hVar.f1455o.setVisibility(0);
            i4 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i4 == 1) {
                Button button6 = hVar.f1450j;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button6.setLayoutParams(layoutParams);
            } else if (i4 == 2) {
                Button button7 = hVar.f1451k;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button7.setLayoutParams(layoutParams2);
            } else if (i4 == 4) {
                Button button8 = hVar.f1455o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button8.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button8.setLayoutParams(layoutParams3);
            }
        }
        if (i4 == 0) {
            viewGroupC3.setVisibility(8);
        }
        if (hVar.f1462v != null) {
            viewGroupC.addView(hVar.f1462v, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            hVar.f1459s = (ImageView) window.findViewById(android.R.id.icon);
            if ((!TextUtils.isEmpty(hVar.f1445e)) && hVar.C) {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                hVar.f1460t = textView2;
                textView2.setText(hVar.f1445e);
                int i6 = hVar.f1457q;
                if (i6 != 0) {
                    hVar.f1459s.setImageResource(i6);
                } else {
                    Drawable drawable2 = hVar.f1458r;
                    if (drawable2 != null) {
                        hVar.f1459s.setImageDrawable(drawable2);
                    } else {
                        hVar.f1460t.setPadding(hVar.f1459s.getPaddingLeft(), hVar.f1459s.getPaddingTop(), hVar.f1459s.getPaddingRight(), hVar.f1459s.getPaddingBottom());
                        hVar.f1459s.setVisibility(8);
                    }
                }
            } else {
                window.findViewById(R.id.title_template).setVisibility(8);
                hVar.f1459s.setVisibility(8);
                viewGroupC.setVisibility(8);
            }
        }
        boolean z4 = viewGroup.getVisibility() != 8;
        int i7 = (viewGroupC == null || viewGroupC.getVisibility() == 8) ? 0 : 1;
        boolean z5 = viewGroupC3.getVisibility() != 8;
        if (!z5 && (viewFindViewById = viewGroupC2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i7 != 0) {
            NestedScrollView nestedScrollView2 = hVar.f1456p;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = hVar.f1446f != null ? viewGroupC.findViewById(R.id.titleDividerNoCustom) : null;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupC2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = hVar.f1446f;
        if (alertController$RecycleListView instanceof AlertController$RecycleListView) {
            alertController$RecycleListView.getClass();
            if (!z5 || i7 == 0) {
                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i7 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f185a, alertController$RecycleListView.getPaddingRight(), z5 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f186b);
            }
        }
        if (!z4) {
            View view = hVar.f1446f;
            if (view == null) {
                view = hVar.f1456p;
            }
            if (view != null) {
                int i8 = z5 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = k0.w0.f3122a;
                k0.m0.d(view, i7 | i8, 3);
                if (viewFindViewById11 != null) {
                    viewGroupC2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupC2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = hVar.f1446f;
        if (alertController$RecycleListView2 == null || (listAdapter = hVar.f1463w) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i9 = hVar.f1464x;
        if (i9 > -1) {
            alertController$RecycleListView2.setItemChecked(i9, true);
            alertController$RecycleListView2.setSelection(i9);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i4, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1472f.f1456p;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyDown(i4, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i4, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1472f.f1456p;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyUp(i4, keyEvent);
        }
        return true;
    }

    @Override // f.i0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        h hVar = this.f1472f;
        hVar.f1445e = charSequence;
        TextView textView = hVar.f1460t;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
