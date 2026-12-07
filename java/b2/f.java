package b2;

import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f646c;

    public f(BottomSheetBehavior bottomSheetBehavior, FrameLayout frameLayout) {
        int i4 = Build.VERSION.SDK_INT;
        this.f644a = i4 >= 34 ? new e() : i4 >= 33 ? new c() : null;
        this.f645b = bottomSheetBehavior;
        this.f646c = frameLayout;
    }
}
