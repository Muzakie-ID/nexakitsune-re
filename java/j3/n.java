package j3;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends m {
    public static String f1(int i4, String str) {
        g2.j.q(str, "<this>");
        if (i4 < 0) {
            throw new IllegalArgumentException(("Requested character count " + i4 + " is less than zero.").toString());
        }
        int length = str.length();
        if (i4 > length) {
            i4 = length;
        }
        String strSubstring = str.substring(0, i4);
        g2.j.p(strSubstring, "substring(...)");
        return strSubstring;
    }
}
