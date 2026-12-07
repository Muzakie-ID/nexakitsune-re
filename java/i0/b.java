package i0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f2253e = new byte[1792];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f2254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f2257d;

    static {
        for (int i4 = 0; i4 < 1792; i4++) {
            f2253e[i4] = Character.getDirectionality(i4);
        }
    }

    public b(CharSequence charSequence) {
        this.f2254a = charSequence;
        this.f2255b = charSequence.length();
    }

    public final byte a() {
        int i4 = this.f2256c - 1;
        CharSequence charSequence = this.f2254a;
        char cCharAt = charSequence.charAt(i4);
        this.f2257d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(charSequence, this.f2256c);
            this.f2256c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f2256c--;
        char c4 = this.f2257d;
        return c4 < 1792 ? f2253e[c4] : Character.getDirectionality(c4);
    }
}
