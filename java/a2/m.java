package a2;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.Toast;
import com.nexa_kitsune.EditorEfekPopup;
import com.nexa_kitsune.SettingsActivity;
import com.nexa_kitsune.TimeLineActivity;
import java.util.WeakHashMap;
import k0.n2;
import k0.r0;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f182e;

    public /* synthetic */ m(int i4, Object obj, boolean z3) {
        this.f180c = i4;
        this.f181d = z3;
        this.f182e = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n2 n2Var;
        int i4 = this.f180c;
        boolean z3 = this.f181d;
        Object obj = this.f182e;
        switch (i4) {
            case 0:
                View view = (View) obj;
                if (z3) {
                    WeakHashMap weakHashMap = w0.f3122a;
                    if (Build.VERSION.SDK_INT >= 30) {
                        n2Var = r0.c(view);
                    } else {
                        Context context = view.getContext();
                        while (true) {
                            if (context instanceof ContextWrapper) {
                                if (context instanceof Activity) {
                                    Window window = ((Activity) context).getWindow();
                                    if (window != null) {
                                        n2Var = new n2(window, view);
                                    }
                                } else {
                                    context = ((ContextWrapper) context).getBaseContext();
                                }
                            }
                            n2Var = null;
                        }
                    }
                    if (n2Var != null) {
                        n2Var.f3084a.q();
                    }
                }
                Context context2 = view.getContext();
                Object obj2 = b0.e.f632a;
                ((InputMethodManager) b0.d.b(context2, InputMethodManager.class)).showSoftInput(view, 1);
                break;
            case 1:
                EditorEfekPopup.M((EditorEfekPopup) obj, z3);
                break;
            case 2:
                SettingsActivity settingsActivity = (SettingsActivity) obj;
                int i5 = SettingsActivity.B;
                g2.j.q(settingsActivity, "this$0");
                s2.d dVar = settingsActivity.A;
                if (!z3) {
                    ((SharedPreferences) dVar.a()).edit().putBoolean("IS_ROOT_MODE", false).apply();
                    settingsActivity.r();
                    Toast.makeText(settingsActivity, "Gagal! Root tidak terdeteksi / izin ditolak. Kembali ke Non-Root.", 1).show();
                } else {
                    ((SharedPreferences) dVar.a()).edit().putBoolean("IS_ROOT_MODE", true).apply();
                    settingsActivity.r();
                    Toast.makeText(settingsActivity, "Hak akses Root diaktifkan!", 0).show();
                }
                break;
            default:
                TimeLineActivity timeLineActivity = (TimeLineActivity) obj;
                int i6 = TimeLineActivity.L;
                g2.j.q(timeLineActivity, "this$0");
                if (!z3) {
                    Toast.makeText(timeLineActivity, "Gagal membaca JSON dari Native", 1).show();
                } else {
                    timeLineActivity.q();
                }
                break;
        }
    }

    public /* synthetic */ m(EditText editText) {
        this.f180c = 0;
        this.f182e = editText;
        this.f181d = false;
    }
}
