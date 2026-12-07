package o2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.nexa_kitsune.MediaHelper;
import com.nexa_kitsune.NexSyncActivity;
import java.util.ArrayList;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class u1 extends ArrayAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NexSyncActivity f3877b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(NexSyncActivity nexSyncActivity, ArrayList arrayList, int i4) {
        super(nexSyncActivity, R.layout.item_draft, R.id.txtNamaDraft, arrayList);
        this.f3876a = i4;
        if (i4 != 1) {
            this.f3877b = nexSyncActivity;
        } else {
            this.f3877b = nexSyncActivity;
            super(nexSyncActivity, R.layout.item_draft, R.id.txtNamaDraft, arrayList);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(final int i4, View view, ViewGroup viewGroup) {
        int i5 = this.f3876a;
        final NexSyncActivity nexSyncActivity = this.f3877b;
        switch (i5) {
            case 0:
                g2.j.q(viewGroup, "parent");
                View view2 = super.getView(i4, view, viewGroup);
                g2.j.p(view2, "getView(...)");
                TextView textView = (TextView) view2.findViewById(R.id.btnMenuTigaTitik);
                if (g2.j.d(nexSyncActivity.f1177z.get(i4), nexSyncActivity.D)) {
                    view2.setBackgroundResource(R.drawable.bg_draft_selected);
                } else {
                    view2.setBackgroundResource(R.drawable.bg_draft_normal);
                }
                final int i6 = 0;
                textView.setOnClickListener(new View.OnClickListener() { // from class: o2.t1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        int i7 = i6;
                        int i8 = i4;
                        NexSyncActivity nexSyncActivity2 = nexSyncActivity;
                        switch (i7) {
                            case 0:
                                g2.j.q(nexSyncActivity2, "this$0");
                                MediaHelper mediaHelper = MediaHelper.f1140a;
                                MediaHelper.c(nexSyncActivity2, (String) nexSyncActivity2.f1177z.get(i8));
                                break;
                            default:
                                g2.j.q(nexSyncActivity2, "this$0");
                                MediaHelper mediaHelper2 = MediaHelper.f1140a;
                                MediaHelper.c(nexSyncActivity2, (String) nexSyncActivity2.A.get(i8));
                                break;
                        }
                    }
                });
                return view2;
            default:
                g2.j.q(viewGroup, "parent");
                View view3 = super.getView(i4, view, viewGroup);
                g2.j.p(view3, "getView(...)");
                TextView textView2 = (TextView) view3.findViewById(R.id.btnMenuTigaTitik);
                if (g2.j.d(nexSyncActivity.A.get(i4), nexSyncActivity.E)) {
                    view3.setBackgroundResource(R.drawable.bg_draft_selected);
                } else {
                    view3.setBackgroundResource(R.drawable.bg_draft_normal);
                }
                final int i7 = 1;
                textView2.setOnClickListener(new View.OnClickListener() { // from class: o2.t1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i8 = i7;
                        int i9 = i4;
                        NexSyncActivity nexSyncActivity2 = nexSyncActivity;
                        switch (i8) {
                            case 0:
                                g2.j.q(nexSyncActivity2, "this$0");
                                MediaHelper mediaHelper = MediaHelper.f1140a;
                                MediaHelper.c(nexSyncActivity2, (String) nexSyncActivity2.f1177z.get(i9));
                                break;
                            default:
                                g2.j.q(nexSyncActivity2, "this$0");
                                MediaHelper mediaHelper2 = MediaHelper.f1140a;
                                MediaHelper.c(nexSyncActivity2, (String) nexSyncActivity2.A.get(i9));
                                break;
                        }
                    }
                });
                return view3;
        }
    }
}
