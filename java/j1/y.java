package j1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import top.niunaijun.blackbox.utils.ShellUtils;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2586b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2585a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f2587c = new ArrayList();

    public y(View view) {
        this.f2586b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f2586b == yVar.f2586b && this.f2585a.equals(yVar.f2585a);
    }

    public final int hashCode() {
        return this.f2585a.hashCode() + (this.f2586b.hashCode() * 31);
    }

    public final String toString() {
        String strG = androidx.lifecycle.x.g(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f2586b + ShellUtils.COMMAND_LINE_END, "    values:");
        HashMap map = this.f2585a;
        for (String str : map.keySet()) {
            strG = strG + "    " + str + ": " + map.get(str) + ShellUtils.COMMAND_LINE_END;
        }
        return strG;
    }
}
