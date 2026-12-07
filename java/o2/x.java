package o2;

import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import com.nexa_kitsune.BoxActivity;
import com.nexa_kitsune.TimeLineActivity;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f.m f3895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f3897d;

    public /* synthetic */ x(f.m mVar, Object obj, Serializable serializable, int i4) {
        this.f3894a = i4;
        this.f3895b = mVar;
        this.f3896c = obj;
        this.f3897d = serializable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i4) {
        int i5 = this.f3894a;
        Object obj = this.f3897d;
        Object obj2 = this.f3896c;
        f.m mVar = this.f3895b;
        switch (i5) {
            case 0:
                String str = ((ApplicationInfo) ((List) obj2).get(i4)).packageName;
                g2.j.p(str, "packageName");
                String str2 = ((String[]) obj)[i4];
                int i6 = BoxActivity.f1094x;
                ((BoxActivity) mVar).p(str, str2);
                break;
            default:
                TimeLineActivity.p((TimeLineActivity) mVar, (String) obj2, (String) obj, i4);
                break;
        }
    }
}
