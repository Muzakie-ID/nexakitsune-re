package com.nexa_kitsune;

import a2.m;
import android.R;
import android.app.Dialog;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.Toast;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c.f;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.nexa_kitsune.CurveView;
import com.nexa_kitsune.EditorEfekPopup;
import d.b;
import e2.a;
import g2.j;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import n0.d;
import o2.e2;
import o2.f2;
import o2.m0;
import o2.r0;
import o2.s0;
import o2.t0;
import o2.u0;
import org.json.JSONObject;
import q1.h;
import q1.i;
import top.niunaijun.blackbox.entity.location.BCell;
import z0.o;
import z0.p;
import z0.u;
import z0.v;

/* JADX INFO: loaded from: classes.dex */
public final class EditorEfekPopup extends i {
    public static final /* synthetic */ int P0 = 0;
    public ImageView A0;
    public ImageView B0;
    public RecyclerView C0;
    public MiniTimelineView D0;
    public e2 E0;
    public NestedScrollView F0;
    public LinearLayout G0;
    public RecyclerView H0;
    public LinearLayout I0;
    public CurveView J0;
    public ImageView K0;
    public r0 N0;
    public final f O0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f1121l0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f1125p0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f1127r0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f1129t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f1130u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f1131v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f1132w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public EditText f1133x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public ImageView f1134y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public ImageView f1135z0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public String f1119j0 = "Efek";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public String f1120k0 = "";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f1122m0 = 300.0f;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float[] f1123n0 = new float[0];

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float[] f1124o0 = new float[0];

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f1126q0 = 4000.0f;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public String f1128s0 = "";
    public final ArrayList L0 = new ArrayList();
    public final ArrayList M0 = new ArrayList();

    public EditorEfekPopup() {
        b bVar = new b(0);
        d dVar = new d(2, this);
        o oVar = new o(this);
        if (this.f5226a > 1) {
            throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
        }
        AtomicReference atomicReference = new AtomicReference();
        p pVar = new p(this, oVar, atomicReference, bVar, dVar);
        if (this.f5226a >= 0) {
            pVar.a();
        } else {
            this.R.add(pVar);
        }
        this.O0 = new f(this, atomicReference, bVar, 2);
    }

    public static void M(EditorEfekPopup editorEfekPopup, boolean z3) {
        j.q(editorEfekPopup, "this$0");
        if (!z3) {
            Toast.makeText(editorEfekPopup.i(), "Gagal meload Engine Native", 0).show();
            return;
        }
        ArrayList arrayList = editorEfekPopup.L0;
        arrayList.clear();
        String[] strArrNativeGetParameterIds = editorEfekPopup.nativeGetParameterIds();
        String[] strArrNativeGetParameterNames = editorEfekPopup.nativeGetParameterNames();
        float[] fArrNativeGetParameterValues = editorEfekPopup.nativeGetParameterValues();
        int length = strArrNativeGetParameterIds.length;
        for (int i4 = 0; i4 < length; i4++) {
            arrayList.add(new f2(strArrNativeGetParameterIds[i4], strArrNativeGetParameterNames[i4], fArrNativeGetParameterValues[i4]));
        }
        e2 e2Var = editorEfekPopup.E0;
        if (e2Var == null) {
            j.K0("adapterParam");
            throw null;
        }
        e2Var.c();
        editorEfekPopup.V(editorEfekPopup.f1125p0);
        editorEfekPopup.X();
    }

    public static void N(EditorEfekPopup editorEfekPopup) {
        j.q(editorEfekPopup, "this$0");
        e2 e2Var = editorEfekPopup.E0;
        if (e2Var == null) {
            j.K0("adapterParam");
            throw null;
        }
        if (e2Var.f() == null) {
            Toast.makeText(editorEfekPopup.i(), "Pilih parameter di slider dulu!", 0).show();
            return;
        }
        boolean z3 = !editorEfekPopup.f1130u0;
        editorEfekPopup.f1130u0 = z3;
        if (!z3) {
            RecyclerView recyclerView = editorEfekPopup.C0;
            if (recyclerView == null) {
                j.K0("rvParameter");
                throw null;
            }
            recyclerView.setVisibility(0);
            LinearLayout linearLayout = editorEfekPopup.I0;
            if (linearLayout == null) {
                j.K0("layoutHalamanKurva");
                throw null;
            }
            linearLayout.setVisibility(8);
            ImageView imageView = editorEfekPopup.f1135z0;
            if (imageView != null) {
                imageView.setColorFilter(-1);
                return;
            } else {
                j.K0("btnKurva");
                throw null;
            }
        }
        editorEfekPopup.f1129t0 = false;
        RecyclerView recyclerView2 = editorEfekPopup.C0;
        if (recyclerView2 == null) {
            j.K0("rvParameter");
            throw null;
        }
        recyclerView2.setVisibility(8);
        NestedScrollView nestedScrollView = editorEfekPopup.F0;
        if (nestedScrollView == null) {
            j.K0("layoutHalamanPreset");
            throw null;
        }
        nestedScrollView.setVisibility(8);
        LinearLayout linearLayout2 = editorEfekPopup.I0;
        if (linearLayout2 == null) {
            j.K0("layoutHalamanKurva");
            throw null;
        }
        linearLayout2.setVisibility(0);
        ImageView imageView2 = editorEfekPopup.f1135z0;
        if (imageView2 == null) {
            j.K0("btnKurva");
            throw null;
        }
        imageView2.setColorFilter(Color.parseColor("#00E5FF"));
        ImageView imageView3 = editorEfekPopup.B0;
        if (imageView3 == null) {
            j.K0("btnPreset");
            throw null;
        }
        imageView3.setColorFilter(-1);
        String strNativeGetCurrentCurve = editorEfekPopup.nativeGetCurrentCurve(editorEfekPopup.f1128s0, editorEfekPopup.f1125p0);
        CurveView curveView = editorEfekPopup.J0;
        if (curveView != null) {
            curveView.setBezierFromString(strNativeGetCurrentCurve);
        } else {
            j.K0("curveViewCustom");
            throw null;
        }
    }

    public static void O(EditorEfekPopup editorEfekPopup) {
        j.q(editorEfekPopup, "this$0");
        String absolutePath = new File(editorEfekPopup.F().getFilesDir(), "cache_draft_aktif.json").getAbsolutePath();
        j.n(absolutePath);
        boolean zNativeInitEditor = editorEfekPopup.nativeInitEditor(absolutePath, editorEfekPopup.f1120k0);
        u uVar = editorEfekPopup.f5244s;
        v vVar = uVar == null ? null : (v) uVar.f5262f;
        if (vVar != null) {
            vVar.runOnUiThread(new m(1, editorEfekPopup, zNativeInitEditor));
        }
    }

    public static void P(EditorEfekPopup editorEfekPopup) {
        j.q(editorEfekPopup, "this$0");
        e2 e2Var = editorEfekPopup.E0;
        if (e2Var == null) {
            j.K0("adapterParam");
            throw null;
        }
        f2 f2VarF = e2Var.f();
        if (f2VarF == null) {
            return;
        }
        boolean z3 = editorEfekPopup.f1127r0;
        String str = f2VarF.f3706a;
        if (!z3) {
            editorEfekPopup.nativeAddKeyframe(str, editorEfekPopup.f1125p0, f2VarF.f3708c);
            editorEfekPopup.f1127r0 = true;
            ImageView imageView = editorEfekPopup.f1134y0;
            if (imageView == null) {
                j.K0("btnKeyframe");
                throw null;
            }
            imageView.setImageResource(R.drawable.ic_delete);
            editorEfekPopup.X();
            return;
        }
        if (editorEfekPopup.nativeDeleteKeyframe(str, editorEfekPopup.f1125p0)) {
            editorEfekPopup.f1127r0 = false;
            ImageView imageView2 = editorEfekPopup.f1134y0;
            if (imageView2 == null) {
                j.K0("btnKeyframe");
                throw null;
            }
            imageView2.setImageResource(R.drawable.ic_input_add);
            editorEfekPopup.X();
        }
    }

