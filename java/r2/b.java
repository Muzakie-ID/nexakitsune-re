package r2;

import a2.f;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import g2.j;
import j3.d;
import j3.e;
import j3.m;
import j3.n;
import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import q2.c;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f4343i = new f();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile b f4344j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f4346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Thread f4348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4351g = "LogWire";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f4352h = new a(this);

    public b(Context context) {
        this.f4345a = context;
        this.f4347c = context.getPackageName();
    }

    public final boolean a(String str) {
        int i4;
        String str2 = this.f4351g;
        if (!this.f4350f) {
            return false;
        }
        try {
            if (m.K0(str)) {
                return false;
            }
            Pattern patternCompile = Pattern.compile("^([VDIWEA])/([^(]+)\\(\\s*\\d+\\)\\s*:\\s+(.+)$");
            j.p(patternCompile, "compile(...)");
            String string = m.c1(str).toString();
            j.q(string, "input");
            Matcher matcher = patternCompile.matcher(string);
            j.p(matcher, "matcher(...)");
            e eVarC = j.c(matcher, 0, string);
            if (eVarC == null) {
                return false;
            }
            Collection collectionA = eVarC.a();
            int i5 = 4;
            if (((t2.a) collectionA).a() < 4) {
                return false;
            }
            d dVar = (d) collectionA;
            String str3 = (String) dVar.get(1);
            String string2 = m.c1((String) dVar.get(2)).toString();
            String str4 = (String) dVar.get(3);
            if (string2.length() == 0 || str4.length() == 0 || j.d(string2, str2)) {
                return false;
            }
            int iHashCode = str3.hashCode();
            if (iHashCode != 65) {
                if (iHashCode == 73) {
                    str3.equals("I");
                } else if (iHashCode != 68) {
                    if (iHashCode != 69) {
                        if (iHashCode != 86) {
                            if (iHashCode == 87 && str3.equals("W")) {
                                i5 = 5;
                            }
                        } else if (str3.equals("V")) {
                            i4 = 2;
                        }
                    } else if (str3.equals("E")) {
                        i5 = 6;
                    }
                } else if (str3.equals("D")) {
                    i4 = 3;
                }
                i4 = i5;
            } else {
                if (str3.equals("A")) {
                    i5 = 7;
                }
                i4 = i5;
            }
            c cVar = this.f4346b;
            if (cVar != null) {
                ((q2.a) cVar).a(this.f4347c, string2, str4, i4, System.currentTimeMillis());
            }
            if (Math.random() < 0.1d) {
                StringBuilder sb = new StringBuilder("✅ Sent: [");
                sb.append(str3);
                sb.append('/');
                sb.append(string2);
                sb.append("] ");
                sb.append(n.f1(50, str4));
                sb.append(str4.length() > 50 ? "..." : "");
                Log.d(str2, sb.toString());
            }
            return true;
        } catch (Exception e4) {
            Log.e(str2, "❌ Error parsing/sending log: ".concat(str), e4);
            return false;
        }
    }

    public final void b() {
        Context context = this.f4345a;
        String str = "🚀 Starting LogWire for package: " + this.f4347c;
        String str2 = this.f4351g;
        Log.d(str2, str);
        try {
            context.getPackageManager().getPackageInfo("com.tom.rv2ide", 0);
            Log.d(str2, "✅ Logger app is installed");
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.tom.rv2ide", "io.github.mohammedbaqernull.logger.service.LogReceiverService"));
            try {
                boolean zBindService = context.bindService(intent, this.f4352h, 1);
                Log.d(str2, "Bind service result: " + zBindService);
                if (zBindService) {
                    return;
                }
                Log.e(str2, "❌ Failed to bind - service not available");
            } catch (Exception e4) {
                Log.e(str2, "❌ Exception binding service", e4);
                e4.printStackTrace();
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e(str2, "❌ Logger app NOT installed: com.tom.rv2ide");
        }
    }
}
