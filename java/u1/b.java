package u1;

import a2.i;
import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import g2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4663g;

    public /* synthetic */ b(int i4, Object obj) {
        this.f4662f = i4;
        this.f4663g = obj;
    }

    @Override // g2.j
    public final void k0(int i4) {
        switch (this.f4662f) {
            case 0:
                break;
            default:
                a2.j jVar = (a2.j) this.f4663g;
                jVar.f174d = true;
                i iVar = (i) jVar.f175e.get();
                if (iVar != null) {
                    f fVar = (f) iVar;
                    fVar.v();
                    fVar.invalidateSelf();
                }
                break;
        }
    }

    @Override // g2.j
    public final void m0(Typeface typeface, boolean z3) {
        int i4 = this.f4662f;
        Object obj = this.f4663g;
        switch (i4) {
            case 0:
                Chip chip = (Chip) obj;
                f fVar = chip.f840e;
                chip.setText(fVar.D0 ? fVar.E : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z3) {
                    a2.j jVar = (a2.j) obj;
                    jVar.f174d = true;
                    i iVar = (i) jVar.f175e.get();
                    if (iVar != null) {
                        f fVar2 = (f) iVar;
                        fVar2.v();
                        fVar2.invalidateSelf();
                    }
                    break;
                }
                break;
        }
    }
}
