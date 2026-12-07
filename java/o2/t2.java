package o2;

import com.nexa_kitsune.WelcomeActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t2 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f3870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3872g;

    public /* synthetic */ t2(WelcomeActivity welcomeActivity, String str, String str2, String str3) {
        this.f3868c = 0;
        this.f3869d = str;
        this.f3872g = welcomeActivity;
        this.f3870e = str2;
        this.f3871f = str3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        if (r2.equals("SEBLAK_PEDAS") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
    
        if (r2.equals("TAMBAH_KERUPUK") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
    
        r0 = com.nexa_kitsune.WelcomeActivity.C;
        ((android.content.SharedPreferences) r5.a()).edit().putString("USER_KEY", r1).apply();
        r0 = r3.f1194x;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a7, code lost:
    
        if (r0 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a9, code lost:
    
        r0.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ac, code lost:
    
        android.widget.Toast.makeText(r3, r4, 0).show();
        r3.startActivity(new android.content.Intent(r3, (java.lang.Class<?>) com.nexa_kitsune.HomeActivity.class));
        r3.finish();
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.t2.run():void");
    }

    public /* synthetic */ t2(Object obj, String str, String str2, Object obj2, int i4) {
        this.f3868c = i4;
        this.f3871f = obj;
        this.f3869d = str;
        this.f3870e = str2;
        this.f3872g = obj2;
    }
}
