package k;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import top.niunaijun.blackbox.R;
import top.niunaijun.blackbox.utils.StoragePermissionHelper;

/* JADX INFO: loaded from: classes.dex */
public final class f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f2736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WindowManager.LayoutParams f2737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f2738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f2739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f2740g;

    public f4(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f2737d = layoutParams;
        this.f2738e = new Rect();
        this.f2739f = new int[2];
        this.f2740g = new int[2];
        this.f2734a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f2735b = viewInflate;
        this.f2736c = (TextView) viewInflate.findViewById(R.id.message);
        layoutParams.setTitle(f4.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = StoragePermissionHelper.REQUEST_CODE_MANAGE_STORAGE;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }
}
