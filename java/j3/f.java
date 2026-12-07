package j3;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d3.h implements c3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f2606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CharSequence f2607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2608f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, CharSequence charSequence, int i4) {
        super(0);
        this.f2606d = hVar;
        this.f2607e = charSequence;
        this.f2608f = i4;
    }

    @Override // c3.a
    public final Object a() {
        h hVar = this.f2606d;
        hVar.getClass();
        CharSequence charSequence = this.f2607e;
        g2.j.q(charSequence, "input");
        Matcher matcher = hVar.f2610c.matcher(charSequence);
        g2.j.p(matcher, "matcher(...)");
        return g2.j.c(matcher, this.f2608f, charSequence);
    }
}
