package com.nexa_kitsune;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.n0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.n;
import com.nexa_kitsune.AboutActivity;
import com.nexa_kitsune.HomeActivity;
import com.nexa_kitsune.SettingsActivity;
import d3.g;
import f.m;
import f.r;
import f.r0;
import f1.u;
import f1.v;
import f1.w;
import f1.y;
import g2.j;
import java.util.ArrayList;
import java.util.List;
import o2.a;
import o2.a1;
import o2.c1;
import o2.q2;
import o2.w0;
import o2.x0;
import o2.y0;
import r.f;
import s2.d;
import t2.l;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.R;
import z0.d0;

/* JADX INFO: loaded from: classes.dex */
public final class HomeActivity extends m {
    public static final /* synthetic */ int A = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1136w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public c1 f1137x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d f1138y = j.d0(new n0(this, 1));

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f1139z;

    static {
        System.loadLibrary("myapplication");
    }

    private final native boolean bayarParkirDuaRibu();

    /* JADX INFO: Access modifiers changed from: private */
    public final native String cariAlamatTukangBakso(String str);

    @Override // z0.v, a.o, a0.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        if (!bayarParkirDuaRibu()) {
            finishAffinity();
            return;
        }
        final int i4 = 1;
        if (!MyApp.f1173a) {
            try {
                BlackBoxCore.get().doCreate();
                MyApp.f1173a = true;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        final int i5 = 0;
        int i6 = getSharedPreferences("settings", 0).getInt("theme", 0);
        int i7 = 2;
        if (i6 == 0) {
            r.m(-1);
        } else if (i6 == 1) {
            r.m(1);
        } else if (i6 == 2) {
            r.m(2);
        }
        super.onCreate(bundle);
        g.u(getWindow(), false);
        setContentView(R.layout.activity_home);
        ArrayList arrayList = new ArrayList();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 33) {
            if (checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
            }
            if (checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
            if (checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                arrayList.add("android.permission.READ_MEDIA_AUDIO");
            }
        } else {
            if (checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
            if (checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
        }
        if (!arrayList.isEmpty()) {
            requestPermissions((String[]) arrayList.toArray(new String[0]), 100);
        }
        if (i8 >= 30 && !Environment.isExternalStorageManager()) {
            try {
                try {
                    Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                    intent.setData(Uri.parse("package:" + getPackageName()));
                    startActivity(intent);
                    Toast.makeText(this, "Izinkan akses file untuk lingkungan box", 1).show();
                } catch (Exception unused) {
                    startActivity(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
                }
            } catch (Exception unused2) {
            }
        }
        DrawerLayout drawerLayout = (DrawerLayout) findViewById(R.id.drawerLayout);
        ImageButton imageButton = (ImageButton) findViewById(R.id.btnEdit);
        findViewById(R.id.btnMenu).setOnClickListener(new n(7, drawerLayout));
        findViewById(R.id.menuSettings).setOnClickListener(new View.OnClickListener(this) { // from class: o2.v0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HomeActivity f3886b;

            {
                this.f3886b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = i5;
                HomeActivity homeActivity = this.f3886b;
                switch (i9) {
                    case 0:
                        int i10 = HomeActivity.A;
                        g2.j.q(homeActivity, "this$0");
                        homeActivity.startActivity(new Intent(homeActivity, (Class<?>) SettingsActivity.class));
                        break;
                    default:
                        int i11 = HomeActivity.A;
                        g2.j.q(homeActivity, "this$0");
                        homeActivity.startActivity(new Intent(homeActivity, (Class<?>) AboutActivity.class));
                        break;
                }
            }
        });
        findViewById(R.id.menuAbout).setOnClickListener(new View.OnClickListener(this) { // from class: o2.v0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HomeActivity f3886b;

            {
                this.f3886b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = i4;
                HomeActivity homeActivity = this.f3886b;
                switch (i9) {
                    case 0:
                        int i10 = HomeActivity.A;
                        g2.j.q(homeActivity, "this$0");
                        homeActivity.startActivity(new Intent(homeActivity, (Class<?>) SettingsActivity.class));
                        break;
                    default:
                        int i11 = HomeActivity.A;
                        g2.j.q(homeActivity, "this$0");
                        homeActivity.startActivity(new Intent(homeActivity, (Class<?>) AboutActivity.class));
                        break;
                }
            }
        });
        imageButton.setOnClickListener(new a(this, i4, imageButton));
        x0 x0Var = x0.f3900g;
        View viewFindViewById = findViewById(R.id.mainContent);
        j.p(viewFindViewById, "findViewById(...)");
        x0Var.c(viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.rightMenu);
        j.p(viewFindViewById2, "findViewById(...)");
        x0Var.c(viewFindViewById2);
        this.f1137x = new c1(new ArrayList(), new w0(i5, this), x0.f3898e);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerTools);
        recyclerView.setLayoutManager(new GridLayoutManager());
        c1 c1Var = this.f1137x;
        if (c1Var == null) {
            j.K0("homeAdapter");
            throw null;
        }
        recyclerView.setAdapter(c1Var);
        y yVar = new y(new y0(this));
        RecyclerView recyclerView2 = yVar.f1901r;
        if (recyclerView2 != recyclerView) {
            u uVar = yVar.A;
            if (recyclerView2 != null) {
                recyclerView2.c0(yVar);
                RecyclerView recyclerView3 = yVar.f1901r;
                recyclerView3.f598q.remove(uVar);
                if (recyclerView3.f600r == uVar) {
                    recyclerView3.f600r = null;
                }
                ArrayList arrayList2 = yVar.f1901r.C;
                if (arrayList2 != null) {
                    arrayList2.remove(yVar);
                }
                ArrayList arrayList3 = yVar.f1899p;
                for (int size = arrayList3.size() - 1; size >= 0; size--) {
                    v vVar = (v) arrayList3.get(0);
                    vVar.f1856g.cancel();
                    yVar.f1896m.a(yVar.f1901r, vVar.f1854e);
                }
                arrayList3.clear();
                yVar.f1906w = null;
                yVar.f1907x = -1;
                VelocityTracker velocityTracker = yVar.f1903t;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    yVar.f1903t = null;
                }
                w wVar = yVar.f1909z;
                if (wVar != null) {
                    wVar.f1870a = false;
                    yVar.f1909z = null;
                }
                if (yVar.f1908y != null) {
                    yVar.f1908y = null;
                }
            }
            yVar.f1901r = recyclerView;
            Resources resources = recyclerView.getResources();
            yVar.f1889f = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
            yVar.f1890g = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
            yVar.f1900q = ViewConfiguration.get(yVar.f1901r.getContext()).getScaledTouchSlop();
            yVar.f1901r.i(yVar);
            yVar.f1901r.f598q.add(uVar);
            RecyclerView recyclerView4 = yVar.f1901r;
            if (recyclerView4.C == null) {
                recyclerView4.C = new ArrayList();
            }
            recyclerView4.C.add(yVar);
            yVar.f1909z = new w(yVar);
            yVar.f1908y = new r0(yVar.f1901r.getContext(), yVar.f1909z);
        }
        int i9 = 3;
        ArrayList arrayListQ = e2.a.Q(new q2("NexSync", "REUP", R.drawable.am_cc, null, null, 56), new q2("Style", "A", R.drawable.import_style, null, null, 56), new q2("TimeLine", "C", R.drawable.ic_folder, null, null, 56), new q2("Xml", "D", R.drawable.ic_xml_import, null, null, 56), new q2("Box", "Virtual", R.drawable.ic_virtual, null, null, 56));
        String string = ((SharedPreferences) this.f1138y.a()).getString("TOOLS_ORDER", "");
        List listB0 = t2.j.B0(arrayListQ, new f(i9, string != null ? j3.m.T0(string, new String[]{","}) : l.f4569c));
        c1 c1Var2 = this.f1137x;
        if (c1Var2 == null) {
            j.K0("homeAdapter");
            throw null;
        }
        List list = c1Var2.f3664d;
        list.clear();
        list.addAll(listB0);
        c1Var2.c();
        k().a(this, new d0(this, i7));
    }

    @Override // z0.v, android.app.Activity
    public final void onResume() {
        super.onResume();
        e2.a.H(j.P(this), k3.v.f3438b, new a1(this, null), 2);
    }
}
