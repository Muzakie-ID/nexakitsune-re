package j3;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pattern f2610c;

    public h(String str) {
        Pattern patternCompile = Pattern.compile(str);
        g2.j.p(patternCompile, "compile(...)");
        this.f2610c = patternCompile;
    }

    public static i3.c a(h hVar, CharSequence charSequence) {
        g2.j.q(charSequence, "input");
        if (charSequence.length() >= 0) {
            f fVar = new f(hVar, charSequence, 0);
            g gVar = g.f2609k;
            return new i3.c(fVar);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + charSequence.length());
    }

    public final String toString() {
        String string = this.f2610c.toString();
        g2.j.p(string, "toString(...)");
        return string;
    }
}
