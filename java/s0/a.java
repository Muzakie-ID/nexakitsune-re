package s0;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.WeakHashMap;
import k0.f0;
import k0.w0;
import l0.q;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f4354b;

    public a(b bVar) {
        this.f4354b = bVar;
    }

    @Override // d.a
    public final q a(int i4) {
        return new q(AccessibilityNodeInfo.obtain(this.f4354b.n(i4).f3470a));
    }

    @Override // d.a
    public final q b(int i4) {
        b bVar = this.f4354b;
        int i5 = i4 == 2 ? bVar.f4365k : bVar.f4366l;
        if (i5 == Integer.MIN_VALUE) {
            return null;
        }
        return a(i5);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    @Override // d.a
    public final boolean e(int i4, int i5, Bundle bundle) {
        int i6;
        b bVar = this.f4354b;
        View view = bVar.f4363i;
        if (i4 == -1) {
            WeakHashMap weakHashMap = w0.f3122a;
            return f0.j(view, i5, bundle);
        }
        boolean z3 = true;
        if (i5 == 1) {
            return bVar.p(i4);
        }
        if (i5 == 2) {
            return bVar.j(i4);
        }
        boolean z4 = false;
        if (i5 == 64) {
            AccessibilityManager accessibilityManager = bVar.f4362h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i6 = bVar.f4365k) != i4) {
                if (i6 != Integer.MIN_VALUE) {
                    bVar.f4365k = Integer.MIN_VALUE;
                    bVar.f4363i.invalidate();
                    bVar.q(i6, 65536);
                }
                bVar.f4365k = i4;
                view.invalidate();
                bVar.q(i4, JarConfig.MAX_BUFFER_SIZE);
            } else {
                z3 = false;
            }
        } else {
            if (i5 != 128) {
                u1.d dVar = (u1.d) bVar;
                if (i5 != 16) {
                    return false;
                }
                Chip chip = dVar.f4665q;
                if (i4 == 0) {
                    return chip.performClick();
                }
                if (i4 != 1) {
                    return false;
                }
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.f843h;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z4 = true;
                }
                if (!chip.f854s) {
                    return z4;
                }
                chip.f853r.q(1, 1);
                return z4;
            }
            if (bVar.f4365k == i4) {
                bVar.f4365k = Integer.MIN_VALUE;
                view.invalidate();
                bVar.q(i4, 65536);
            } else {
                z3 = false;
            }
        }
        return z3;
    }
}
