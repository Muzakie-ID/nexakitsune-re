package a;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.lifecycle.h0;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.nexa_kitsune.EditorEfekPopup;
import com.nexa_kitsune.WelcomeActivity;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.app.LauncherActivity;
import top.niunaijun.blackbox.app.dispatcher.AppServiceDispatcher;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.core.system.JarManager;
import top.niunaijun.blackbox.entity.ServiceRecord;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13d;

    public /* synthetic */ d(int i4, Object obj) {
        this.f12c = i4;
        this.f13d = obj;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0162 A[Catch: Exception -> 0x0180, TryCatch #0 {Exception -> 0x0180, blocks: (B:40:0x0126, B:42:0x0130, B:44:0x0133, B:46:0x0144, B:48:0x0153, B:51:0x0165, B:50:0x0162, B:52:0x0168), top: B:137:0x0126 }] */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i4 = 2;
        int i5 = 0;
        int i6 = 1;
        switch (this.f12c) {
            case 0:
                ((o) this.f13d).invalidateOptionsMenu();
                break;
            case 1:
                n nVar = (n) this.f13d;
                Runnable runnable = nVar.f35d;
                if (runnable != null) {
                    runnable.run();
                    nVar.f35d = null;
                }
                break;
            case 2:
                q.b((q) this.f13d);
                break;
            case 3:
            case 8:
            default:
                ((JarManager) this.f13d).lambda$initializeAsync$0();
                break;
            case 4:
                Activity activity = (Activity) this.f13d;
                int i7 = a0.g.f80b;
                if (!activity.isFinishing()) {
                    int i8 = Build.VERSION.SDK_INT;
                    if (i8 < 28) {
                        Class cls = a0.i.f87a;
                        boolean z3 = i8 == 26 || i8 == 27;
                        Method method = a0.i.f92f;
                        if ((!z3 || method != null) && (a0.i.f91e != null || a0.i.f90d != null)) {
                            try {
                                Object obj2 = a0.i.f89c.get(activity);
                                if (obj2 != null && (obj = a0.i.f88b.get(activity)) != null) {
                                    Application application = activity.getApplication();
                                    a0.h hVar = new a0.h(activity);
                                    application.registerActivityLifecycleCallbacks(hVar);
                                    Handler handler = a0.i.f93g;
                                    handler.post(new k.j(hVar, obj2, i6));
                                    try {
                                        if (i8 == 26 || i8 == 27) {
                                            Boolean bool = Boolean.FALSE;
                                            method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                        } else {
                                            activity.recreate();
                                        }
                                        handler.post(new k.j(application, hVar, i4));
                                    } catch (Throwable th) {
                                        handler.post(new k.j(application, hVar, i4));
                                        throw th;
                                    }
                                    break;
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        activity.recreate();
                    } else {
                        Class cls2 = a0.i.f87a;
                        activity.recreate();
                    }
                }
                break;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                View view = (View) this.f13d;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                h0 h0Var = (h0) this.f13d;
                h0 h0Var2 = h0.f503i;
                g2.j.q(h0Var, "this$0");
                if (h0Var.f505b == 0) {
                    h0Var.f506c = true;
                    h0Var.f509f.e(androidx.lifecycle.l.ON_PAUSE);
                }
                if (h0Var.f504a == 0 && h0Var.f506c) {
                    h0Var.f509f.e(androidx.lifecycle.l.ON_STOP);
                    h0Var.f507d = true;
                    break;
                }
                break;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                ((CarouselLayoutManager) this.f13d).p0();
                break;
            case 9:
                q1.e eVar = (q1.e) this.f13d;
                eVar.f4233c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) eVar.f4235e;
                s0.e eVar2 = sideSheetBehavior.f968i;
                if (eVar2 != null && eVar2.g()) {
                    eVar.a(eVar.f4232b);
                } else if (sideSheetBehavior.f967h == 2) {
                    sideSheetBehavior.x(eVar.f4232b);
                }
                break;
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                ((k2.d) this.f13d).t(true);
                break;
            case 11:
                k2.k kVar = (k2.k) this.f13d;
                boolean zIsPopupShowing = kVar.f3257h.isPopupShowing();
                kVar.t(zIsPopupShowing);
                kVar.f3262m = zIsPopupShowing;
                break;
            case 12:
                ((TextInputLayout) this.f13d).f995d.requestLayout();
                break;
            case 13:
                EditorEfekPopup.O((EditorEfekPopup) this.f13d);
                break;
            case 14:
                WelcomeActivity welcomeActivity = (WelcomeActivity) this.f13d;
                g2.j.q(welcomeActivity, "this$0");
                Toast.makeText(welcomeActivity, "Gagal terhubung ke server. Periksa internet Anda.", 1).show();
                welcomeActivity.finishAffinity();
                break;
            case 15:
                AmProjectActivity amProjectActivity = (AmProjectActivity) this.f13d;
                int i9 = AmProjectActivity.f1201c0;
                g2.j.q(amProjectActivity, "this$0");
                try {
                    File[] fileArrListFiles = amProjectActivity.getCacheDir().listFiles();
                    if (fileArrListFiles != null) {
                        int length = fileArrListFiles.length;
                        while (i5 < length) {
                            File file = fileArrListFiles[i5];
                            String name = file.getName();
                            g2.j.p(name, "getName(...)");
                            if (j3.m.U0(name, "dim_img_")) {
                                file.delete();
                            } else {
                                String name2 = file.getName();
                                g2.j.p(name2, "getName(...)");
                                if (j3.m.U0(name2, "preview_img_")) {
                                    file.delete();
                                } else {
                                    String name3 = file.getName();
                                    g2.j.p(name3, "getName(...)");
                                    if (j3.m.U0(name3, "temp_slot_")) {
                                        file.delete();
                                    }
                                }
                            }
                            i5++;
                        }
                    }
                    g2.j.C(amProjectActivity, g2.j.H(amProjectActivity) + "/nexa_photos");
                } catch (Exception unused2) {
                    return;
                }
                break;
            case 16:
                r2.b bVar = (r2.b) this.f13d;
                try {
                    int iMyPid = Process.myPid();
                    String str = bVar.f4351g;
                    Log.d(str, "Starting logcat for PID: " + iMyPid);
                    Process processExec = Runtime.getRuntime().exec(new String[]{"logcat", "-v", "brief", "--pid=" + iMyPid, "-T", "100"});
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                    Log.d(str, "✅ Logcat reader started, reading logs...");
                    int i10 = 0;
                    while (bVar.f4349e && bVar.f4350f) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            Log.d(str, "❌ Logcat stream ended");
                            bufferedReader.close();
                            processExec.destroy();
                            Log.d(str, "Logcat reader stopped. Total lines: " + i5 + ", Parsed: " + i10);
                            break;
                        } else {
                            i5++;
                            if (bVar.a(line)) {
                                i10++;
                            }
                            if (i5 % 50 == 0) {
                                Log.d(str, "📊 Read: " + i5 + " lines, Sent: " + i10 + " logs");
                            }
                        }
                    }
                    bufferedReader.close();
                    processExec.destroy();
                    Log.d(str, "Logcat reader stopped. Total lines: " + i5 + ", Parsed: " + i10);
                } catch (Exception e4) {
                    Log.e(bVar.f4351g, "❌ Logcat reader error", e4);
                    e4.printStackTrace();
                    return;
                }
                break;
            case 17:
                BlackBoxCore.lambda$sendLogs$2((BlackBoxCore.LogSendListener) this.f13d);
                break;
            case 18:
                ((BlackBoxCore) this.f13d).lambda$startLogcat$0();
                break;
            case 19:
                BActivityThread.lambda$finishActivity$1((IBinder) this.f13d);
                break;
            case 20:
                LauncherActivity.lambda$launchAppAsync$1((Exception) this.f13d);
                break;
            case 21:
                LauncherActivity.lambda$onCreate$0((ImageView) this.f13d);
                break;
            case 22:
                AppServiceDispatcher.lambda$stopService$0((ServiceRecord) this.f13d);
                break;
        }
    }
}
