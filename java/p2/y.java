package p2;

import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.TextView;
import android.widget.Toast;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class y extends d3.h implements c3.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f4153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f4154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f4155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f4156h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AmProjectActivity amProjectActivity, u uVar, SharedPreferences sharedPreferences, TextView textView, TextView textView2) {
        super(1);
        this.f4152d = amProjectActivity;
        this.f4153e = uVar;
        this.f4154f = sharedPreferences;
        this.f4155g = textView;
        this.f4156h = textView2;
    }

    @Override // c3.l
    public final Object c(Object obj) throws JSONException {
        Long lC0;
        Integer numB0;
        Integer numB1;
        Uri uri = (Uri) obj;
        g2.j.q(uri, "uri");
        int i4 = AmProjectActivity.f1201c0;
        AmProjectActivity amProjectActivity = this.f4152d;
        boolean zR = amProjectActivity.r(uri);
        String strQ = amProjectActivity.q(zR, uri);
        if (strQ == null) {
            amProjectActivity.N(amProjectActivity.C(), "ERR_1003", "Failed to resolve media path");
            Toast.makeText(amProjectActivity, "Error 1003: Media path invalid", 0).show();
        } else {
            List listT0 = j3.m.T0(strQ, new String[]{"|"});
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isVideo", zR);
            jSONObject.put("path", listT0.get(0));
            String str = (String) t2.j.z0(listT0, 1);
            jSONObject.put("w", (str == null || (numB1 = j3.k.B0(str)) == null) ? 0 : numB1.intValue());
            String str2 = (String) t2.j.z0(listT0, 2);
            jSONObject.put("h", (str2 == null || (numB0 = j3.k.B0(str2)) == null) ? 0 : numB0.intValue());
            String str3 = (String) t2.j.z0(listT0, 3);
            jSONObject.put("durUs", (str3 == null || (lC0 = j3.k.C0(str3)) == null) ? 0L : lC0.longValue());
            SharedPreferences sharedPreferences = this.f4154f;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            u uVar = this.f4153e;
            editorEdit.putString(uVar.f4139a, jSONObject.toString()).apply();
            amProjectActivity.N(amProjectActivity.E(), "CFG_OK", uVar.f4140b + ": " + j3.m.Y0((String) listT0.get(0)));
            AmProjectActivity.t(sharedPreferences, uVar, amProjectActivity, this.f4155g, this.f4156h);
        }
        return s2.g.f4412a;
    }
}