    private final native void nativeAddKeyframe(String str, long j4, float f4);

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean nativeApplyPreset(String str, String str2);

    private final native boolean nativeDeleteKeyframe(String str, long j4);

    /* JADX INFO: Access modifiers changed from: private */
    public final native String nativeGetCurrentCurve(String str, long j4);

    private final native String nativeGetEffectHash();

    private final native float[] nativeGetInterpolatedValues(long j4);

    private final native long[] nativeGetKeyframeOffsets(String str);

    private final native String[] nativeGetParameterIds();

    private final native String[] nativeGetParameterNames();

    private final native float[] nativeGetParameterValues();

    private final native boolean nativeInitEditor(String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean nativeSaveChanges(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean nativeUpdateKeyframeCurve(String str, long j4, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeUpdateParameter(String str, float f4, long j4);

    @Override // z0.r
    public final void A(View view) {
        j.q(view, "view");
        View viewFindViewById = view.findViewById(top.niunaijun.blackbox.R.id.etNamaEfekEditor);
        j.p(viewFindViewById, "findViewById(...)");
        this.f1133x0 = (EditText) viewFindViewById;
        View viewFindViewById2 = view.findViewById(top.niunaijun.blackbox.R.id.btnEditorKeyframe);
        j.p(viewFindViewById2, "findViewById(...)");
        this.f1134y0 = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(top.niunaijun.blackbox.R.id.btnEditorKurva);
        j.p(viewFindViewById3, "findViewById(...)");
        this.f1135z0 = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(top.niunaijun.blackbox.R.id.btnEditorCopy);
        j.p(viewFindViewById4, "findViewById(...)");
        this.A0 = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(top.niunaijun.blackbox.R.id.btnEditorPreset);
        j.p(viewFindViewById5, "findViewById(...)");
        this.B0 = (ImageView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(top.niunaijun.blackbox.R.id.rvDaftarParameter);
        j.p(viewFindViewById6, "findViewById(...)");
        this.C0 = (RecyclerView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(top.niunaijun.blackbox.R.id.miniTimelineView);
        j.p(viewFindViewById7, "findViewById(...)");
        this.D0 = (MiniTimelineView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(top.niunaijun.blackbox.R.id.layoutHalamanPreset);
        j.p(viewFindViewById8, "findViewById(...)");
        this.F0 = (NestedScrollView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(top.niunaijun.blackbox.R.id.btnTambahPreset);
        j.p(viewFindViewById9, "findViewById(...)");
        this.G0 = (LinearLayout) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(top.niunaijun.blackbox.R.id.rvDaftarPreset);
        j.p(viewFindViewById10, "findViewById(...)");
        this.H0 = (RecyclerView) viewFindViewById10;
        View viewFindViewById11 = view.findViewById(top.niunaijun.blackbox.R.id.layoutHalamanKurva);
        j.p(viewFindViewById11, "findViewById(...)");
        this.I0 = (LinearLayout) viewFindViewById11;
        View viewFindViewById12 = view.findViewById(top.niunaijun.blackbox.R.id.curveViewCustom);
        j.p(viewFindViewById12, "findViewById(...)");
        this.J0 = (CurveView) viewFindViewById12;
        View viewFindViewById13 = view.findViewById(top.niunaijun.blackbox.R.id.btnOpsiKurva);
        j.p(viewFindViewById13, "findViewById(...)");
        this.K0 = (ImageView) viewFindViewById13;
        EditText editText = this.f1133x0;
        if (editText == null) {
            j.K0("etNamaEfek");
            throw null;
        }
        editText.setText(this.f1119j0);
        CurveView curveView = this.J0;
        if (curveView == null) {
            j.K0("curveViewCustom");
            throw null;
        }
        final int i4 = 0;
        curveView.setOnCurveChanged(new t0(this, i4));
        MiniTimelineView miniTimelineView = this.D0;
        if (miniTimelineView == null) {
            j.K0("miniTimelineView");
            throw null;
        }
        miniTimelineView.setEffectName(this.f1119j0);
        miniTimelineView.setEffectPosX(this.f1121l0);
        miniTimelineView.setEffectWidth(this.f1122m0);
        miniTimelineView.setKeyframeXList(this.f1123n0);
        miniTimelineView.setListBeats(this.f1124o0);
        miniTimelineView.setSkalaPixel(this.f1126q0);
        miniTimelineView.setCenterWorldManual(miniTimelineView.getEffectPosX() + (this.f1125p0 / miniTimelineView.getSkalaPixel()));
        final int i5 = 1;
        miniTimelineView.setOnScrubTimeOffset(new t0(this, i5));
        final int i6 = 2;
        miniTimelineView.setOnKeyframeCheck(new t0(this, i6));
        final int i7 = 6;
        this.E0 = new e2(this.L0, new t0(this, i7), new u0(this));
        RecyclerView recyclerView = this.C0;
        if (recyclerView == null) {
            j.K0("rvParameter");
            throw null;
        }
        F();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        RecyclerView recyclerView2 = this.C0;
        if (recyclerView2 == null) {
            j.K0("rvParameter");
            throw null;
        }
        e2 e2Var = this.E0;
        if (e2Var == null) {
            j.K0("adapterParam");
            throw null;
        }
        recyclerView2.setAdapter(e2Var);
        final int i8 = 3;
        final int i9 = 4;
        final int i10 = 5;
        this.N0 = new r0(this.M0, new t0(this, i8), new t0(this, i9), new t0(this, i10));
        RecyclerView recyclerView3 = this.H0;
        if (recyclerView3 == null) {
            j.K0("rvDaftarPreset");
            throw null;
        }
        F();
        recyclerView3.setLayoutManager(new LinearLayoutManager(1));
        RecyclerView recyclerView4 = this.H0;
        if (recyclerView4 == null) {
            j.K0("rvDaftarPreset");
            throw null;
        }
        r0 r0Var = this.N0;
        if (r0Var == null) {
            j.K0("adapterPreset");
            throw null;
        }
        recyclerView4.setAdapter(r0Var);
        new Thread(new a.d(13, this)).start();
        LinearLayout linearLayout = this.G0;
        if (linearLayout == null) {
            j.K0("btnTambahPreset");
            throw null;
        }
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: o2.k0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EditorEfekPopup f3753b;

            {
                this.f3753b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Exception {
                int i11 = i4;
                final EditorEfekPopup editorEfekPopup = this.f3753b;
                switch (i11) {
                    case 0:
                        int i12 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("application/json");
                        return;
                    case 1:
                        int i13 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        boolean z3 = !editorEfekPopup.f1129t0;
                        editorEfekPopup.f1129t0 = z3;
                        if (!z3) {
                            RecyclerView recyclerView5 = editorEfekPopup.C0;
                            if (recyclerView5 == null) {
                                g2.j.K0("rvParameter");
                                throw null;
                            }
                            recyclerView5.setVisibility(0);
                            NestedScrollView nestedScrollView = editorEfekPopup.F0;
                            if (nestedScrollView == null) {
                                g2.j.K0("layoutHalamanPreset");
                                throw null;
                            }
                            nestedScrollView.setVisibility(8);
                            ImageView imageView = editorEfekPopup.B0;
                            if (imageView != null) {
                                imageView.setColorFilter(-1);
                                return;
                            } else {
                                g2.j.K0("btnPreset");
                                throw null;
                            }
                        }
                        editorEfekPopup.f1130u0 = false;
                        RecyclerView recyclerView6 = editorEfekPopup.C0;
                        if (recyclerView6 == null) {
                            g2.j.K0("rvParameter");
                            throw null;
                        }
                        recyclerView6.setVisibility(8);
                        LinearLayout linearLayout2 = editorEfekPopup.I0;
                        if (linearLayout2 == null) {
                            g2.j.K0("layoutHalamanKurva");
                            throw null;
                        }
                        linearLayout2.setVisibility(8);
                        NestedScrollView nestedScrollView2 = editorEfekPopup.F0;
                        if (nestedScrollView2 == null) {
                            g2.j.K0("layoutHalamanPreset");
                            throw null;
                        }
                        nestedScrollView2.setVisibility(0);
                        ImageView imageView2 = editorEfekPopup.B0;
                        if (imageView2 == null) {
                            g2.j.K0("btnPreset");
                            throw null;
                        }
                        imageView2.setColorFilter(Color.parseColor("#00E5FF"));
                        ImageView imageView3 = editorEfekPopup.f1135z0;
                        if (imageView3 == null) {
                            g2.j.K0("btnKurva");
                            throw null;
                        }
                        imageView3.setColorFilter(-1);
                        editorEfekPopup.W();
                        return;
                    case 2:
                        EditorEfekPopup.N(editorEfekPopup);
                        return;
                    case 3:
                        int i14 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        PopupMenu popupMenu = new PopupMenu(editorEfekPopup.F(), view2);
                        popupMenu.getMenu().add(0, 1, 0, "Salin Kurva");
                        popupMenu.getMenu().add(0, 2, 1, "Paste Kurva");
                        popupMenu.getMenu().add(0, 3, 2, "Paste ke Semua Trek Utama");
                        popupMenu.getMenu().add(0, 4, 3, editorEfekPopup.f1131v0 ? "Nonaktifkan Overshoot" : "Mode Overshoot");
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: o2.n0
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                int i15 = EditorEfekPopup.P0;
                                EditorEfekPopup editorEfekPopup2 = editorEfekPopup;
                                g2.j.q(editorEfekPopup2, "this$0");
                                int itemId = menuItem.getItemId();
                                if (itemId == 1) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva disalin!", 0).show();
                                } else if (itemId == 2) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva dipaste!", 0).show();
                                } else if (itemId == 3) {
                                    Toast.makeText(editorEfekPopup2.i(), "Diterapkan ke semua trek!", 0).show();
                                } else {
                                    if (itemId != 4) {
                                        return false;
                                    }
                                    boolean z4 = !editorEfekPopup2.f1131v0;
                                    editorEfekPopup2.f1131v0 = z4;
                                    Toast.makeText(editorEfekPopup2.i(), z4 ? "Overshoot AKTIF" : "Overshoot MATI", 0).show();
                                    CurveView curveView2 = editorEfekPopup2.J0;
                                    if (curveView2 == null) {
                                        g2.j.K0("curveViewCustom");
                                        throw null;
                                    }
                                    curveView2.setOvershootEnabled(editorEfekPopup2.f1131v0);
                                }
                                return true;
                            }
                        });
                        popupMenu.show();
                        return;
                    case 4:
                        int i15 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("*/*");
                        return;
                    case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                        EditorEfekPopup.P(editorEfekPopup);
                        return;
                    default:
                        int i16 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        if (editorEfekPopup.f1132w0) {
                            editorEfekPopup.f1132w0 = false;
                            ImageView imageView4 = editorEfekPopup.A0;
                            if (imageView4 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView4.setImageTintList(ColorStateList.valueOf(Color.parseColor("#A0A0A0")));
                            ImageView imageView5 = editorEfekPopup.A0;
                            if (imageView5 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView5.setBackgroundColor(0);
                            Toast.makeText(editorEfekPopup.i(), "Di-paste!", 0).show();
                            return;
                        }
                        e2 e2Var2 = editorEfekPopup.E0;
                        if (e2Var2 == null) {
                            g2.j.K0("adapterParam");
                            throw null;
                        }
                        if (e2Var2.f() != null) {
                            editorEfekPopup.f1132w0 = true;
                            ImageView imageView6 = editorEfekPopup.A0;
                            if (imageView6 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView6.setImageTintList(ColorStateList.valueOf(-1));
                            ImageView imageView7 = editorEfekPopup.A0;
                            if (imageView7 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView7.setBackgroundColor(Color.parseColor("#44FFFFFF"));
                            Toast.makeText(editorEfekPopup.i(), "Tersalin!", 0).show();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView = this.B0;
        if (imageView == null) {
            j.K0("btnPreset");
            throw null;
        }
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: o2.k0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EditorEfekPopup f3753b;

            {
                this.f3753b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Exception {
                int i11 = i5;
                final EditorEfekPopup editorEfekPopup = this.f3753b;
                switch (i11) {
                    case 0:
                        int i12 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("application/json");
                        return;
                    case 1:
                        int i13 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        boolean z3 = !editorEfekPopup.f1129t0;
                        editorEfekPopup.f1129t0 = z3;
                        if (!z3) {
                            RecyclerView recyclerView5 = editorEfekPopup.C0;
                            if (recyclerView5 == null) {
                                g2.j.K0("rvParameter");
                                throw null;
                            }
                            recyclerView5.setVisibility(0);
                            NestedScrollView nestedScrollView = editorEfekPopup.F0;
                            if (nestedScrollView == null) {
                                g2.j.K0("layoutHalamanPreset");
                                throw null;
                            }
                            nestedScrollView.setVisibility(8);
                            ImageView imageView2 = editorEfekPopup.B0;
                            if (imageView2 != null) {
                                imageView2.setColorFilter(-1);
                                return;
                            } else {
                                g2.j.K0("btnPreset");
                                throw null;
                            }
                        }
                        editorEfekPopup.f1130u0 = false;
                        RecyclerView recyclerView6 = editorEfekPopup.C0;
                        if (recyclerView6 == null) {
                            g2.j.K0("rvParameter");
                            throw null;
                        }
                        recyclerView6.setVisibility(8);
                        LinearLayout linearLayout2 = editorEfekPopup.I0;
                        if (linearLayout2 == null) {
                            g2.j.K0("layoutHalamanKurva");
                            throw null;
                        }
                        linearLayout2.setVisibility(8);
                        NestedScrollView nestedScrollView2 = editorEfekPopup.F0;
                        if (nestedScrollView2 == null) {
                            g2.j.K0("layoutHalamanPreset");
                            throw null;
                        }
                        nestedScrollView2.setVisibility(0);
                        ImageView imageView3 = editorEfekPopup.B0;
                        if (imageView3 == null) {
                            g2.j.K0("btnPreset");
                            throw null;
                        }
                        imageView3.setColorFilter(Color.parseColor("#00E5FF"));
                        ImageView imageView4 = editorEfekPopup.f1135z0;
                        if (imageView4 == null) {
                            g2.j.K0("btnKurva");
                            throw null;
                        }
                        imageView4.setColorFilter(-1);
                        editorEfekPopup.W();
                        return;
                    case 2:
                        EditorEfekPopup.N(editorEfekPopup);
                        return;
                    case 3:
                        int i14 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        PopupMenu popupMenu = new PopupMenu(editorEfekPopup.F(), view2);
                        popupMenu.getMenu().add(0, 1, 0, "Salin Kurva");
                        popupMenu.getMenu().add(0, 2, 1, "Paste Kurva");
                        popupMenu.getMenu().add(0, 3, 2, "Paste ke Semua Trek Utama");
                        popupMenu.getMenu().add(0, 4, 3, editorEfekPopup.f1131v0 ? "Nonaktifkan Overshoot" : "Mode Overshoot");
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: o2.n0
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                int i15 = EditorEfekPopup.P0;
                                EditorEfekPopup editorEfekPopup2 = editorEfekPopup;
                                g2.j.q(editorEfekPopup2, "this$0");
                                int itemId = menuItem.getItemId();
                                if (itemId == 1) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva disalin!", 0).show();
                                } else if (itemId == 2) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva dipaste!", 0).show();
                                } else if (itemId == 3) {
                                    Toast.makeText(editorEfekPopup2.i(), "Diterapkan ke semua trek!", 0).show();
                                } else {
                                    if (itemId != 4) {
                                        return false;
                                    }
                                    boolean z4 = !editorEfekPopup2.f1131v0;
                                    editorEfekPopup2.f1131v0 = z4;
                                    Toast.makeText(editorEfekPopup2.i(), z4 ? "Overshoot AKTIF" : "Overshoot MATI", 0).show();
                                    CurveView curveView2 = editorEfekPopup2.J0;
                                    if (curveView2 == null) {
                                        g2.j.K0("curveViewCustom");
                                        throw null;
                                    }
                                    curveView2.setOvershootEnabled(editorEfekPopup2.f1131v0);
                                }
                                return true;
                            }
                        });
                        popupMenu.show();
                        return;
                    case 4:
                        int i15 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("*/*");
                        return;
                    case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                        EditorEfekPopup.P(editorEfekPopup);
                        return;
                    default:
                        int i16 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        if (editorEfekPopup.f1132w0) {
                            editorEfekPopup.f1132w0 = false;
                            ImageView imageView5 = editorEfekPopup.A0;
                            if (imageView5 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView5.setImageTintList(ColorStateList.valueOf(Color.parseColor("#A0A0A0")));
                            ImageView imageView6 = editorEfekPopup.A0;
                            if (imageView6 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView6.setBackgroundColor(0);
                            Toast.makeText(editorEfekPopup.i(), "Di-paste!", 0).show();
                            return;
                        }
                        e2 e2Var2 = editorEfekPopup.E0;
                        if (e2Var2 == null) {
                            g2.j.K0("adapterParam");
                            throw null;
                        }
                        if (e2Var2.f() != null) {
                            editorEfekPopup.f1132w0 = true;
                            ImageView imageView7 = editorEfekPopup.A0;
                            if (imageView7 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView7.setImageTintList(ColorStateList.valueOf(-1));
                            ImageView imageView8 = editorEfekPopup.A0;
                            if (imageView8 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView8.setBackgroundColor(Color.parseColor("#44FFFFFF"));
                            Toast.makeText(editorEfekPopup.i(), "Tersalin!", 0).show();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView2 = this.f1135z0;
        if (imageView2 == null) {
            j.K0("btnKurva");
            throw null;
        }
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: o2.k0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EditorEfekPopup f3753b;

            {
                this.f3753b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Exception {
                int i11 = i6;
                final EditorEfekPopup editorEfekPopup = this.f3753b;
                switch (i11) {
                    case 0:
                        int i12 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("application/json");
                        return;
                    case 1:
                        int i13 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        boolean z3 = !editorEfekPopup.f1129t0;
                        editorEfekPopup.f1129t0 = z3;
                        if (!z3) {
                            RecyclerView recyclerView5 = editorEfekPopup.C0;
                            if (recyclerView5 == null) {
                                g2.j.K0("rvParameter");
                                throw null;
                            }
                            recyclerView5.setVisibility(0);
                            NestedScrollView nestedScrollView = editorEfekPopup.F0;
                            if (nestedScrollView == null) {
                                g2.j.K0("layoutHalamanPreset");
                                throw null;
                            }
                            nestedScrollView.setVisibility(8);
                            ImageView imageView3 = editorEfekPopup.B0;
                            if (imageView3 != null) {
                                imageView3.setColorFilter(-1);
                                return;
                            } else {
                                g2.j.K0("btnPreset");
                                throw null;
                            }
                        }
                        editorEfekPopup.f1130u0 = false;
                        RecyclerView recyclerView6 = editorEfekPopup.C0;
                        if (recyclerView6 == null) {
                            g2.j.K0("rvParameter");
                            throw null;
                        }
                        recyclerView6.setVisibility(8);
                        LinearLayout linearLayout2 = editorEfekPopup.I0;
                        if (linearLayout2 == null) {
                            g2.j.K0("layoutHalamanKurva");
                            throw null;
                        }
                        linearLayout2.setVisibility(8);
                        NestedScrollView nestedScrollView2 = editorEfekPopup.F0;
                        if (nestedScrollView2 == null) {
                            g2.j.K0("layoutHalamanPreset");
                            throw null;
                        }
                        nestedScrollView2.setVisibility(0);
                        ImageView imageView4 = editorEfekPopup.B0;
                        if (imageView4 == null) {
                            g2.j.K0("btnPreset");
                            throw null;
                        }
                        imageView4.setColorFilter(Color.parseColor("#00E5FF"));
                        ImageView imageView5 = editorEfekPopup.f1135z0;
                        if (imageView5 == null) {
                            g2.j.K0("btnKurva");
                            throw null;
                        }
                        imageView5.setColorFilter(-1);
                        editorEfekPopup.W();
                        return;
                    case 2:
                        EditorEfekPopup.N(editorEfekPopup);
                        return;
                    case 3:
                        int i14 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        PopupMenu popupMenu = new PopupMenu(editorEfekPopup.F(), view2);
                        popupMenu.getMenu().add(0, 1, 0, "Salin Kurva");
                        popupMenu.getMenu().add(0, 2, 1, "Paste Kurva");
                        popupMenu.getMenu().add(0, 3, 2, "Paste ke Semua Trek Utama");
                        popupMenu.getMenu().add(0, 4, 3, editorEfekPopup.f1131v0 ? "Nonaktifkan Overshoot" : "Mode Overshoot");
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: o2.n0
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                int i15 = EditorEfekPopup.P0;
                                EditorEfekPopup editorEfekPopup2 = editorEfekPopup;
                                g2.j.q(editorEfekPopup2, "this$0");
                                int itemId = menuItem.getItemId();
                                if (itemId == 1) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva disalin!", 0).show();
                                } else if (itemId == 2) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva dipaste!", 0).show();
                                } else if (itemId == 3) {
                                    Toast.makeText(editorEfekPopup2.i(), "Diterapkan ke semua trek!", 0).show();
                                } else {
                                    if (itemId != 4) {
                                        return false;
                                    }
                                    boolean z4 = !editorEfekPopup2.f1131v0;
                                    editorEfekPopup2.f1131v0 = z4;
                                    Toast.makeText(editorEfekPopup2.i(), z4 ? "Overshoot AKTIF" : "Overshoot MATI", 0).show();
                                    CurveView curveView2 = editorEfekPopup2.J0;
                                    if (curveView2 == null) {
                                        g2.j.K0("curveViewCustom");
                                        throw null;
                                    }
                                    curveView2.setOvershootEnabled(editorEfekPopup2.f1131v0);
                                }
                                return true;
                            }
                        });
                        popupMenu.show();
                        return;
                    case 4:
                        int i15 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("*/*");
                        return;
                    case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                        EditorEfekPopup.P(editorEfekPopup);
                        return;
                    default:
                        int i16 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        if (editorEfekPopup.f1132w0) {
                            editorEfekPopup.f1132w0 = false;
                            ImageView imageView6 = editorEfekPopup.A0;
                            if (imageView6 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView6.setImageTintList(ColorStateList.valueOf(Color.parseColor("#A0A0A0")));
                            ImageView imageView7 = editorEfekPopup.A0;
                            if (imageView7 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView7.setBackgroundColor(0);
                            Toast.makeText(editorEfekPopup.i(), "Di-paste!", 0).show();
                            return;
                        }
                        e2 e2Var2 = editorEfekPopup.E0;
                        if (e2Var2 == null) {
                            g2.j.K0("adapterParam");
                            throw null;
                        }
                        if (e2Var2.f() != null) {
                            editorEfekPopup.f1132w0 = true;
                            ImageView imageView8 = editorEfekPopup.A0;
                            if (imageView8 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView8.setImageTintList(ColorStateList.valueOf(-1));
                            ImageView imageView9 = editorEfekPopup.A0;
                            if (imageView9 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView9.setBackgroundColor(Color.parseColor("#44FFFFFF"));
                            Toast.makeText(editorEfekPopup.i(), "Tersalin!", 0).show();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView3 = this.K0;
        if (imageView3 == null) {
            j.K0("btnOpsiKurva");
            throw null;
        }
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: o2.k0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EditorEfekPopup f3753b;

            {
                this.f3753b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Exception {
                int i11 = i8;
                final EditorEfekPopup editorEfekPopup = this.f3753b;
                switch (i11) {
                    case 0:
                        int i12 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("application/json");
                        return;
                    case 1:
                        int i13 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        boolean z3 = !editorEfekPopup.f1129t0;
                        editorEfekPopup.f1129t0 = z3;
                        if (!z3) {
                            RecyclerView recyclerView5 = editorEfekPopup.C0;
                            if (recyclerView5 == null) {
                                g2.j.K0("rvParameter");
                                throw null;
                            }
                            recyclerView5.setVisibility(0);
                            NestedScrollView nestedScrollView = editorEfekPopup.F0;
                            if (nestedScrollView == null) {
                                g2.j.K0("layoutHalamanPreset");
                                throw null;
                            }
                            nestedScrollView.setVisibility(8);
                            ImageView imageView4 = editorEfekPopup.B0;
                            if (imageView4 != null) {
                                imageView4.setColorFilter(-1);
                                return;
                            } else {
                                g2.j.K0("btnPreset");
                                throw null;
                            }
                        }
                        editorEfekPopup.f1130u0 = false;
                        RecyclerView recyclerView6 = editorEfekPopup.C0;
                        if (recyclerView6 == null) {
                            g2.j.K0("rvParameter");
                            throw null;
                        }
                        recyclerView6.setVisibility(8);
                        LinearLayout linearLayout2 = editorEfekPopup.I0;
                        if (linearLayout2 == null) {
                            g2.j.K0("layoutHalamanKurva");
                            throw null;
                        }
                        linearLayout2.setVisibility(8);
                        NestedScrollView nestedScrollView2 = editorEfekPopup.F0;
                        if (nestedScrollView2 == null) {
                            g2.j.K0("layoutHalamanPreset");
                            throw null;
                        }
                        nestedScrollView2.setVisibility(0);
                        ImageView imageView5 = editorEfekPopup.B0;
                        if (imageView5 == null) {
                            g2.j.K0("btnPreset");
                            throw null;
                        }
                        imageView5.setColorFilter(Color.parseColor("#00E5FF"));
                        ImageView imageView6 = editorEfekPopup.f1135z0;
                        if (imageView6 == null) {
                            g2.j.K0("btnKurva");
                            throw null;
                        }
                        imageView6.setColorFilter(-1);
                        editorEfekPopup.W();
                        return;
                    case 2:
                        EditorEfekPopup.N(editorEfekPopup);
                        return;
                    case 3:
                        int i14 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        PopupMenu popupMenu = new PopupMenu(editorEfekPopup.F(), view2);
                        popupMenu.getMenu().add(0, 1, 0, "Salin Kurva");
                        popupMenu.getMenu().add(0, 2, 1, "Paste Kurva");
                        popupMenu.getMenu().add(0, 3, 2, "Paste ke Semua Trek Utama");
                        popupMenu.getMenu().add(0, 4, 3, editorEfekPopup.f1131v0 ? "Nonaktifkan Overshoot" : "Mode Overshoot");
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: o2.n0
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                int i15 = EditorEfekPopup.P0;
                                EditorEfekPopup editorEfekPopup2 = editorEfekPopup;
                                g2.j.q(editorEfekPopup2, "this$0");
                                int itemId = menuItem.getItemId();
                                if (itemId == 1) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva disalin!", 0).show();
                                } else if (itemId == 2) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva dipaste!", 0).show();
                                } else if (itemId == 3) {
                                    Toast.makeText(editorEfekPopup2.i(), "Diterapkan ke semua trek!", 0).show();
                                } else {
                                    if (itemId != 4) {
                                        return false;
                                    }
                                    boolean z4 = !editorEfekPopup2.f1131v0;
                                    editorEfekPopup2.f1131v0 = z4;
                                    Toast.makeText(editorEfekPopup2.i(), z4 ? "Overshoot AKTIF" : "Overshoot MATI", 0).show();
                                    CurveView curveView2 = editorEfekPopup2.J0;
                                    if (curveView2 == null) {
                                        g2.j.K0("curveViewCustom");
                                        throw null;
                                    }
                                    curveView2.setOvershootEnabled(editorEfekPopup2.f1131v0);
                                }
                                return true;
                            }
                        });
                        popupMenu.show();
                        return;
                    case 4:
                        int i15 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("*/*");
                        return;
                    case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                        EditorEfekPopup.P(editorEfekPopup);
                        return;
                    default:
                        int i16 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        if (editorEfekPopup.f1132w0) {
                            editorEfekPopup.f1132w0 = false;
                            ImageView imageView7 = editorEfekPopup.A0;
                            if (imageView7 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView7.setImageTintList(ColorStateList.valueOf(Color.parseColor("#A0A0A0")));
                            ImageView imageView8 = editorEfekPopup.A0;
                            if (imageView8 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView8.setBackgroundColor(0);
                            Toast.makeText(editorEfekPopup.i(), "Di-paste!", 0).show();
                            return;
                        }
                        e2 e2Var2 = editorEfekPopup.E0;
                        if (e2Var2 == null) {
                            g2.j.K0("adapterParam");
                            throw null;
                        }
                        if (e2Var2.f() != null) {
                            editorEfekPopup.f1132w0 = true;
                            ImageView imageView9 = editorEfekPopup.A0;
                            if (imageView9 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView9.setImageTintList(ColorStateList.valueOf(-1));
                            ImageView imageView10 = editorEfekPopup.A0;
                            if (imageView10 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView10.setBackgroundColor(Color.parseColor("#44FFFFFF"));
                            Toast.makeText(editorEfekPopup.i(), "Tersalin!", 0).show();
                            return;
                        }
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = this.G0;
        if (linearLayout2 == null) {
            j.K0("btnTambahPreset");
            throw null;
        }
        linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: o2.k0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EditorEfekPopup f3753b;

            {
                this.f3753b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Exception {
                int i11 = i9;
                final EditorEfekPopup editorEfekPopup = this.f3753b;
                switch (i11) {
                    case 0:
                        int i12 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("application/json");
                        return;
                    case 1:
                        int i13 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        boolean z3 = !editorEfekPopup.f1129t0;
                        editorEfekPopup.f1129t0 = z3;
                        if (!z3) {
                            RecyclerView recyclerView5 = editorEfekPopup.C0;
                            if (recyclerView5 == null) {
                                g2.j.K0("rvParameter");
                                throw null;
                            }
                            recyclerView5.setVisibility(0);
                            NestedScrollView nestedScrollView = editorEfekPopup.F0;
                            if (nestedScrollView == null) {
                                g2.j.K0("layoutHalamanPreset");
                                throw null;
                            }
                            nestedScrollView.setVisibility(8);
                            ImageView imageView4 = editorEfekPopup.B0;
                            if (imageView4 != null) {
                                imageView4.setColorFilter(-1);
                                return;
                            } else {
                                g2.j.K0("btnPreset");
                                throw null;
                            }
                        }
                        editorEfekPopup.f1130u0 = false;
                        RecyclerView recyclerView6 = editorEfekPopup.C0;
                        if (recyclerView6 == null) {
                            g2.j.K0("rvParameter");
                            throw null;
                        }
                        recyclerView6.setVisibility(8);
                        LinearLayout linearLayout3 = editorEfekPopup.I0;
                        if (linearLayout3 == null) {
                            g2.j.K0("layoutHalamanKurva");
                            throw null;
                        }
                        linearLayout3.setVisibility(8);
                        NestedScrollView nestedScrollView2 = editorEfekPopup.F0;
                        if (nestedScrollView2 == null) {
                            g2.j.K0("layoutHalamanPreset");
                            throw null;
                        }
                        nestedScrollView2.setVisibility(0);
                        ImageView imageView5 = editorEfekPopup.B0;
                        if (imageView5 == null) {
                            g2.j.K0("btnPreset");
                            throw null;
                        }
                        imageView5.setColorFilter(Color.parseColor("#00E5FF"));
                        ImageView imageView6 = editorEfekPopup.f1135z0;
                        if (imageView6 == null) {
                            g2.j.K0("btnKurva");
                            throw null;
                        }
                        imageView6.setColorFilter(-1);
                        editorEfekPopup.W();
                        return;
                    case 2:
                        EditorEfekPopup.N(editorEfekPopup);
                        return;
                    case 3:
                        int i14 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        PopupMenu popupMenu = new PopupMenu(editorEfekPopup.F(), view2);
                        popupMenu.getMenu().add(0, 1, 0, "Salin Kurva");
                        popupMenu.getMenu().add(0, 2, 1, "Paste Kurva");
                        popupMenu.getMenu().add(0, 3, 2, "Paste ke Semua Trek Utama");
                        popupMenu.getMenu().add(0, 4, 3, editorEfekPopup.f1131v0 ? "Nonaktifkan Overshoot" : "Mode Overshoot");
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: o2.n0
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                int i15 = EditorEfekPopup.P0;
                                EditorEfekPopup editorEfekPopup2 = editorEfekPopup;
                                g2.j.q(editorEfekPopup2, "this$0");
                                int itemId = menuItem.getItemId();
                                if (itemId == 1) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva disalin!", 0).show();
                                } else if (itemId == 2) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva dipaste!", 0).show();
                                } else if (itemId == 3) {
                                    Toast.makeText(editorEfekPopup2.i(), "Diterapkan ke semua trek!", 0).show();
                                } else {
                                    if (itemId != 4) {
                                        return false;
                                    }
                                    boolean z4 = !editorEfekPopup2.f1131v0;
                                    editorEfekPopup2.f1131v0 = z4;
                                    Toast.makeText(editorEfekPopup2.i(), z4 ? "Overshoot AKTIF" : "Overshoot MATI", 0).show();
                                    CurveView curveView2 = editorEfekPopup2.J0;
                                    if (curveView2 == null) {
                                        g2.j.K0("curveViewCustom");
                                        throw null;
                                    }
                                    curveView2.setOvershootEnabled(editorEfekPopup2.f1131v0);
                                }
                                return true;
                            }
                        });
                        popupMenu.show();
                        return;
                    case 4:
                        int i15 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("*/*");
                        return;
                    case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                        EditorEfekPopup.P(editorEfekPopup);
                        return;
                    default:
                        int i16 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        if (editorEfekPopup.f1132w0) {
                            editorEfekPopup.f1132w0 = false;
                            ImageView imageView7 = editorEfekPopup.A0;
                            if (imageView7 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView7.setImageTintList(ColorStateList.valueOf(Color.parseColor("#A0A0A0")));
                            ImageView imageView8 = editorEfekPopup.A0;
                            if (imageView8 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView8.setBackgroundColor(0);
                            Toast.makeText(editorEfekPopup.i(), "Di-paste!", 0).show();
                            return;
                        }
                        e2 e2Var2 = editorEfekPopup.E0;
                        if (e2Var2 == null) {
                            g2.j.K0("adapterParam");
                            throw null;
                        }
                        if (e2Var2.f() != null) {
                            editorEfekPopup.f1132w0 = true;
                            ImageView imageView9 = editorEfekPopup.A0;
                            if (imageView9 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView9.setImageTintList(ColorStateList.valueOf(-1));
                            ImageView imageView10 = editorEfekPopup.A0;
                            if (imageView10 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView10.setBackgroundColor(Color.parseColor("#44FFFFFF"));
                            Toast.makeText(editorEfekPopup.i(), "Tersalin!", 0).show();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView4 = this.f1134y0;
        if (imageView4 == null) {
            j.K0("btnKeyframe");
            throw null;
        }
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: o2.k0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EditorEfekPopup f3753b;

            {
                this.f3753b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Exception {
                int i11 = i10;
                final EditorEfekPopup editorEfekPopup = this.f3753b;
                switch (i11) {
                    case 0:
                        int i12 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("application/json");
                        return;
                    case 1:
                        int i13 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        boolean z3 = !editorEfekPopup.f1129t0;
                        editorEfekPopup.f1129t0 = z3;
                        if (!z3) {
                            RecyclerView recyclerView5 = editorEfekPopup.C0;
                            if (recyclerView5 == null) {
                                g2.j.K0("rvParameter");
                                throw null;
                            }
                            recyclerView5.setVisibility(0);
                            NestedScrollView nestedScrollView = editorEfekPopup.F0;
                            if (nestedScrollView == null) {
                                g2.j.K0("layoutHalamanPreset");
                                throw null;
                            }
                            nestedScrollView.setVisibility(8);
                            ImageView imageView5 = editorEfekPopup.B0;
                            if (imageView5 != null) {
                                imageView5.setColorFilter(-1);
                                return;
                            } else {
                                g2.j.K0("btnPreset");
                                throw null;
                            }
                        }
                        editorEfekPopup.f1130u0 = false;
                        RecyclerView recyclerView6 = editorEfekPopup.C0;
                        if (recyclerView6 == null) {
                            g2.j.K0("rvParameter");
                            throw null;
                        }
                        recyclerView6.setVisibility(8);
                        LinearLayout linearLayout3 = editorEfekPopup.I0;
                        if (linearLayout3 == null) {
                            g2.j.K0("layoutHalamanKurva");
                            throw null;
                        }
                        linearLayout3.setVisibility(8);
                        NestedScrollView nestedScrollView2 = editorEfekPopup.F0;
                        if (nestedScrollView2 == null) {
                            g2.j.K0("layoutHalamanPreset");
                            throw null;
                        }
                        nestedScrollView2.setVisibility(0);
                        ImageView imageView6 = editorEfekPopup.B0;
                        if (imageView6 == null) {
                            g2.j.K0("btnPreset");
                            throw null;
                        }
                        imageView6.setColorFilter(Color.parseColor("#00E5FF"));
                        ImageView imageView7 = editorEfekPopup.f1135z0;
                        if (imageView7 == null) {
                            g2.j.K0("btnKurva");
                            throw null;
                        }
                        imageView7.setColorFilter(-1);
                        editorEfekPopup.W();
                        return;
                    case 2:
                        EditorEfekPopup.N(editorEfekPopup);
                        return;
                    case 3:
                        int i14 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        PopupMenu popupMenu = new PopupMenu(editorEfekPopup.F(), view2);
                        popupMenu.getMenu().add(0, 1, 0, "Salin Kurva");
                        popupMenu.getMenu().add(0, 2, 1, "Paste Kurva");
                        popupMenu.getMenu().add(0, 3, 2, "Paste ke Semua Trek Utama");
                        popupMenu.getMenu().add(0, 4, 3, editorEfekPopup.f1131v0 ? "Nonaktifkan Overshoot" : "Mode Overshoot");
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: o2.n0
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                int i15 = EditorEfekPopup.P0;
                                EditorEfekPopup editorEfekPopup2 = editorEfekPopup;
                                g2.j.q(editorEfekPopup2, "this$0");
                                int itemId = menuItem.getItemId();
                                if (itemId == 1) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva disalin!", 0).show();
                                } else if (itemId == 2) {
                                    Toast.makeText(editorEfekPopup2.i(), "Kurva dipaste!", 0).show();
                                } else if (itemId == 3) {
                                    Toast.makeText(editorEfekPopup2.i(), "Diterapkan ke semua trek!", 0).show();
                                } else {
                                    if (itemId != 4) {
                                        return false;
                                    }
                                    boolean z4 = !editorEfekPopup2.f1131v0;
                                    editorEfekPopup2.f1131v0 = z4;
                                    Toast.makeText(editorEfekPopup2.i(), z4 ? "Overshoot AKTIF" : "Overshoot MATI", 0).show();
                                    CurveView curveView2 = editorEfekPopup2.J0;
                                    if (curveView2 == null) {
                                        g2.j.K0("curveViewCustom");
                                        throw null;
                                    }
                                    curveView2.setOvershootEnabled(editorEfekPopup2.f1131v0);
                                }
                                return true;
                            }
                        });
                        popupMenu.show();
                        return;
                    case 4:
                        int i15 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        editorEfekPopup.O0.a("*/*");
                        return;
                    case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                        EditorEfekPopup.P(editorEfekPopup);
                        return;
                    default:
                        int i16 = EditorEfekPopup.P0;
                        g2.j.q(editorEfekPopup, "this$0");
                        if (editorEfekPopup.f1132w0) {
                            editorEfekPopup.f1132w0 = false;
                            ImageView imageView8 = editorEfekPopup.A0;
                            if (imageView8 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView8.setImageTintList(ColorStateList.valueOf(Color.parseColor("#A0A0A0")));
                            ImageView imageView9 = editorEfekPopup.A0;
                            if (imageView9 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView9.setBackgroundColor(0);
                            Toast.makeText(editorEfekPopup.i(), "Di-paste!", 0).show();
                            return;
                        }
                        e2 e2Var2 = editorEfekPopup.E0;
                        if (e2Var2 == null) {
                            g2.j.K0("adapterParam");
                            throw null;
                        }
                        if (e2Var2.f() != null) {
                            editorEfekPopup.f1132w0 = true;
                            ImageView imageView10 = editorEfekPopup.A0;
                            if (imageView10 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView10.setImageTintList(ColorStateList.valueOf(-1));
                            ImageView imageView11 = editorEfekPopup.A0;
                            if (imageView11 == null) {
                                g2.j.K0("btnCopyPaste");
                                throw null;
                            }
                            imageView11.setBackgroundColor(Color.parseColor("#44FFFFFF"));
                            Toast.makeText(editorEfekPopup.i(), "Tersalin!", 0).show();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView5 = this.A0;
        if (imageView5 != null) {
            imageView5.setOnClickListener(new View.OnClickListener(this) { // from class: o2.k0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ EditorEfekPopup f3753b;

                {
                    this.f3753b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws Exception {
                    int i11 = i7;
                    final EditorEfekPopup editorEfekPopup = this.f3753b;
                    switch (i11) {
                        case 0:
                            int i12 = EditorEfekPopup.P0;
                            g2.j.q(editorEfekPopup, "this$0");
                            editorEfekPopup.O0.a("application/json");
                            return;
                        case 1:
                            int i13 = EditorEfekPopup.P0;
                            g2.j.q(editorEfekPopup, "this$0");
                            boolean z3 = !editorEfekPopup.f1129t0;
                            editorEfekPopup.f1129t0 = z3;
                            if (!z3) {
                                RecyclerView recyclerView5 = editorEfekPopup.C0;
                                if (recyclerView5 == null) {
                                    g2.j.K0("rvParameter");
                                    throw null;
                                }
                                recyclerView5.setVisibility(0);
                                NestedScrollView nestedScrollView = editorEfekPopup.F0;
                                if (nestedScrollView == null) {
                                    g2.j.K0("layoutHalamanPreset");
                                    throw null;
                                }
                                nestedScrollView.setVisibility(8);
                                ImageView imageView6 = editorEfekPopup.B0;
                                if (imageView6 != null) {
                                    imageView6.setColorFilter(-1);
                                    return;
                                } else {
                                    g2.j.K0("btnPreset");
                                    throw null;
                                }
                            }
                            editorEfekPopup.f1130u0 = false;
                            RecyclerView recyclerView6 = editorEfekPopup.C0;
                            if (recyclerView6 == null) {
                                g2.j.K0("rvParameter");
                                throw null;
                            }
                            recyclerView6.setVisibility(8);
                            LinearLayout linearLayout3 = editorEfekPopup.I0;
                            if (linearLayout3 == null) {
                                g2.j.K0("layoutHalamanKurva");
                                throw null;
                            }
                            linearLayout3.setVisibility(8);
                            NestedScrollView nestedScrollView2 = editorEfekPopup.F0;
                            if (nestedScrollView2 == null) {
                                g2.j.K0("layoutHalamanPreset");
                                throw null;
                            }
                            nestedScrollView2.setVisibility(0);
                            ImageView imageView7 = editorEfekPopup.B0;
                            if (imageView7 == null) {
                                g2.j.K0("btnPreset");
                                throw null;
                            }
                            imageView7.setColorFilter(Color.parseColor("#00E5FF"));
                            ImageView imageView8 = editorEfekPopup.f1135z0;
                            if (imageView8 == null) {
                                g2.j.K0("btnKurva");
                                throw null;
                            }
                            imageView8.setColorFilter(-1);
                            editorEfekPopup.W();
                            return;
                        case 2:
                            EditorEfekPopup.N(editorEfekPopup);
                            return;
                        case 3:
                            int i14 = EditorEfekPopup.P0;
                            g2.j.q(editorEfekPopup, "this$0");
                            PopupMenu popupMenu = new PopupMenu(editorEfekPopup.F(), view2);
                            popupMenu.getMenu().add(0, 1, 0, "Salin Kurva");
                            popupMenu.getMenu().add(0, 2, 1, "Paste Kurva");
                            popupMenu.getMenu().add(0, 3, 2, "Paste ke Semua Trek Utama");
                            popupMenu.getMenu().add(0, 4, 3, editorEfekPopup.f1131v0 ? "Nonaktifkan Overshoot" : "Mode Overshoot");
                            popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: o2.n0
                                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem menuItem) {
                                    int i15 = EditorEfekPopup.P0;
                                    EditorEfekPopup editorEfekPopup2 = editorEfekPopup;
                                    g2.j.q(editorEfekPopup2, "this$0");
                                    int itemId = menuItem.getItemId();
                                    if (itemId == 1) {
                                        Toast.makeText(editorEfekPopup2.i(), "Kurva disalin!", 0).show();
                                    } else if (itemId == 2) {
                                        Toast.makeText(editorEfekPopup2.i(), "Kurva dipaste!", 0).show();
                                    } else if (itemId == 3) {
                                        Toast.makeText(editorEfekPopup2.i(), "Diterapkan ke semua trek!", 0).show();
                                    } else {
                                        if (itemId != 4) {
                                            return false;
                                        }
                                        boolean z4 = !editorEfekPopup2.f1131v0;
                                        editorEfekPopup2.f1131v0 = z4;
                                        Toast.makeText(editorEfekPopup2.i(), z4 ? "Overshoot AKTIF" : "Overshoot MATI", 0).show();
                                        CurveView curveView2 = editorEfekPopup2.J0;
                                        if (curveView2 == null) {
                                            g2.j.K0("curveViewCustom");
                                            throw null;
                                        }
                                        curveView2.setOvershootEnabled(editorEfekPopup2.f1131v0);
                                    }
                                    return true;
                                }
                            });
                            popupMenu.show();
                            return;
                        case 4:
                            int i15 = EditorEfekPopup.P0;
                            g2.j.q(editorEfekPopup, "this$0");
                            editorEfekPopup.O0.a("*/*");
                            return;
                        case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                            EditorEfekPopup.P(editorEfekPopup);
                            return;
                        default:
                            int i16 = EditorEfekPopup.P0;
                            g2.j.q(editorEfekPopup, "this$0");
                            if (editorEfekPopup.f1132w0) {
                                editorEfekPopup.f1132w0 = false;
                                ImageView imageView9 = editorEfekPopup.A0;
                                if (imageView9 == null) {
                                    g2.j.K0("btnCopyPaste");
                                    throw null;
                                }
                                imageView9.setImageTintList(ColorStateList.valueOf(Color.parseColor("#A0A0A0")));
                                ImageView imageView10 = editorEfekPopup.A0;
                                if (imageView10 == null) {
                                    g2.j.K0("btnCopyPaste");
                                    throw null;
                                }
                                imageView10.setBackgroundColor(0);
                                Toast.makeText(editorEfekPopup.i(), "Di-paste!", 0).show();
                                return;
                            }
                            e2 e2Var2 = editorEfekPopup.E0;
                            if (e2Var2 == null) {
                                g2.j.K0("adapterParam");
                                throw null;
                            }
                            if (e2Var2.f() != null) {
                                editorEfekPopup.f1132w0 = true;
                                ImageView imageView11 = editorEfekPopup.A0;
                                if (imageView11 == null) {
                                    g2.j.K0("btnCopyPaste");
                                    throw null;
                                }
                                imageView11.setImageTintList(ColorStateList.valueOf(-1));
                                ImageView imageView12 = editorEfekPopup.A0;
                                if (imageView12 == null) {
                                    g2.j.K0("btnCopyPaste");
                                    throw null;
                                }
                                imageView12.setBackgroundColor(Color.parseColor("#44FFFFFF"));
                                Toast.makeText(editorEfekPopup.i(), "Tersalin!", 0).show();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            j.K0("btnCopyPaste");
            throw null;
        }
    }

    public final void V(long j4) {
        float[] fArrNativeGetInterpolatedValues = nativeGetInterpolatedValues(j4);
        int length = fArrNativeGetInterpolatedValues.length;
        boolean z3 = false;
        for (int i4 = 0; i4 < length; i4++) {
            ArrayList arrayList = this.L0;
            if (i4 < arrayList.size()) {
                f2 f2Var = (f2) arrayList.get(i4);
                float f4 = fArrNativeGetInterpolatedValues[i4];
                if (Math.abs(f2Var.f3708c - f4) > 0.05f) {
                    f2Var.f3708c = f4;
                    z3 = true;
                }
            }
        }
        if (z3) {
            e2 e2Var = this.E0;
            if (e2Var == null) {
                j.K0("adapterParam");
                throw null;
            }
            e2Var.c();
        }
    }

    public final void W() {
        String name;
        ArrayList arrayList = this.M0;
        arrayList.clear();
        String strNativeGetEffectHash = nativeGetEffectHash();
        File file = new File(F().getFilesDir(), "saved_presets");
        if (!file.exists()) {
            file.mkdirs();
        }
        File[] fileArrListFiles = file.listFiles(new m0(0));
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    j.n(file2);
                    String strY = a.Y(file2);
                    JSONObject jSONObject = new JSONObject(strY);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("target");
                    String str = "";
                    String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("effect_id", "") : null;
                    if (strOptString != null) {
                        str = strOptString;
                    }
                    if (str.length() > 0 && j3.m.D0(strNativeGetEffectHash, str, false)) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("info");
                        if (jSONObjectOptJSONObject2 == null || (name = jSONObjectOptJSONObject2.optString("nama_preset", file2.getName())) == null) {
                            name = file2.getName();
                        }
                        String absolutePath = file2.getAbsolutePath();
                        j.p(absolutePath, "getAbsolutePath(...)");
                        j.n(name);
                        arrayList.add(new s0(absolutePath, name, strY));
                    }
                } catch (Exception unused) {
                }
            }
        }
        r0 r0Var = this.N0;
        if (r0Var == null) {
            j.K0("adapterPreset");
            throw null;
        }
        r0Var.c();
    }

    public final void X() {
        long[] jArrNativeGetKeyframeOffsets = nativeGetKeyframeOffsets(this.f1128s0);
        float[] fArr = new float[jArrNativeGetKeyframeOffsets.length];
        int length = jArrNativeGetKeyframeOffsets.length;
        for (int i4 = 0; i4 < length; i4++) {
            fArr[i4] = jArrNativeGetKeyframeOffsets[i4] / this.f1126q0;
        }
        MiniTimelineView miniTimelineView = this.D0;
        if (miniTimelineView == null) {
            j.K0("miniTimelineView");
            throw null;
        }
        miniTimelineView.setKeyframeXList(fArr);
        MiniTimelineView miniTimelineView2 = this.D0;
        if (miniTimelineView2 == null) {
            j.K0("miniTimelineView");
            throw null;
        }
        miniTimelineView2.invalidate();
    }

    public final void Y(String str, String str2) {
        try {
            if (!nativeApplyPreset(str, this.f1120k0)) {
                Toast.makeText(i(), "Gagal memproses preset! Pastikan efek sesuai.", 0).show();
                return;
            }
            String absolutePath = new File(F().getFilesDir(), "cache_draft_aktif.json").getAbsolutePath();
            j.p(absolutePath, "getAbsolutePath(...)");
            nativeSaveChanges(absolutePath);
            Toast.makeText(i(), "BOOM! Berhasil Menerapkan: " + str2, 0).show();
            new Thread(new a.d(13, this)).start();
            this.f1129t0 = false;
            RecyclerView recyclerView = this.C0;
            if (recyclerView == null) {
                j.K0("rvParameter");
                throw null;
            }
            recyclerView.setVisibility(0);
            NestedScrollView nestedScrollView = this.F0;
            if (nestedScrollView == null) {
                j.K0("layoutHalamanPreset");
                throw null;
            }
            nestedScrollView.setVisibility(8);
            ImageView imageView = this.B0;
            if (imageView != null) {
                imageView.setColorFilter(-1);
            } else {
                j.K0("btnPreset");
                throw null;
            }
        } catch (Exception unused) {
        }
    }

    @Override // z0.l, z0.r
    public final void s(Bundle bundle) {
        super.s(bundle);
        Bundle bundle2 = this.f5231f;
        if (bundle2 != null) {
            String string = bundle2.getString("ARG_NAMA");
            if (string == null) {
                string = "Efek";
            }
            this.f1119j0 = string;
            String string2 = bundle2.getString("ARG_ID");
            if (string2 == null) {
                string2 = "";
            }
            this.f1120k0 = string2;
            this.f1121l0 = bundle2.getFloat("ARG_POSX");
            this.f1122m0 = bundle2.getFloat("ARG_LEBAR");
            float[] floatArray = bundle2.getFloatArray("ARG_KF");
            if (floatArray == null) {
                floatArray = new float[0];
            }
            this.f1123n0 = floatArray;
            float[] floatArray2 = bundle2.getFloatArray("ARG_BEATS");
            if (floatArray2 == null) {
                floatArray2 = new float[0];
            }
            this.f1124o0 = floatArray2;
            this.f1125p0 = bundle2.getLong("ARG_PLAYHEAD");
            this.f1126q0 = bundle2.getFloat("ARG_SKALA");
        }
    }

    @Override // z0.r
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        j.q(layoutInflater, "inflater");
        return layoutInflater.inflate(top.niunaijun.blackbox.R.layout.layout_popup_editor, viewGroup, false);
    }

    @Override // z0.l, z0.r
    public final void u() {
        super.u();
        String absolutePath = new File(F().getFilesDir(), "cache_draft_aktif.json").getAbsolutePath();
        j.n(absolutePath);
        nativeSaveChanges(absolutePath);
    }

    @Override // z0.l, z0.r
    public final void y() {
        super.y();
        Dialog dialog = this.f5162e0;
        h hVar = dialog instanceof h ? (h) dialog : null;
        View viewFindViewById = hVar != null ? hVar.findViewById(top.niunaijun.blackbox.R.id.design_bottom_sheet) : null;
        if (viewFindViewById != null) {
            int i4 = (int) (((double) m().getDisplayMetrics().heightPixels) * 0.85d);
            viewFindViewById.getLayoutParams().height = i4;
            viewFindViewById.requestLayout();
            BottomSheetBehavior bottomSheetBehaviorB = BottomSheetBehavior.B(viewFindViewById);
            j.p(bottomSheetBehaviorB, "from(...)");
            bottomSheetBehaviorB.H(i4);
            bottomSheetBehaviorB.I(3);
            bottomSheetBehaviorB.J = true;
        }
    }
}
