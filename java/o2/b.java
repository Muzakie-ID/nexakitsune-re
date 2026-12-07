package o2;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Toast;
import com.nexa_kitsune.AutoJJActivity;
import com.nexa_kitsune.DaftarProyekActivity;
import com.nexa_kitsune.MediaHelper;
import com.nexa_kitsune.RootEngine;
import com.nexa_kitsune.TimeLineActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f.m f3642b;

    public /* synthetic */ b(f.m mVar, int i4) {
        this.f3641a = i4;
        this.f3642b = mVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i4, long j4) {
        int i5 = this.f3641a;
        f.m mVar = this.f3642b;
        switch (i5) {
            case 0:
                AutoJJActivity autoJJActivity = (AutoJJActivity) mVar;
                int i6 = AutoJJActivity.F;
                g2.j.q(autoJJActivity, "this$0");
                ArrayList arrayList = autoJJActivity.f1093z;
                autoJJActivity.B = (String) arrayList.get(i4);
                ArrayAdapter arrayAdapter = autoJJActivity.D;
                if (arrayAdapter != null) {
                    arrayAdapter.notifyDataSetChanged();
                }
                Button button = autoJJActivity.f1092y;
                if (button == null) {
                    g2.j.K0("btnSuntikBeat");
                    throw null;
                }
                button.setEnabled((autoJJActivity.B == null || autoJJActivity.C == null) ? false : true);
                MediaHelper mediaHelper = MediaHelper.f1140a;
                MediaHelper.a((String) arrayList.get(i4));
                return;
            case 1:
                AutoJJActivity autoJJActivity2 = (AutoJJActivity) mVar;
                int i7 = AutoJJActivity.F;
                g2.j.q(autoJJActivity2, "this$0");
                ArrayList arrayList2 = autoJJActivity2.f1093z;
                autoJJActivity2.C = (String) arrayList2.get(i4);
                ArrayAdapter arrayAdapter2 = autoJJActivity2.E;
                if (arrayAdapter2 != null) {
                    arrayAdapter2.notifyDataSetChanged();
                }
                Button button2 = autoJJActivity2.f1092y;
                if (button2 == null) {
                    g2.j.K0("btnSuntikBeat");
                    throw null;
                }
                button2.setEnabled((autoJJActivity2.B == null || autoJJActivity2.C == null) ? false : true);
                MediaHelper mediaHelper2 = MediaHelper.f1140a;
                MediaHelper.a((String) arrayList2.get(i4));
                return;
            default:
                DaftarProyekActivity daftarProyekActivity = (DaftarProyekActivity) mVar;
                String str = DaftarProyekActivity.A;
                g2.j.q(daftarProyekActivity, "this$0");
                String str2 = (String) daftarProyekActivity.f1115x.get(i4);
                Toast.makeText(daftarProyekActivity, "Membuka Proyek: " + ((String) daftarProyekActivity.f1116y.get(i4)), 0).show();
                String str3 = "/data/data/com.lemon.lvoverseas/files/newdrafts/" + str2 + "/" + str2 + ".json";
                String strG = androidx.lifecycle.x.g(daftarProyekActivity.getFilesDir().getAbsolutePath(), "/cache_draft_aktif.json");
                int i8 = RootEngine.f1178a;
                g2.j.q(str3, "pathAsal");
                g2.j.q(strG, "pathTujuan");
                if (!RootEngine.nativeCopyFileDenganRoot(str3, strG)) {
                    Toast.makeText(daftarProyekActivity, "Gagal membaca data dari CapCut!", 0).show();
                    return;
                } else {
                    DaftarProyekActivity.A = str2;
                    daftarProyekActivity.startActivity(new Intent(daftarProyekActivity, (Class<?>) TimeLineActivity.class));
                    return;
                }
        }
    }
}
