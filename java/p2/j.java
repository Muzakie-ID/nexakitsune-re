package p2;

import android.app.Dialog;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.nexa_kitsune.amTcc.AmActivity;
import o2.u2;

/* JADX INFO: loaded from: classes.dex */
public final class j extends d3.h implements c3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Dialog f4078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AmActivity f4079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4080g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Dialog dialog, AmActivity amActivity, o0 o0Var, int i4) {
        super(0);
        this.f4077d = i4;
        this.f4078e = dialog;
        this.f4079f = amActivity;
        this.f4080g = o0Var;
    }

    @Override // c3.a
    public final /* bridge */ /* synthetic */ Object a() {
        s2.g gVar = s2.g.f4412a;
        switch (this.f4077d) {
            case 0:
                d();
                break;
            case 1:
                d();
                break;
            case 2:
                d();
                break;
            default:
                d();
                break;
        }
        return gVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d() {
        boolean zX0;
        int i4 = this.f4077d;
        Dialog dialog = this.f4078e;
        AmActivity amActivity = this.f4079f;
        Object obj = this.f4080g;
        switch (i4) {
            case 0:
                m mVar = q0.f4124a;
                String str = ((o0) obj).f4111a;
                g2.j.q(amActivity, "ctx");
                g2.j.q(str, "id");
                try {
                    zX0 = b3.k.x0(q0.e(amActivity, str));
                } catch (Exception unused) {
                    zX0 = false;
                }
                dialog.dismiss();
                Toast.makeText(amActivity, zX0 ? "Proyek dihapus" : "Gagal menghapus proyek", 0).show();
                int i5 = AmActivity.H;
                amActivity.B();
                break;
            case 1:
                dialog.dismiss();
                o0 o0Var = (o0) obj;
                int i6 = AmActivity.H;
                LinearLayout linearLayoutT = amActivity.t();
                amActivity.A(linearLayoutT, "Ganti Nama", null);
                EditText editTextS = amActivity.s("Nama proyek", o0Var.f4112b);
                editTextS.setSelection(editTextS.getText().length());
                linearLayoutT.addView(editTextS);
                Dialog dialog2 = new Dialog(amActivity);
                dialog2.requestWindowFeature(1);
                dialog2.setContentView(linearLayoutT);
                Window window = dialog2.getWindow();
                if (window != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(0);
                    window.setBackgroundDrawable(new InsetDrawable((Drawable) gradientDrawable, (int) (20.0f * amActivity.getResources().getDisplayMetrics().density)));
                    window.setLayout(-1, -2);
                }
                linearLayoutT.addView(amActivity.r(amActivity.C("Batal", amActivity.y(), new i(dialog2, 0)), amActivity.C("Simpan", amActivity.v(), new u2(editTextS, amActivity, o0Var, dialog2))));
                Window window2 = dialog2.getWindow();
                if (window2 != null) {
                    window2.setSoftInputMode(4);
                }
                dialog2.show();
                break;
            case 2:
                dialog.dismiss();
                o0 o0Var2 = (o0) obj;
                int i7 = AmActivity.H;
                LinearLayout linearLayoutT2 = amActivity.t();
                amActivity.A(linearLayoutT2, "Hapus Proyek", null);
                TextView textView = new TextView(amActivity);
                textView.setText("Proyek \"" + o0Var2.f4112b + "\" beserta file lokalnya akan dihapus. Tindakan ini tidak dapat dibatalkan.");
                textView.setTextColor(amActivity.y());
                textView.setTextSize(13.0f);
                textView.setLineSpacing((float) amActivity.u(2.0f), 1.0f);
                linearLayoutT2.addView(textView);
                Dialog dialog3 = new Dialog(amActivity);
                dialog3.requestWindowFeature(1);
                dialog3.setContentView(linearLayoutT2);
                Window window3 = dialog3.getWindow();
                if (window3 != null) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(0);
                    window3.setBackgroundDrawable(new InsetDrawable((Drawable) gradientDrawable2, (int) (20.0f * amActivity.getResources().getDisplayMetrics().density)));
                    window3.setLayout(-1, -2);
                }
                linearLayoutT2.addView(amActivity.r(amActivity.C("Batal", amActivity.y(), new i(dialog3, 1)), amActivity.C("Hapus", ((Number) amActivity.D.a()).intValue(), new j(amActivity, o0Var2, dialog3))));
                dialog3.show();
                break;
            default:
                String string = j3.m.c1(((EditText) obj).getText().toString()).toString();
                if (j3.m.U0(string, "http://") || j3.m.U0(string, "https://")) {
                    dialog.dismiss();
                    int i8 = AmActivity.H;
                    LinearLayout linearLayoutT3 = amActivity.t();
                    amActivity.A(linearLayoutT3, "Import Link AM", "Mohon tunggu");
                    TextView textView2 = new TextView(amActivity);
                    textView2.setText("Menghubungi server...");
                    textView2.setTextColor(amActivity.y());
                    textView2.setTextSize(13.0f);
                    textView2.setPadding(amActivity.u(12.0f), 0, 0, 0);
                    LinearLayout linearLayout = new LinearLayout(amActivity);
                    linearLayout.setOrientation(0);
                    linearLayout.setGravity(16);
                    linearLayout.setPadding(0, amActivity.u(4.0f), 0, amActivity.u(12.0f));
                    ProgressBar progressBar = new ProgressBar(amActivity);
                    progressBar.setIndeterminate(true);
                    progressBar.setIndeterminateTintList(ColorStateList.valueOf(amActivity.v()));
                    progressBar.setLayoutParams(new LinearLayout.LayoutParams(amActivity.u(28.0f), amActivity.u(28.0f)));
                    linearLayout.addView(progressBar);
                    linearLayout.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    linearLayoutT3.addView(linearLayout);
                    Dialog dialog4 = new Dialog(amActivity);
                    dialog4.requestWindowFeature(1);
                    dialog4.setContentView(linearLayoutT3);
                    Window window4 = dialog4.getWindow();
                    if (window4 != null) {
                        GradientDrawable gradientDrawable3 = new GradientDrawable();
                        gradientDrawable3.setColor(0);
                        window4.setBackgroundDrawable(new InsetDrawable((Drawable) gradientDrawable3, (int) (20.0f * amActivity.getResources().getDisplayMetrics().density)));
                        window4.setLayout(-1, -2);
                    }
                    dialog4.setCancelable(false);
                    dialog4.setCanceledOnTouchOutside(false);
                    dialog4.show();
                    e2.a.H(g2.j.P(amActivity), null, new h(dialog4, amActivity, string, textView2, null), 3);
                } else {
                    Toast.makeText(amActivity, "Link tidak valid", 0).show();
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(EditText editText, AmActivity amActivity, Dialog dialog) {
        super(0);
        this.f4077d = 3;
        this.f4080g = editText;
        this.f4079f = amActivity;
        this.f4078e = dialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AmActivity amActivity, o0 o0Var, Dialog dialog) {
        super(0);
        this.f4077d = 0;
        this.f4079f = amActivity;
        this.f4080g = o0Var;
        this.f4078e = dialog;
    }
}
