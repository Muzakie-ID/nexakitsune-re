package w;

import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t.a f4776j;

    @Override // w.c
    public final void g(AttributeSet attributeSet) {
        t.a aVar = new t.a();
        aVar.f4413s0 = 0;
        aVar.f4414t0 = true;
        aVar.f4415u0 = 0;
        aVar.f4416v0 = false;
        this.f4776j = aVar;
        this.f4787d = aVar;
        i();
    }

    public boolean getAllowsGoneWidget() {
        return this.f4776j.f4414t0;
    }

    public int getMargin() {
        return this.f4776j.f4415u0;
    }

    public int getType() {
        return this.f4774h;
    }

    @Override // w.c
    public final void h(t.d dVar, boolean z3) {
        int i4 = this.f4774h;
        this.f4775i = i4;
        if (z3) {
            if (i4 == 5) {
                this.f4775i = 1;
            } else if (i4 == 6) {
                this.f4775i = 0;
            }
        } else if (i4 == 5) {
            this.f4775i = 0;
        } else if (i4 == 6) {
            this.f4775i = 1;
        }
        if (dVar instanceof t.a) {
            ((t.a) dVar).f4413s0 = this.f4775i;
        }
    }

    public void setAllowsGoneWidget(boolean z3) {
        this.f4776j.f4414t0 = z3;
    }

    public void setDpMargin(int i4) {
        this.f4776j.f4415u0 = (int) ((i4 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i4) {
        this.f4776j.f4415u0 = i4;
    }

    public void setType(int i4) {
        this.f4774h = i4;
    }
}
