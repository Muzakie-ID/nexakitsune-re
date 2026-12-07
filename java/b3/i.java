package b3;

import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i implements i3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f672c;

    public i(File file) {
        j jVar = j.f673c;
        this.f670a = file;
        this.f671b = jVar;
        this.f672c = Integer.MAX_VALUE;
    }

    @Override // i3.d
    public final Iterator iterator() {
        return new g(this);
    }
}
