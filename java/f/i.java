package f;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class i implements l0.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1469b;

    public i(Context context) {
        int iJ = j.j(context, 0);
        this.f1469b = new e(new ContextThemeWrapper(context, j.j(context, iJ)));
        this.f1468a = iJ;
    }

    public final j a() {
        e eVar = (e) this.f1469b;
        j jVar = new j(eVar.f1379a, this.f1468a);
        View view = eVar.f1383e;
        h hVar = jVar.f1472f;
        int i4 = 0;
        if (view != null) {
            hVar.f1462v = view;
        } else {
            CharSequence charSequence = eVar.f1382d;
            if (charSequence != null) {
                hVar.f1445e = charSequence;
                TextView textView = hVar.f1460t;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = eVar.f1381c;
            if (drawable != null) {
                hVar.f1458r = drawable;
                hVar.f1457q = 0;
                ImageView imageView = hVar.f1459s;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    hVar.f1459s.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = eVar.f1384f;
        if (charSequence2 != null) {
            DialogInterface.OnClickListener onClickListener = eVar.f1385g;
            Message messageObtainMessage = onClickListener != null ? hVar.D.obtainMessage(-2, onClickListener) : null;
            hVar.f1452l = charSequence2;
            hVar.f1453m = messageObtainMessage;
            hVar.f1454n = null;
        }
        if (eVar.f1388j != null || eVar.f1389k != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) eVar.f1380b.inflate(hVar.f1466z, (ViewGroup) null);
            int i5 = eVar.f1392n ? hVar.A : hVar.B;
            ListAdapter gVar = eVar.f1389k;
            if (gVar == null) {
                gVar = new g(eVar.f1379a, i5, R.id.text1, eVar.f1388j);
            }
            hVar.f1463w = gVar;
            hVar.f1464x = eVar.f1393o;
            if (eVar.f1390l != null) {
                alertController$RecycleListView.setOnItemClickListener(new d(eVar, i4, hVar));
            }
            if (eVar.f1392n) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            hVar.f1446f = alertController$RecycleListView;
        }
        View view2 = eVar.f1391m;
        if (view2 != null) {
            hVar.f1447g = view2;
            hVar.f1448h = 0;
            hVar.f1449i = false;
        }
        jVar.setCancelable(eVar.f1386h);
        if (eVar.f1386h) {
            jVar.setCanceledOnTouchOutside(true);
        }
        eVar.getClass();
        jVar.setOnCancelListener(null);
        eVar.getClass();
        jVar.setOnDismissListener(null);
        DialogInterface.OnKeyListener onKeyListener = eVar.f1387i;
        if (onKeyListener != null) {
            jVar.setOnKeyListener(onKeyListener);
        }
        return jVar;
    }

    public final void b(CharSequence charSequence) {
        ((e) this.f1469b).f1382d = charSequence;
    }

    @Override // l0.d0
    public final boolean c(View view) {
        ((BottomSheetBehavior) this.f1469b).I(this.f1468a);
        return true;
    }

    public i(int i4, h0.i[] iVarArr) {
        this.f1468a = i4;
        this.f1469b = iVarArr;
    }

    public i(BottomSheetBehavior bottomSheetBehavior, int i4) {
        this.f1469b = bottomSheetBehavior;
        this.f1468a = i4;
    }
}
