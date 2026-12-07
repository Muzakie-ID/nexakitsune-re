package r;

import androidx.lifecycle.x;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f4274d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f4271a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4272b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4273c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4275e = false;

    public c(i.h hVar) {
        this.f4274d = new a(this, hVar);
    }

    public final void a(d dVar, int i4) {
        this.f4274d.d(dVar.j(i4), 1.0f);
        this.f4274d.d(dVar.j(i4), -1.0f);
    }

    public final void b(i iVar, i iVar2, i iVar3, int i4) {
        boolean z3;
        if (i4 != 0) {
            if (i4 < 0) {
                i4 *= -1;
                z3 = true;
            } else {
                z3 = false;
            }
            this.f4272b = i4;
            if (z3) {
                this.f4274d.d(iVar, 1.0f);
                this.f4274d.d(iVar2, -1.0f);
                this.f4274d.d(iVar3, -1.0f);
                return;
            }
        }
        this.f4274d.d(iVar, -1.0f);
        this.f4274d.d(iVar2, 1.0f);
        this.f4274d.d(iVar3, 1.0f);
    }

    public final void c(i iVar, i iVar2, i iVar3, int i4) {
        boolean z3;
        if (i4 != 0) {
            if (i4 < 0) {
                i4 *= -1;
                z3 = true;
            } else {
                z3 = false;
            }
            this.f4272b = i4;
            if (z3) {
                this.f4274d.d(iVar, 1.0f);
                this.f4274d.d(iVar2, -1.0f);
                this.f4274d.d(iVar3, 1.0f);
                return;
            }
        }
        this.f4274d.d(iVar, -1.0f);
        this.f4274d.d(iVar2, 1.0f);
        this.f4274d.d(iVar3, -1.0f);
    }

    public i d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.f4271a == null && this.f4272b == 0.0f && this.f4274d.f() == 0;
    }

    public final i f(boolean[] zArr, i iVar) {
        int i4;
        int iF = this.f4274d.f();
        i iVar2 = null;
        float f4 = 0.0f;
        for (int i5 = 0; i5 < iF; i5++) {
            float fA = this.f4274d.a(i5);
            if (fA < 0.0f) {
                i iVarH = this.f4274d.h(i5);
                if ((zArr == null || !zArr[iVarH.f4303d]) && iVarH != iVar && (((i4 = iVarH.f4313n) == 3 || i4 == 4) && fA < f4)) {
                    f4 = fA;
                    iVar2 = iVarH;
                }
            }
        }
        return iVar2;
    }

    public final void g(i iVar) {
        i iVar2 = this.f4271a;
        if (iVar2 != null) {
            this.f4274d.d(iVar2, -1.0f);
            this.f4271a.f4304e = -1;
            this.f4271a = null;
        }
        float fG = this.f4274d.g(iVar, true) * (-1.0f);
        this.f4271a = iVar;
        if (fG == 1.0f) {
            return;
        }
        this.f4272b /= fG;
        this.f4274d.j(fG);
    }

    public final void h(d dVar, i iVar, boolean z3) {
        if (iVar == null || !iVar.f4307h) {
            return;
        }
        float fC = this.f4274d.c(iVar);
        this.f4272b = (iVar.f4306g * fC) + this.f4272b;
        this.f4274d.g(iVar, z3);
        if (z3) {
            iVar.b(this);
        }
        if (this.f4274d.f() == 0) {
            this.f4275e = true;
            dVar.f4278a = true;
        }
    }

    public void i(d dVar, c cVar, boolean z3) {
        float fE = this.f4274d.e(cVar, z3);
        this.f4272b = (cVar.f4272b * fE) + this.f4272b;
        if (z3) {
            cVar.f4271a.b(this);
        }
        if (this.f4271a == null || this.f4274d.f() != 0) {
            return;
        }
        this.f4275e = true;
        dVar.f4278a = true;
    }

    public String toString() {
        boolean z3;
        String strG = x.g(this.f4271a == null ? "0" : "" + this.f4271a, " = ");
        if (this.f4272b != 0.0f) {
            strG = strG + this.f4272b;
            z3 = true;
        } else {
            z3 = false;
        }
        int iF = this.f4274d.f();
        for (int i4 = 0; i4 < iF; i4++) {
            i iVarH = this.f4274d.h(i4);
            if (iVarH != null) {
                float fA = this.f4274d.a(i4);
                if (fA != 0.0f) {
                    String string = iVarH.toString();
                    if (z3) {
                        if (fA > 0.0f) {
                            strG = x.g(strG, " + ");
                        } else {
                            strG = x.g(strG, " - ");
                            fA *= -1.0f;
                        }
                    } else if (fA < 0.0f) {
                        strG = x.g(strG, "- ");
                        fA *= -1.0f;
                    }
                    strG = fA == 1.0f ? x.g(strG, string) : strG + fA + " " + string;
                    z3 = true;
                }
            }
        }
        return !z3 ? x.g(strG, "0.0") : strG;
    }
}
