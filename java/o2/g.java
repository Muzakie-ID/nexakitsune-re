package o2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.nexa_kitsune.AutoJJActivity;
import com.nexa_kitsune.MediaHelper;
import java.util.ArrayList;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ArrayAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoJJActivity f3710b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AutoJJActivity autoJJActivity, ArrayList arrayList, int i4) {
        super(autoJJActivity, R.layout.item_draft, R.id.txtNamaDraft, arrayList);
        this.f3709a = i4;
        if (i4 != 1) {
            this.f3710b = autoJJActivity;
        } else {
            this.f3710b = autoJJActivity;
            super(autoJJActivity, R.layout.item_draft, R.id.txtNamaDraft, arrayList);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(final int i4, View view, ViewGroup viewGroup) {
        int i5 = this.f3709a;
        final AutoJJActivity autoJJActivity = this.f3710b;
        switch (i5) {
            case 0:
                g2.j.q(viewGroup, "parent");
                View view2 = super.getView(i4, view, viewGroup);
                g2.j.p(view2, "getView(...)");
                TextView textView = (TextView) view2.findViewById(R.id.btnMenuTigaTitik);
                if (g2.j.d(autoJJActivity.f1093z.get(i4), autoJJActivity.B)) {
                    view2.setBackgroundResource(R.drawable.bg_draft_selected);
                } else {
                    view2.setBackgroundResource(R.drawable.bg_draft_normal);
                }
                final int i6 = 0;
                textView.setOnClickListener(new View.OnClickListener() { // from class: o2.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        int i7 = i6;
                        int i8 = i4;
                        AutoJJActivity autoJJActivity2 = autoJJActivity;
                        switch (i7) {
                            case 0:
                                g2.j.q(autoJJActivity2, "this$0");
                                MediaHelper mediaHelper = MediaHelper.f1140a;
                                MediaHelper.c(autoJJActivity2, (String) autoJJActivity2.f1093z.get(i8));
                                break;
                            default:
                                g2.j.q(autoJJActivity2, "this$0");
                                MediaHelper mediaHelper2 = MediaHelper.f1140a;
                                MediaHelper.c(autoJJActivity2, (String) autoJJActivity2.f1093z.get(i8));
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
                if (g2.j.d(autoJJActivity.f1093z.get(i4), autoJJActivity.C)) {
                    view3.setBackgroundResource(R.drawable.bg_draft_selected);
                } else {
                    view3.setBackgroundResource(R.drawable.bg_draft_normal);
                }
                final int i7 = 1;
                textView2.setOnClickListener(new View.OnClickListener() { // from class: o2.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i8 = i7;
                        int i9 = i4;
                        AutoJJActivity autoJJActivity2 = autoJJActivity;
                        switch (i8) {
                            case 0:
                                g2.j.q(autoJJActivity2, "this$0");
                                MediaHelper mediaHelper = MediaHelper.f1140a;
                                MediaHelper.c(autoJJActivity2, (String) autoJJActivity2.f1093z.get(i9));
                                break;
                            default:
                                g2.j.q(autoJJActivity2, "this$0");
                                MediaHelper mediaHelper2 = MediaHelper.f1140a;
                                MediaHelper.c(autoJJActivity2, (String) autoJJActivity2.f1093z.get(i9));
                                break;
                        }
                    }
                });
                return view3;
        }
    }
}
