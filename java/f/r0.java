package f;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.view.ContentInfo;
import android.view.GestureDetector;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButtonToggleGroup;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k.g1;
import k.o2;
import k.v3;
import k0.f2;
import k0.h2;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public class r0 implements o2, j.b0, j.m, g1, k0.t, k0.g, k0.k, l0.d0, d1.d, r1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1508b;

    public /* synthetic */ r0(int i4, Object obj) {
        this.f1507a = i4;
        this.f1508b = obj;
    }

    public static Object u(Object[] objArr, int i4, g2.e eVar) {
        int i5;
        boolean z3;
        int i6 = (i4 & 1) == 0 ? 400 : 700;
        boolean z4 = (i4 & 2) != 0;
        Object obj = null;
        int i7 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int i8 = eVar.f2016a;
            switch (i8) {
                case 0:
                    i5 = ((h0.i) obj2).f2162c;
                    break;
                default:
                    i5 = ((c0.h) obj2).f721b;
                    break;
            }
            int iAbs = Math.abs(i5 - i6) * 2;
            switch (i8) {
                case 0:
                    z3 = ((h0.i) obj2).f2163d;
                    break;
                default:
                    z3 = ((c0.h) obj2).f722c;
                    break;
            }
            int i9 = iAbs + (z3 == z4 ? 0 : 1);
            if (obj == null || i7 > i9) {
                obj = obj2;
                i7 = i9;
            }
        }
        return obj;
    }

    @Override // j.b0
    public final void a(j.o oVar, boolean z3) {
        if (oVar instanceof j.i0) {
            oVar.k().c(false);
        }
        j.b0 b0Var = ((k.m) this.f1508b).f2788e;
        if (b0Var != null) {
            b0Var.a(oVar, z3);
        }
    }

    @Override // k0.g
    public final ClipData b() {
        return ((ContentInfo) this.f1508b).getClip();
    }

    @Override // l0.d0
    public final boolean c(View view) {
        switch (this.f1507a) {
            case 17:
                ((DrawerLayout) this.f1508b).getClass();
                if (!DrawerLayout.l(view) || ((DrawerLayout) this.f1508b).g(view) == 2) {
                    return false;
                }
                ((DrawerLayout) this.f1508b).b(view);
                return true;
            default:
                if (!((SwipeDismissBehavior) this.f1508b).w(view)) {
                    return false;
                }
                WeakHashMap weakHashMap = k0.w0.f3122a;
                boolean z3 = k0.g0.d(view) == 1;
                int i4 = ((SwipeDismissBehavior) this.f1508b).f772d;
                view.offsetLeftAndRight((!(i4 == 0 && z3) && (i4 != 1 || z3)) ? view.getWidth() : -view.getWidth());
                view.setAlpha(0.0f);
                ((SwipeDismissBehavior) this.f1508b).getClass();
                return true;
        }
    }

    @Override // k.o2
    public final void d(j.o oVar, MenuItem menuItem) {
        ((j.i) this.f1508b).f2393g.removeCallbacksAndMessages(oVar);
    }

    @Override // k.g1
    public void e(int i4) {
    }

    @Override // j.b0
    public final boolean f(j.o oVar) {
        Object obj = this.f1508b;
        if (oVar == ((k.m) obj).f2786c) {
            return false;
        }
        ((j.i0) oVar).A.getClass();
        ((k.m) obj).getClass();
        j.b0 b0Var = ((k.m) this.f1508b).f2788e;
        if (b0Var != null) {
            return b0Var.f(oVar);
        }
        return false;
    }

    @Override // j.m
    public final void g(j.o oVar) {
        j.m mVar = ((ActionMenuView) this.f1508b).f278v;
        if (mVar != null) {
            mVar.g(oVar);
        }
    }

    @Override // j.m
    public final boolean h(j.o oVar, MenuItem menuItem) {
        k.p pVar = ((ActionMenuView) this.f1508b).A;
        if (pVar == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((v3) pVar).f2951a.G.f1371c).iterator();
        if (!it.hasNext()) {
            return false;
        }
        androidx.lifecycle.x.q(it.next());
        throw null;
    }

    @Override // k0.g
    public final int i() {
        return ((ContentInfo) this.f1508b).getFlags();
    }

    @Override // d1.d
    public final void j() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // k.o2
    public final void k(j.o oVar, j.q qVar) {
        ((j.i) this.f1508b).f2393g.removeCallbacksAndMessages(null);
        int size = ((j.i) this.f1508b).f2395i.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (oVar == ((j.h) ((j.i) this.f1508b).f2395i.get(i4)).f2366b) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 == -1) {
            return;
        }
        int i5 = i4 + 1;
        ((j.i) this.f1508b).f2393g.postAtTime(new j.g(this, i5 < ((j.i) this.f1508b).f2395i.size() ? (j.h) ((j.i) this.f1508b).f2395i.get(i5) : null, qVar, oVar, 0), oVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // k0.g
    public final ContentInfo l() {
        return (ContentInfo) this.f1508b;
    }

    @Override // k0.t
    public final h2 m(View view, h2 h2Var) {
        switch (this.f1507a) {
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f1508b;
                if (!j0.b.a(coordinatorLayout.f396n, h2Var)) {
                    coordinatorLayout.f396n = h2Var;
                    boolean z3 = h2Var.d() > 0;
                    coordinatorLayout.f397o = z3;
                    coordinatorLayout.setWillNotDraw(!z3 && coordinatorLayout.getBackground() == null);
                    f2 f2Var = h2Var.f3068a;
                    if (!f2Var.m()) {
                        int childCount = coordinatorLayout.getChildCount();
                        for (int i4 = 0; i4 < childCount; i4++) {
                            View childAt = coordinatorLayout.getChildAt(i4);
                            WeakHashMap weakHashMap = k0.w0.f3122a;
                            if (!k0.f0.b(childAt) || ((y.e) childAt.getLayoutParams()).f5001a == null || !f2Var.m()) {
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                }
                break;
            default:
                q1.h hVar = (q1.h) this.f1508b;
                q1.g gVar = hVar.f4248m;
                if (gVar != null) {
                    hVar.f4241f.W.remove(gVar);
                }
                q1.h hVar2 = (q1.h) this.f1508b;
                hVar2.f4248m = new q1.g(hVar2.f4244i, h2Var);
                q1.h hVar3 = (q1.h) this.f1508b;
                hVar3.f4248m.e(hVar3.getWindow());
                q1.h hVar4 = (q1.h) this.f1508b;
                BottomSheetBehavior bottomSheetBehavior = hVar4.f4241f;
                q1.g gVar2 = hVar4.f4248m;
                ArrayList arrayList = bottomSheetBehavior.W;
                if (!arrayList.contains(gVar2)) {
                    arrayList.add(gVar2);
                }
                break;
        }
        return h2Var;
    }

    @Override // d1.d
    public final void n(int i4, Object obj) {
        String str;
        switch (i4) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i4 == 6 || i4 == 7 || i4 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f1508b).setResultCode(i4);
    }

    @Override // k.g1
    public void o(int i4) {
    }

    @Override // k0.g
    public final int p() {
        return ((ContentInfo) this.f1508b).getSource();
    }

    public Typeface q(Context context, c0.g gVar, Resources resources, int i4) {
        long jLongValue;
        c0.h hVar = (c0.h) u(gVar.f719a, i4, new g2.e(1));
        if (hVar == null) {
            return null;
        }
        int i5 = hVar.f725f;
        String str = hVar.f720a;
        Typeface typefaceT = d0.g.f1220a.t(context, resources, i5, str, i4);
        if (typefaceT != null) {
            d0.g.f1221b.b(d0.g.b(resources, i5, str, 0, i4), typefaceT);
        }
        if (typefaceT == null) {
            jLongValue = 0;
        } else {
            try {
                Field declaredField = Typeface.class.getDeclaredField("native_instance");
                declaredField.setAccessible(true);
                jLongValue = ((Number) declaredField.get(typefaceT)).longValue();
            } catch (IllegalAccessException e4) {
                Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e4);
                jLongValue = 0;
            } catch (NoSuchFieldException e5) {
                Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e5);
                jLongValue = 0;
            }
        }
        if (jLongValue != 0) {
            ((ConcurrentHashMap) this.f1508b).put(Long.valueOf(jLongValue), gVar);
        }
        return typefaceT;
    }

    public Typeface r(Context context, h0.i[] iVarArr, int i4) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (iVarArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(v(i4, iVarArr).f2160a);
            try {
                Typeface typefaceS = s(context, inputStreamOpenInputStream);
                d3.g.f(inputStreamOpenInputStream);
                return typefaceS;
            } catch (IOException unused) {
                d3.g.f(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                d3.g.f(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Typeface s(Context context, InputStream inputStream) {
        File fileP = d3.g.p(context);
        if (fileP == null) {
            return null;
        }
        try {
            if (d3.g.h(inputStream, fileP)) {
                return Typeface.createFromFile(fileP.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileP.delete();
        }
    }

    public Typeface t(Context context, Resources resources, int i4, String str, int i5) {
        File fileP = d3.g.p(context);
        if (fileP == null) {
            return null;
        }
        try {
            if (d3.g.g(fileP, resources, i4)) {
                return Typeface.createFromFile(fileP.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileP.delete();
        }
    }

    public final String toString() {
        switch (this.f1507a) {
            case 11:
                return "ContentInfoCompat{" + ((ContentInfo) this.f1508b) + "}";
            default:
                return super.toString();
        }
    }

    public h0.i v(int i4, h0.i[] iVarArr) {
        return (h0.i) u(iVarArr, i4, new g2.e(0));
    }

    public final boolean w(MotionEvent motionEvent) {
        switch (this.f1507a) {
            case 12:
                return ((GestureDetector) this.f1508b).onTouchEvent(motionEvent);
            default:
                return ((r0) ((k0.k) this.f1508b)).w(motionEvent);
        }
    }

    public final long x() {
        return ((long) ((ByteBuffer) this.f1508b).getInt()) & 4294967295L;
    }

    public final void y(int i4) {
        Object obj = this.f1508b;
        ((ByteBuffer) obj).position(((ByteBuffer) obj).position() + i4);
    }

    public r0(g2.j jVar) {
        this.f1507a = 8;
        this.f1508b = jVar;
    }

    public r0() {
        this.f1507a = 9;
        this.f1508b = new ConcurrentHashMap();
    }

    public r0(View view, int i4) {
        this.f1507a = i4;
        if (i4 == 25) {
            this.f1508b = view.getOverlay();
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                k0.z zVar = new k0.z(view);
                zVar.f3136d = view;
                this.f1508b = zVar;
                return;
            }
            this.f1508b = new k0.x(view);
        }
    }

    public r0(WindowInsetsController windowInsetsController) {
        this.f1507a = 14;
        k0.z zVar = new k0.z(null);
        zVar.f3137e = windowInsetsController;
        this.f1508b = zVar;
    }

    public r0(TextView textView) {
        this.f1507a = 21;
        if (textView != null) {
            this.f1508b = new x0.i(textView);
            return;
        }
        throw new NullPointerException("textView cannot be null");
    }

    public r0(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f1507a = 16;
        if (Build.VERSION.SDK_INT >= 25) {
            this.f1508b = new n0.g(uri, clipDescription, uri2);
        } else {
            this.f1508b = new c(uri, clipDescription, uri2);
        }
    }

    public r0(ByteBuffer byteBuffer) {
        this.f1507a = 20;
        this.f1508b = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }

    public r0(ContentInfo contentInfo) {
        this.f1507a = 11;
        contentInfo.getClass();
        this.f1508b = d2.e.g(contentInfo);
    }

    public r0(Context context, f1.w wVar, int i4) {
        this.f1507a = i4;
        if (i4 != 13) {
            this.f1508b = new GestureDetector(context, wVar, null);
        } else {
            this.f1508b = new r0(context, wVar, 12);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r0(Context context, f1.w wVar) {
        this(context, wVar, 13);
        this.f1507a = 13;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(MaterialButtonToggleGroup materialButtonToggleGroup) {
        this(28, materialButtonToggleGroup);
        this.f1507a = 28;
    }
}
