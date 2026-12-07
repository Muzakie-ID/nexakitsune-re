package j3;

import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends k {
    public static boolean D0(String str, String str2, boolean z3) {
        g2.j.q(str, "<this>");
        g2.j.q(str2, "other");
        return J0(str, str2, 0, z3, 2) >= 0;
    }

    public static boolean E0(String str, String str2, boolean z3) {
        g2.j.q(str, "<this>");
        return !z3 ? str.endsWith(str2) : O0(str.length() - str2.length(), 0, str2.length(), str, str2, true);
    }

    public static boolean F0(String str, String str2) {
        if (str == null) {
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final int G0(CharSequence charSequence) {
        g2.j.q(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int H0(int i4, CharSequence charSequence, String str, boolean z3) {
        g2.j.q(charSequence, "<this>");
        g2.j.q(str, "string");
        return (z3 || !(charSequence instanceof String)) ? I0(charSequence, str, i4, charSequence.length(), z3, false) : ((String) charSequence).indexOf(str, i4);
    }

    public static final int I0(CharSequence charSequence, CharSequence charSequence2, int i4, int i5, boolean z3, boolean z4) {
        g3.a aVar;
        if (z4) {
            int iG0 = G0(charSequence);
            if (i4 > iG0) {
                i4 = iG0;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            aVar = new g3.a(i4, i5, -1);
        } else {
            if (i4 < 0) {
                i4 = 0;
            }
            int length = charSequence.length();
            if (i5 > length) {
                i5 = length;
            }
            aVar = new g3.c(i4, i5, 1);
        }
        boolean z5 = charSequence instanceof String;
        int i6 = aVar.f2133e;
        int i7 = aVar.f2132d;
        int i8 = aVar.f2131c;
        if (z5 && (charSequence2 instanceof String)) {
            if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
                while (!O0(0, i8, charSequence2.length(), (String) charSequence2, (String) charSequence, z3)) {
                    if (i8 != i7) {
                        i8 += i6;
                    }
                }
                return i8;
            }
        } else if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
            while (!P0(charSequence2, charSequence, i8, charSequence2.length(), z3)) {
                if (i8 != i7) {
                    i8 += i6;
                }
            }
            return i8;
        }
        return -1;
    }

    public static /* synthetic */ int J0(CharSequence charSequence, String str, int i4, boolean z3, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        if ((i5 & 4) != 0) {
            z3 = false;
        }
        return H0(i4, charSequence, str, z3);
    }

    public static boolean K0(CharSequence charSequence) {
        g2.j.q(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable cVar = new g3.c(0, charSequence.length() - 1, 1);
        if ((cVar instanceof Collection) && ((Collection) cVar).isEmpty()) {
            return true;
        }
        Iterator it = cVar.iterator();
        while (((g3.b) it).f2136e) {
            char cCharAt = charSequence.charAt(((g3.b) it).b());
            if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static int L0(CharSequence charSequence, char c4) {
        int iG0 = G0(charSequence);
        g2.j.q(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c4, iG0);
        }
        char[] cArr = {c4};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(b3.k.y0(cArr), iG0);
        }
        int iG1 = G0(charSequence);
        if (iG0 > iG1) {
            iG0 = iG1;
        }
        while (-1 < iG0) {
            if (e2.a.u(cArr[0], charSequence.charAt(iG0), false)) {
                return iG0;
            }
            iG0--;
        }
        return -1;
    }

    public static int M0(CharSequence charSequence, String str, int i4) {
        int iG0 = (i4 & 2) != 0 ? G0(charSequence) : 0;
        g2.j.q(charSequence, "<this>");
        g2.j.q(str, "string");
        return !(charSequence instanceof String) ? I0(charSequence, str, iG0, 0, false, true) : ((String) charSequence).lastIndexOf(str, iG0);
    }

    public static c N0(CharSequence charSequence, String[] strArr, boolean z3, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(x.f("Limit must be non-negative, but was ", i4).toString());
        }
        return new c(charSequence, 0, i4, new l(0, b3.k.s0(strArr), z3));
    }

    public static final boolean O0(int i4, int i5, int i6, String str, String str2, boolean z3) {
        g2.j.q(str, "<this>");
        g2.j.q(str2, "other");
        return !z3 ? str.regionMatches(i4, str2, i5, i6) : str.regionMatches(z3, i4, str2, i5, i6);
    }

    public static final boolean P0(CharSequence charSequence, CharSequence charSequence2, int i4, int i5, boolean z3) {
        g2.j.q(charSequence, "<this>");
        g2.j.q(charSequence2, "other");
        if (i4 < 0 || charSequence.length() - i5 < 0 || i4 > charSequence2.length() - i5) {
            return false;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            if (!e2.a.u(charSequence.charAt(i6), charSequence2.charAt(i4 + i6), z3)) {
                return false;
            }
        }
        return true;
    }

    public static String Q0(String str, String str2) {
        g2.j.q(str2, "<this>");
        if (!U0(str2, str)) {
            return str2;
        }
        String strSubstring = str2.substring(str.length());
        g2.j.p(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String R0(String str) {
        g2.j.q(str, "<this>");
        String strReplace = str.replace('\\', '/');
        g2.j.p(strReplace, "replace(...)");
        return strReplace;
    }

    public static String S0(String str, String str2, String str3) {
        g2.j.q(str, "<this>");
        int iH0 = H0(0, str, str2, false);
        if (iH0 < 0) {
            return str;
        }
        int length = str2.length();
        int i4 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i5 = 0;
        do {
            sb.append((CharSequence) str, i5, iH0);
            sb.append(str3);
            i5 = iH0 + length;
            if (iH0 >= str.length()) {
                break;
            }
            iH0 = H0(iH0 + i4, str, str2, false);
        } while (iH0 > 0);
        sb.append((CharSequence) str, i5, str.length());
        String string = sb.toString();
        g2.j.p(string, "toString(...)");
        return string;
    }

    public static List T0(CharSequence charSequence, String[] strArr) {
        g2.j.q(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                int iH0 = H0(0, charSequence, str, false);
                if (iH0 == -1) {
                    return e2.a.J(charSequence.toString());
                }
                ArrayList arrayList = new ArrayList(10);
                int length = 0;
                do {
                    arrayList.add(charSequence.subSequence(length, iH0).toString());
                    length = str.length() + iH0;
                    iH0 = H0(length, charSequence, str, false);
                } while (iH0 != -1);
                arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
                return arrayList;
            }
        }
        c cVarN0 = N0(charSequence, strArr, false, 0);
        ArrayList arrayList2 = new ArrayList(b3.k.t0(new i3.h(cVarN0), 10));
        Iterator it = cVarN0.iterator();
        while (it.hasNext()) {
            arrayList2.add(V0(charSequence, (g3.c) it.next()));
        }
        return arrayList2;
    }

    public static boolean U0(String str, String str2) {
        g2.j.q(str, "<this>");
        g2.j.q(str2, "prefix");
        return str.startsWith(str2);
    }

    public static final String V0(CharSequence charSequence, g3.c cVar) {
        g2.j.q(charSequence, "<this>");
        g2.j.q(cVar, "range");
        return charSequence.subSequence(Integer.valueOf(cVar.f2131c).intValue(), Integer.valueOf(cVar.f2132d).intValue() + 1).toString();
    }

    public static String W0(String str, String str2) {
        int iJ0 = J0(str, str2, 0, false, 6);
        if (iJ0 == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iJ0, str.length());
        g2.j.p(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String X0(String str, char c4, String str2) {
        g2.j.q(str, "<this>");
        g2.j.q(str2, "missingDelimiterValue");
        int iL0 = L0(str, c4);
        if (iL0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iL0 + 1, str.length());
        g2.j.p(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String Y0(String str) {
        g2.j.q(str, "<this>");
        g2.j.q(str, "missingDelimiterValue");
        int iM0 = M0(str, "/", 6);
        if (iM0 == -1) {
            return str;
        }
        String strSubstring = str.substring(1 + iM0, str.length());
        g2.j.p(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String Z0(String str, String str2) {
        g2.j.q(str, "<this>");
        g2.j.q(str, "missingDelimiterValue");
        int iJ0 = J0(str, str2, 0, false, 6);
        if (iJ0 == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iJ0);
        g2.j.p(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String a1(String str, String str2) {
        int iL0 = L0(str, '.');
        if (iL0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iL0);
        g2.j.p(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String b1(String str, String str2, String str3) {
        g2.j.q(str, "<this>");
        g2.j.q(str3, "missingDelimiterValue");
        int iM0 = M0(str, str2, 6);
        if (iM0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iM0);
        g2.j.p(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence c1(CharSequence charSequence) {
        g2.j.q(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i4 = 0;
        boolean z3 = false;
        while (i4 <= length) {
            char cCharAt = charSequence.charAt(!z3 ? i4 : length);
            boolean z4 = Character.isWhitespace(cCharAt) || Character.isSpaceChar(cCharAt);
            if (z3) {
                if (!z4) {
                    break;
                }
                length--;
            } else if (z4) {
                i4++;
            } else {
                z3 = true;
            }
        }
        return charSequence.subSequence(i4, length + 1);
    }

    public static String d1(String str, char... cArr) {
        int length = str.length() - 1;
        int i4 = 0;
        boolean z3 = false;
        while (i4 <= length) {
            boolean zU0 = b3.k.u0(cArr, str.charAt(!z3 ? i4 : length));
            if (z3) {
                if (!zU0) {
                    break;
                }
                length--;
            } else if (zU0) {
                i4++;
            } else {
                z3 = true;
            }
        }
        return str.subSequence(i4, length + 1).toString();
    }

    public static String e1(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            if (!b3.k.u0(cArr, str.charAt(i4))) {
                charSequenceSubSequence = str.subSequence(i4, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }
}
