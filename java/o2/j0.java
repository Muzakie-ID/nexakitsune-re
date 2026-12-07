package o2;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.nexa_kitsune.DaftarProyekActivity;
import com.nexa_kitsune.MediaHelper;
import java.util.ArrayList;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends ArrayAdapter {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3738c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3739a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f3740b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(DaftarProyekActivity daftarProyekActivity, ArrayList arrayList) {
        super(daftarProyekActivity, R.layout.item_draft, R.id.txtNamaDraft, arrayList);
        this.f3740b = daftarProyekActivity;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        int i5 = this.f3739a;
        int i6 = 0;
        Context context = this.f3740b;
        switch (i5) {
            case 0:
                g2.j.q(viewGroup, "parent");
                View view2 = super.getView(i4, view, viewGroup);
                g2.j.p(view2, "getView(...)");
                TextView textView = (TextView) view2.findViewById(R.id.btnMenuTigaTitik);
                DaftarProyekActivity daftarProyekActivity = (DaftarProyekActivity) context;
                String str = (String) daftarProyekActivity.f1115x.get(i4);
                MediaHelper mediaHelper = MediaHelper.f1140a;
                MediaHelper.a(str);
                textView.setOnClickListener(new i0(daftarProyekActivity, i4, str, i6));
                return view2;
            default:
                g2.j.q(viewGroup, "parent");
                if (view == null) {
                    view = LayoutInflater.from(context).inflate(R.layout.item_media, viewGroup, false);
                }
                g2.j.n(view);
                ImageView imageView = (ImageView) view.findViewById(R.id.imgPreviewMedia);
                TextView textView2 = (TextView) view.findViewById(R.id.btnGantiMedia);
                String str2 = (String) MediaHelper.f1145f.get(i4);
                imageView.setImageBitmap(null);
                imageView.setBackgroundColor(Color.parseColor("#1E1E1E"));
                e2.a.H(k3.f0.f3378c, k3.v.f3438b, new g1(str2, context, imageView, null), 2);
                textView2.setOnClickListener(new a(context, str2));
                return view;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Context context, ArrayList arrayList) {
        super(context, R.layout.item_media, R.id.btnGantiMedia, arrayList);
        this.f3740b = context;
    }
}
