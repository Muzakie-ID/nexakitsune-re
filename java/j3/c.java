package j3;

import c3.p;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f2598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f2601d;

    public c(CharSequence charSequence, int i4, int i5, l lVar) {
        g2.j.q(charSequence, "input");
        this.f2598a = charSequence;
        this.f2599b = i4;
        this.f2600c = i5;
        this.f2601d = lVar;
    }

    @Override // i3.d
    public final Iterator iterator() {
        return new b(this);
    }
}
