package j3;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f2591a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        g2.j.p(charsetForName, "forName(...)");
        f2591a = charsetForName;
        g2.j.p(Charset.forName("UTF-16"), "forName(...)");
        g2.j.p(Charset.forName("UTF-16BE"), "forName(...)");
        g2.j.p(Charset.forName("UTF-16LE"), "forName(...)");
        g2.j.p(Charset.forName("US-ASCII"), "forName(...)");
        g2.j.p(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
