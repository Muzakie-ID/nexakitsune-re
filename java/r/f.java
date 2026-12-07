package r;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import g2.j;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import o2.q2;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4297b;

    public /* synthetic */ f(int i4, Object obj) {
        this.f4296a = i4;
        this.f4297b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i4 = this.f4296a;
        Object obj3 = this.f4297b;
        switch (i4) {
            case 0:
                return ((i) obj).f4303d - ((i) obj2).f4303d;
            case 1:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj3;
                return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            case 2:
                PackageManager packageManager = (PackageManager) obj3;
                String string = packageManager.getApplicationLabel((ApplicationInfo) obj).toString();
                Locale locale = Locale.ROOT;
                String lowerCase = string.toLowerCase(locale);
                j.p(lowerCase, "toLowerCase(...)");
                String lowerCase2 = packageManager.getApplicationLabel((ApplicationInfo) obj2).toString().toLowerCase(locale);
                j.p(lowerCase2, "toLowerCase(...)");
                return j.t(lowerCase, lowerCase2);
            default:
                List list = (List) obj3;
                Integer numValueOf = Integer.valueOf(list.indexOf(((q2) obj).f3830a));
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
                Integer numValueOf2 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE);
                Integer numValueOf3 = Integer.valueOf(list.indexOf(((q2) obj2).f3830a));
                Integer num = numValueOf3.intValue() >= 0 ? numValueOf3 : null;
                return j.t(numValueOf2, Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE));
        }
    }
}
