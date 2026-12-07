package c0;

import android.content.res.ColorStateList;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static int a(Resources resources, int i4, Resources.Theme theme) {
        return resources.getColor(i4, theme);
    }

    public static ColorStateList b(Resources resources, int i4, Resources.Theme theme) {
        return resources.getColorStateList(i4, theme);
    }
}
