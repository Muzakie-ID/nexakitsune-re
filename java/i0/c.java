package i0;

import android.text.SpannableStringBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f2258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f2259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f2260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f2261g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f2264c;

    static {
        l lVar = m.f2275c;
        f2258d = Character.toString((char) 8206);
        f2259e = Character.toString((char) 8207);
        f2260f = new c(false, 2, lVar);
        f2261g = new c(true, 2, lVar);
    }

    public c(boolean z3, int i4, k kVar) {
        this.f2262a = z3;
        this.f2263b = i4;
        this.f2264c = kVar;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        b bVar = new b(charSequence);
        bVar.f2256c = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = bVar.f2256c;
            if (i7 < bVar.f2255b && i4 == 0) {
                CharSequence charSequence2 = bVar.f2254a;
                char cCharAt = charSequence2.charAt(i7);
                bVar.f2257d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, bVar.f2256c);
                    bVar.f2256c = Character.charCount(iCodePointAt) + bVar.f2256c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    bVar.f2256c++;
                    char c4 = bVar.f2257d;
                    directionality = c4 < 1792 ? b.f2253e[c4] : Character.getDirectionality(c4);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i6 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i6++;
                                i5 = -1;
                                continue;
                            case 16:
                            case 17:
                                i6++;
                                i5 = 1;
                                continue;
                            case 18:
                                i6--;
                                i5 = 0;
                                continue;
                        }
                    }
                } else if (i6 == 0) {
                    return -1;
                }
                i4 = i6;
            }
        }
        if (i4 == 0) {
            return 0;
        }
        if (i5 != 0) {
            return i5;
        }
        while (bVar.f2256c > 0) {
            switch (bVar.a()) {
                case 14:
                case 15:
                    if (i4 == i6) {
                        return -1;
                    }
                    i6--;
                    break;
                case 16:
                case 17:
                    if (i4 == i6) {
                        return 1;
                    }
                    i6--;
                    break;
                case 18:
                    i6++;
                    break;
                default:
                    break;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        b bVar = new b(charSequence);
        bVar.f2256c = bVar.f2255b;
        int i4 = 0;
        while (true) {
            int i5 = i4;
            while (bVar.f2256c > 0) {
                byte bA = bVar.a();
                if (bA == 0) {
                    if (i4 == 0) {
                        return -1;
                    }
                    if (i5 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i4 == 0) {
                        return 1;
                    }
                    if (i5 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i5 == i4) {
                                return -1;
                            }
                            i4--;
                            break;
                        case 16:
                        case 17:
                            if (i5 == i4) {
                                return 1;
                            }
                            i4--;
                            break;
                        case 18:
                            i4++;
                            break;
                        default:
                            if (i5 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public final SpannableStringBuilder c(CharSequence charSequence, k kVar) {
        String str;
        if (charSequence == null) {
            return null;
        }
        boolean zB = kVar.b(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i4 = this.f2263b & 2;
        String str2 = "";
        String str3 = f2259e;
        String str4 = f2258d;
        boolean z3 = this.f2262a;
        if (i4 != 0) {
            boolean zB2 = (zB ? m.f2274b : m.f2273a).b(charSequence, charSequence.length());
            if (z3 || !(zB2 || a(charSequence) == 1)) {
                str = (!z3 || (zB2 && a(charSequence) != -1)) ? "" : str3;
            } else {
                str = str4;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        if (zB != z3) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zB3 = (zB ? m.f2274b : m.f2273a).b(charSequence, charSequence.length());
        if (!z3 && (zB3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z3 && (!zB3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
