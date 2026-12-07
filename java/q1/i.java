package q1;

import android.app.Dialog;
import android.content.Context;
import android.util.TypedValue;
import f.j0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class i extends j0 {
    @Override // f.j0, z0.l
    public final Dialog K() {
        Context contextI = i();
        int i4 = this.Y;
        if (i4 == 0) {
            TypedValue typedValue = new TypedValue();
            i4 = contextI.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog;
        }
        h hVar = new h(contextI, i4);
        hVar.f4245j = true;
        hVar.f4246k = true;
        hVar.f4251p = new f(hVar);
        hVar.f().i(1);
        hVar.f4249n = hVar.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
        return hVar;
    }
}
