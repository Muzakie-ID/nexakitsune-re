package n0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import com.nexa_kitsune.EditorEfekPopup;
import com.nexa_kitsune.amTcc.AmActivity;
import f.r0;
import g2.j;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import k0.w0;
import org.json.JSONObject;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements l0.d, c.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3539b;

    public /* synthetic */ d(int i4, Object obj) {
        this.f3538a = i4;
        this.f3539b = obj;
    }

    @Override // c.c
    public final void a(Object obj) {
        BufferedReader bufferedReader;
        String strZ0;
        int i4 = this.f3538a;
        Object obj2 = this.f3539b;
        switch (i4) {
            case 2:
                EditorEfekPopup editorEfekPopup = (EditorEfekPopup) obj2;
                Uri uri = (Uri) obj;
                int i5 = EditorEfekPopup.P0;
                j.q(editorEfekPopup, "this$0");
                if (uri != null) {
                    try {
                        InputStream inputStreamOpenInputStream = editorEfekPopup.F().getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream != null) {
                            Reader inputStreamReader = new InputStreamReader(inputStreamOpenInputStream, j3.a.f2591a);
                            bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, JarConfig.DEFAULT_BUFFER_SIZE);
                        } else {
                            bufferedReader = null;
                        }
                        if (bufferedReader != null) {
                            try {
                                strZ0 = j.z0(bufferedReader);
                                break;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    e2.a.k(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        } else {
                            strZ0 = null;
                        }
                        e2.a.k(bufferedReader, null);
                        if (strZ0 == null) {
                            strZ0 = "";
                        }
                        if (strZ0.length() > 0) {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(strZ0).optJSONObject("info");
                            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("nama_preset", "Preset Kustom") : null;
                            if (strOptString == null) {
                                strOptString = "Preset";
                            }
                            File file = new File(editorEfekPopup.F().getFilesDir(), "saved_presets");
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            e2.a.p0(new File(file, "preset_" + System.currentTimeMillis() + ".json"), strZ0);
                            editorEfekPopup.Y(strZ0, strOptString);
                            editorEfekPopup.W();
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                AmActivity amActivity = (AmActivity) obj2;
                Uri uri2 = (Uri) obj;
                int i6 = AmActivity.H;
                j.q(amActivity, "this$0");
                if (uri2 != null) {
                    e2.a.H(j.P(amActivity), null, new p2.e(amActivity, uri2, null), 3);
                    return;
                }
                return;
        }
    }

    public final boolean b(r0 r0Var, int i4, Bundle bundle) {
        View view = (View) this.f3539b;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 25 && (i4 & 1) != 0) {
            try {
                ((h) r0Var.f1508b).d();
                Parcelable parcelable = (Parcelable) ((h) r0Var.f1508b).b();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e4) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e4);
                return false;
            }
        }
        ClipData clipData = new ClipData(((h) r0Var.f1508b).a(), new ClipData.Item(((h) r0Var.f1508b).c()));
        k0.e dVar = i5 >= 31 ? new k0.d(clipData, 2) : new k0.f(clipData, 2);
        dVar.d(((h) r0Var.f1508b).e());
        dVar.c(bundle);
        return w0.h(view, dVar.a()) == null;
    }
}
