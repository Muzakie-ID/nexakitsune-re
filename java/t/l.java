package t;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends d {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public ArrayList f4531q0;

    @Override // t.d
    public void D() {
        this.f4531q0.clear();
        super.D();
    }

    @Override // t.d
    public final void G(i.h hVar) {
        super.G(hVar);
        int size = this.f4531q0.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((d) this.f4531q0.get(i4)).G(hVar);
        }
    }

    public abstract void S();
}
