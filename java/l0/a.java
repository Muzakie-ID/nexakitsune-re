package l0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f3451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3452c;

    public a(int i4, q qVar, int i5) {
        this.f3450a = i4;
        this.f3451b = qVar;
        this.f3452c = i5;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f3450a);
        this.f3451b.f3470a.performAction(this.f3452c, bundle);
    }
}
