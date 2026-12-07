package k2;

import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public final class e extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3247e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(n nVar, int i4) {
        super(nVar);
        this.f3247e = i4;
    }

    @Override // k2.o
    public final void r() {
        switch (this.f3247e) {
            case 0:
                n nVar = this.f3294b;
                nVar.f3285o = null;
                CheckableImageButton checkableImageButton = nVar.f3277g;
                checkableImageButton.setOnLongClickListener(null);
                e2.a.f0(checkableImageButton, null);
                break;
        }
    }
}
