package u1;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import l0.i;
import l0.q;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class d extends s0.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Chip f4665q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Chip chip, Chip chip2) {
        super(chip2);
        this.f4665q = chip;
    }

    @Override // s0.b
    public final void l(ArrayList arrayList) {
        boolean z3 = false;
        arrayList.add(0);
        Rect rect = Chip.f837w;
        Chip chip = this.f4665q;
        if (chip.c()) {
            f fVar = chip.f840e;
            if (fVar != null && fVar.K) {
                z3 = true;
            }
            if (!z3 || chip.f843h == null) {
                return;
            }
            arrayList.add(1);
        }
    }

    @Override // s0.b
    public final void o(int i4, q qVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = qVar.f3470a;
        if (i4 != 1) {
            accessibilityNodeInfo.setContentDescription("");
            accessibilityNodeInfo.setBoundsInParent(Chip.f837w);
            return;
        }
        Chip chip = this.f4665q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            Context context = chip.getContext();
            Object[] objArr = new Object[1];
            objArr[0] = TextUtils.isEmpty(text) ? "" : text;
            accessibilityNodeInfo.setContentDescription(context.getString(R.string.mtrl_chip_close_icon_content_description, objArr).trim());
        }
        accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
        qVar.b(i.f3456g);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
    }
}
