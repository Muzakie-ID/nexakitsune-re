package p2;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.nexa_kitsune.EditorEfekPopup;
import com.nexa_kitsune.amTcc.AmActivity;
import java.io.File;
import o2.s0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends d3.h implements c3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f4087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4088f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(View.OnCreateContextMenuListener onCreateContextMenuListener, Object obj, int i4) {
        super(0);
        this.f4086d = i4;
        this.f4087e = onCreateContextMenuListener;
        this.f4088f = obj;
    }

    @Override // c3.a
    public final /* bridge */ /* synthetic */ Object a() throws Exception {
        s2.g gVar = s2.g.f4412a;
        switch (this.f4086d) {
            case 0:
                d();
                break;
            case 1:
                d();
                break;
            default:
                d();
                break;
        }
        return gVar;
    }

    public final void d() throws Exception {
        int i4 = this.f4086d;
        Object obj = this.f4088f;
        View.OnCreateContextMenuListener onCreateContextMenuListener = this.f4087e;
        switch (i4) {
            case 0:
                ((Dialog) onCreateContextMenuListener).dismiss();
                ((AmActivity) obj).G.a("*/*");
                return;
            case 1:
                ((Dialog) onCreateContextMenuListener).dismiss();
                AmActivity amActivity = (AmActivity) obj;
                int i5 = AmActivity.H;
                LinearLayout linearLayoutT = amActivity.t();
                amActivity.A(linearLayoutT, "Import Link AM", "Tempel link proyek Alight Motion");
                EditText editTextS = amActivity.s("https://...", "");
                linearLayoutT.addView(editTextS);
                Dialog dialog = new Dialog(amActivity);
                dialog.requestWindowFeature(1);
                dialog.setContentView(linearLayoutT);
                Window window = dialog.getWindow();
                if (window != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(0);
                    window.setBackgroundDrawable(new InsetDrawable((Drawable) gradientDrawable, (int) (20.0f * amActivity.getResources().getDisplayMetrics().density)));
                    window.setLayout(-1, -2);
                }
                linearLayoutT.addView(amActivity.r(amActivity.C("Batal", amActivity.y(), new i(dialog, 2)), amActivity.C("Import", amActivity.v(), new j(editTextS, amActivity, dialog))));
                Window window2 = dialog.getWindow();
                if (window2 != null) {
                    window2.setSoftInputMode(4);
                }
                dialog.show();
                return;
            default:
                EditorEfekPopup editorEfekPopup = (EditorEfekPopup) onCreateContextMenuListener;
                o2.r0 r0Var = editorEfekPopup.N0;
                if (r0Var == null) {
                    g2.j.K0("adapterPreset");
                    throw null;
                }
                r0Var.c();
                if (editorEfekPopup.nativeApplyPreset(((s0) obj).f3852c, editorEfekPopup.f1120k0)) {
                    String absolutePath = new File(editorEfekPopup.F().getFilesDir(), "cache_draft_aktif.json").getAbsolutePath();
                    g2.j.p(absolutePath, "getAbsolutePath(...)");
                    editorEfekPopup.nativeSaveChanges(absolutePath);
                    new Thread(new a.d(13, editorEfekPopup)).start();
                    return;
                }
                return;
        }
    }
}
