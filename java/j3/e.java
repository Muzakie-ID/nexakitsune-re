package j3;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f2603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f2604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f2605c;

    public e(Matcher matcher, CharSequence charSequence) {
        g2.j.q(charSequence, "input");
        this.f2603a = matcher;
        this.f2604b = charSequence;
    }

    public final List a() {
        if (this.f2605c == null) {
            this.f2605c = new d(this);
        }
        d dVar = this.f2605c;
        g2.j.n(dVar);
        return dVar;
    }

    public final e b() {
        Matcher matcher = this.f2603a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f2604b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        g2.j.p(matcher2, "matcher(...)");
        return g2.j.c(matcher2, iEnd, charSequence);
    }
}
