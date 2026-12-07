package g0;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    static {
        int i4 = Build.VERSION.SDK_INT;
        a aVar = a.f1991a;
        if (i4 >= 30) {
            aVar.a(30);
        }
        if (i4 >= 30) {
            aVar.a(31);
        }
        if (i4 >= 30) {
            aVar.a(33);
        }
        if (i4 >= 30) {
            aVar.a(1000000);
        }
    }

    public static final boolean a() {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 33) {
            if (i4 >= 32) {
                String str = Build.VERSION.CODENAME;
                g2.j.p(str, "CODENAME");
                if (!g2.j.d("REL", str)) {
                    Locale locale = Locale.ROOT;
                    String upperCase = str.toUpperCase(locale);
                    g2.j.p(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    String upperCase2 = "Tiramisu".toUpperCase(locale);
                    g2.j.p(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    if (upperCase.compareTo(upperCase2) >= 0) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
