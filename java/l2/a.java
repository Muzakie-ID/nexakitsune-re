package l2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import k.i1;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i1 {
    public static int m(Context context, TypedArray typedArray, int... iArr) {
        int dimensionPixelSize = -1;
        for (int i4 = 0; i4 < iArr.length && dimensionPixelSize < 0; i4++) {
            int i5 = iArr[i4];
            TypedValue typedValue = new TypedValue();
            if (typedArray.getValue(i5, typedValue) && typedValue.type == 2) {
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
                int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                typedArrayObtainStyledAttributes.recycle();
                dimensionPixelSize = dimensionPixelSize2;
            } else {
                dimensionPixelSize = typedArray.getDimensionPixelSize(i5, -1);
            }
        }
        return dimensionPixelSize;
    }

    @Override // k.i1, android.widget.TextView
    public final void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        if (e2.a.d0(context, R.attr.textAppearanceLineHeightEnabled, true)) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i4, m1.a.f3523r);
            int iM = m(getContext(), typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (iM >= 0) {
                setLineHeight(iM);
            }
        }
    }
}
