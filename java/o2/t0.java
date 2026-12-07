package o2;

import android.R;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.ImageView;
import android.widget.Toast;
import com.nexa_kitsune.CurveView;
import com.nexa_kitsune.EditorEfekPopup;
import com.nexa_kitsune.MiniTimelineView;
import com.nexa_kitsune.SettingPresetDialog;
import java.io.File;
import org.json.JSONObject;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends d3.h implements c3.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditorEfekPopup f3864e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t0(EditorEfekPopup editorEfekPopup, int i4) {
        super(1);
        this.f3863d = i4;
        this.f3864e = editorEfekPopup;
    }

    @Override // c3.l
    public final Object c(Object obj) {
        s2.g gVar = s2.g.f4412a;
        int i4 = this.f3863d;
        EditorEfekPopup editorEfekPopup = this.f3864e;
        switch (i4) {
            case 0:
                String str = (String) obj;
                g2.j.q(str, "kurvaString");
                if (editorEfekPopup.f1130u0 && str.length() > 0) {
                    e2 e2Var = editorEfekPopup.E0;
                    if (e2Var == null) {
                        g2.j.K0("adapterParam");
                        throw null;
                    }
                    f2 f2VarF = e2Var.f();
                    if (f2VarF != null) {
                        editorEfekPopup.nativeUpdateKeyframeCurve(f2VarF.f3706a, editorEfekPopup.f1125p0, str);
                    }
                }
                return gVar;
            case 1:
                long jLongValue = ((Number) obj).longValue();
                editorEfekPopup.f1125p0 = jLongValue;
                editorEfekPopup.V(jLongValue);
                if (editorEfekPopup.f1130u0 && editorEfekPopup.f1128s0.length() > 0) {
                    String strNativeGetCurrentCurve = editorEfekPopup.nativeGetCurrentCurve(editorEfekPopup.f1128s0, jLongValue);
                    CurveView curveView = editorEfekPopup.J0;
                    if (curveView == null) {
                        g2.j.K0("curveViewCustom");
                        throw null;
                    }
                    curveView.setBezierFromString(strNativeGetCurrentCurve);
                }
                return gVar;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                editorEfekPopup.f1127r0 = zBooleanValue;
                if (zBooleanValue) {
                    ImageView imageView = editorEfekPopup.f1134y0;
                    if (imageView == null) {
                        g2.j.K0("btnKeyframe");
                        throw null;
                    }
                    imageView.setImageResource(R.drawable.ic_delete);
                } else {
                    ImageView imageView2 = editorEfekPopup.f1134y0;
                    if (imageView2 == null) {
                        g2.j.K0("btnKeyframe");
                        throw null;
                    }
                    imageView2.setImageResource(R.drawable.ic_input_add);
                }
                return gVar;
            case 3:
                d((s0) obj);
                return gVar;
            case 4:
                d((s0) obj);
                return gVar;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                d((s0) obj);
                return gVar;
            default:
                f2 f2Var = (f2) obj;
                g2.j.q(f2Var, "param");
                editorEfekPopup.f1128s0 = f2Var.f3706a;
                editorEfekPopup.X();
                MiniTimelineView miniTimelineView = editorEfekPopup.D0;
                if (miniTimelineView == null) {
                    g2.j.K0("miniTimelineView");
                    throw null;
                }
                miniTimelineView.invalidate();
                if (editorEfekPopup.f1130u0) {
                    String strNativeGetCurrentCurve2 = editorEfekPopup.nativeGetCurrentCurve(editorEfekPopup.f1128s0, editorEfekPopup.f1125p0);
                    CurveView curveView2 = editorEfekPopup.J0;
                    if (curveView2 == null) {
                        g2.j.K0("curveViewCustom");
                        throw null;
                    }
                    curveView2.setBezierFromString(strNativeGetCurrentCurve2);
                }
                return gVar;
        }
    }

    public final void d(final s0 s0Var) {
        int i4 = this.f3863d;
        final EditorEfekPopup editorEfekPopup = this.f3864e;
        switch (i4) {
            case 3:
                g2.j.q(s0Var, "itemPreset");
                String str = s0Var.f3852c;
                int i5 = EditorEfekPopup.P0;
                editorEfekPopup.Y(str, s0Var.f3851b);
                break;
            case 4:
                g2.j.q(s0Var, "itemPreset");
                int i6 = EditorEfekPopup.P0;
                editorEfekPopup.getClass();
                new AlertDialog.Builder(editorEfekPopup.F()).setTitle("Hapus Preset").setMessage("Yakin hapus preset '" + s0Var.f3851b + "'?").setPositiveButton("Hapus", new DialogInterface.OnClickListener() { // from class: o2.l0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i7) {
                        int i8 = EditorEfekPopup.P0;
                        s0 s0Var2 = s0Var;
                        g2.j.q(s0Var2, "$item");
                        EditorEfekPopup editorEfekPopup2 = editorEfekPopup;
                        g2.j.q(editorEfekPopup2, "this$0");
                        if (new File(s0Var2.f3850a).delete()) {
                            Toast.makeText(editorEfekPopup2.i(), "Preset dihapus", 0).show();
                            editorEfekPopup2.W();
                        }
                    }
                }).setNegativeButton("Batal", (DialogInterface.OnClickListener) null).show();
                break;
            default:
                g2.j.q(s0Var, "itemPreset");
                int i7 = EditorEfekPopup.P0;
                editorEfekPopup.getClass();
                try {
                    if (g2.j.d(new JSONObject(s0Var.f3852c).optString("mode", ""), "durasi")) {
                        Toast.makeText(editorEfekPopup.i(), "Preset statis, tidak bisa di-setting.", 0).show();
                    } else {
                        SettingPresetDialog settingPresetDialog = new SettingPresetDialog();
                        settingPresetDialog.f1180j0 = s0Var;
                        settingPresetDialog.f1181k0 = new p2.k(editorEfekPopup, s0Var, 2);
                        z0.j0 j0VarG = editorEfekPopup.g();
                        settingPresetDialog.f5164g0 = false;
                        settingPresetDialog.f5165h0 = true;
                        j0VarG.getClass();
                        z0.a aVar = new z0.a(j0VarG);
                        aVar.e(0, settingPresetDialog, "SettingPresetDialog", 1);
                        aVar.d(false);
                    }
                } catch (Exception unused) {
                    Toast.makeText(editorEfekPopup.i(), "File Preset Error", 0).show();
                    return;
                }
                break;
        }
    }
}
