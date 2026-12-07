package j3;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends j {
    public static Float A0(String str) {
        try {
            h hVar = i.f2611a;
            hVar.getClass();
            if (hVar.f2610c.matcher(str).matches()) {
                return Float.valueOf(Float.parseFloat(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Integer B0(String str) {
        byte b4;
        boolean z3;
        int i4;
        e2.a.j();
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i5 = 0;
        char cCharAt = str.charAt(0);
        int i6 = 1;
        if (cCharAt < '0') {
            b4 = -1;
        } else {
            b4 = cCharAt == '0' ? (byte) 0 : (byte) 1;
        }
        int i7 = -2147483647;
        if (b4 >= 0) {
            z3 = false;
            i6 = 0;
        } else {
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i7 = Integer.MIN_VALUE;
                z3 = true;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z3 = false;
            }
        }
        int i8 = -59652323;
        while (i6 < length) {
            int iDigit = Character.digit((int) str.charAt(i6), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i5 < i8 && (i8 != -59652323 || i5 < (i8 = i7 / 10))) || (i4 = i5 * 10) < i7 + iDigit) {
                return null;
            }
            i5 = i4 - iDigit;
            i6++;
        }
        return z3 ? Integer.valueOf(i5) : Integer.valueOf(-i5);
    }

    public static Long C0(String str) {
        byte b4;
        e2.a.j();
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char cCharAt = str.charAt(0);
        boolean z3 = true;
        if (cCharAt < '0') {
            b4 = -1;
        } else {
            b4 = cCharAt == '0' ? (byte) 0 : (byte) 1;
        }
        long j4 = -9223372036854775807L;
        if (b4 >= 0) {
            z3 = false;
        } else {
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                j4 = Long.MIN_VALUE;
                i4 = 1;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z3 = false;
                i4 = 1;
            }
        }
        long j5 = -256204778801521550L;
        long j6 = 0;
        long j7 = -256204778801521550L;
        while (i4 < length) {
            int iDigit = Character.digit((int) str.charAt(i4), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j6 < j7) {
                if (j7 != j5) {
                    return null;
                }
                j7 = j4 / ((long) 10);
                if (j6 < j7) {
                    return null;
                }
            }
            long j8 = j6 * ((long) 10);
            long j9 = iDigit;
            if (j8 < j4 + j9) {
                return null;
            }
            j6 = j8 - j9;
            i4++;
            j5 = -256204778801521550L;
        }
        return z3 ? Long.valueOf(j6) : Long.valueOf(-j6);
    }

    public static Double z0(String str) {
        g2.j.q(str, "<this>");
        try {
            h hVar = i.f2611a;
            hVar.getClass();
            if (hVar.f2610c.matcher(str).matches()) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
