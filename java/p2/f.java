package p2;

import android.widget.TextView;
import com.nexa_kitsune.amTcc.AmActivity;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d3.h implements c3.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AmActivity f4051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f4052e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AmActivity amActivity, TextView textView) {
        super(1);
        this.f4051d = amActivity;
        this.f4052e = textView;
    }

    @Override // c3.l
    public final Object c(Object obj) {
        String str = (String) obj;
        g2.j.q(str, "tahap");
        this.f4051d.runOnUiThread(new f.o0(this.f4052e, 3, str));
        return s2.g.f4412a;
    }
}
