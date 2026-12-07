package k3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Xml;
import android.view.View;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import k.c4;
import k.e4;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f3404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f3405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f3406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f3407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f3408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f3409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Field f3410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f3411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z1.c f3412i = new z1.c(4, "REMOVED_TASK");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z1.c f3413j = new z1.c(4, "CLOSED_EMPTY");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final z1.c f3414k = new z1.c(4, "COMPLETING_ALREADY");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final z1.c f3415l = new z1.c(4, "COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final z1.c f3416m = new z1.c(4, "COMPLETING_RETRY");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final z1.c f3417n = new z1.c(4, "TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final z1.c f3418o = new z1.c(4, "SEALED");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final y f3419p = new y(false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final y f3420q = new y(true);

    /* JADX WARN: Code duplicated, block: B:184:0x0285  */
    /* JADX WARN: Code duplicated, block: B:201:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:203:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:207:0x0303  */
    /* JADX WARN: Code duplicated, block: B:299:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:408:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:409:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:412:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:413:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:416:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:417:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:419:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:421:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:424:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:426:0x06ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:436:0x0709 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:72:0x010b  */
    public static void a(t.e eVar, r.d dVar, ArrayList arrayList, int i4) {
        int i5;
        t.b[] bVarArr;
        int i6;
        int i7;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        t.c[] cVarArr;
        int i8;
        t.b[] bVarArr2;
        t.d dVar2;
        int i9;
        int i10;
        int i11;
        t.d dVar3;
        r.i iVar;
        r.i iVar2;
        t.c cVar;
        t.c cVar2;
        r.i iVar3;
        t.d dVar4;
        t.c[] cVarArr2;
        t.d dVar5;
        int i12;
        t.c cVar3;
        t.c cVar4;
        r.i iVar4;
        t.c cVar5;
        r.i iVar5;
        int size;
        boolean z7;
        t.c cVar6;
        t.d dVar6;
        int i13;
        t.d dVar7;
        t.e eVar2 = eVar;
        int i14 = 2;
        if (i4 == 0) {
            i5 = eVar2.f4493z0;
            bVarArr = eVar2.C0;
            i6 = 0;
        } else {
            i5 = eVar2.A0;
            bVarArr = eVar2.B0;
            i6 = 2;
        }
        int i15 = 0;
        while (i15 < i5) {
            t.b bVar = bVarArr[i15];
            boolean z8 = bVar.f4433q;
            t.d dVar8 = bVar.f4417a;
            int i16 = 3;
            int i17 = 1;
            int i18 = 8;
            if (z8) {
                i7 = i15;
                z3 = true;
            } else {
                int i19 = bVar.f4428l;
                int i20 = i19 * 2;
                t.d dVar9 = dVar8;
                t.d dVar10 = dVar9;
                boolean z9 = false;
                while (!z9) {
                    bVar.f4425i += i17;
                    dVar9.f4468m0[i19] = null;
                    dVar9.f4466l0[i19] = null;
                    int i21 = dVar9.f4456g0;
                    t.c[] cVarArr3 = dVar9.Q;
                    if (i21 != i18) {
                        dVar9.k(i19);
                        cVarArr3[i20].e();
                        int i22 = i20 + 1;
                        cVarArr3[i22].e();
                        cVarArr3[i20].e();
                        cVarArr3[i22].e();
                        if (bVar.f4418b == null) {
                            bVar.f4418b = dVar9;
                        }
                        bVar.f4420d = dVar9;
                        int i23 = dVar9.f4474p0[i19];
                        if (i23 == i16) {
                            int i24 = dVar9.f4478t[i19];
                            if (i24 == 0 || i24 == i16 || i24 == i14) {
                                bVar.f4426j++;
                                float f4 = dVar9.f4464k0[i19];
                                if (f4 > 0.0f) {
                                    bVar.f4427k += f4;
                                }
                                if (dVar9.f4456g0 != 8 && i23 == 3 && (i24 == 0 || i24 == 3)) {
                                    if (f4 < 0.0f) {
                                        bVar.f4430n = true;
                                    } else {
                                        bVar.f4431o = true;
                                    }
                                    if (bVar.f4424h == null) {
                                        bVar.f4424h = new ArrayList();
                                    }
                                    bVar.f4424h.add(dVar9);
                                }
                                if (bVar.f4422f == null) {
                                    bVar.f4422f = dVar9;
                                }
                                t.d dVar11 = bVar.f4423g;
                                if (dVar11 != null) {
                                    dVar11.f4466l0[i19] = dVar9;
                                }
                                bVar.f4423g = dVar9;
                            }
                            if (i19 == 0) {
                                if (dVar9.f4476r == 0 && dVar9.f4479u == 0) {
                                    int i25 = dVar9.f4480v;
                                }
                            } else if (dVar9.f4477s == 0 && dVar9.f4482x == 0) {
                                int i26 = dVar9.f4483y;
                            }
                        } else {
                            i15 = i15;
                        }
                    } else {
                        i15 = i15;
                    }
                    t.d dVar12 = dVar10;
                    if (dVar12 != dVar9) {
                        dVar12.f4468m0[i19] = dVar9;
                    }
                    t.c cVar7 = cVarArr3[i20 + 1].f4439f;
                    if (cVar7 != null) {
                        dVar7 = cVar7.f4437d;
                        t.c cVar8 = dVar7.Q[i20].f4439f;
                        if (cVar8 == null || cVar8.f4437d != dVar9) {
                            dVar7 = null;
                        }
                    } else {
                        dVar7 = null;
                    }
                    if (dVar7 == null) {
                        dVar7 = dVar9;
                        z9 = true;
                    }
                    dVar10 = dVar9;
                    i15 = i15;
                    i17 = 1;
                    i18 = 8;
                    i14 = 2;
                    dVar9 = dVar7;
                    i16 = 3;
                }
                i7 = i15;
                t.d dVar13 = bVar.f4418b;
                if (dVar13 != null) {
                    dVar13.Q[i20].e();
                }
                t.d dVar14 = bVar.f4420d;
                if (dVar14 != null) {
                    dVar14.Q[i20 + 1].e();
                }
                bVar.f4419c = dVar9;
                if (i19 == 0 && bVar.f4429m) {
                    bVar.f4421e = dVar9;
                } else {
                    bVar.f4421e = dVar8;
                }
                bVar.f4432p = bVar.f4431o && bVar.f4430n;
                z3 = true;
            }
            bVar.f4433q = z3;
            if (arrayList == 0 || arrayList.contains(dVar8)) {
                t.d dVar15 = bVar.f4419c;
                t.d dVar16 = bVar.f4418b;
                t.d dVar17 = bVar.f4420d;
                t.d dVar18 = bVar.f4421e;
                float f5 = bVar.f4427k;
                boolean z10 = eVar2.f4474p0[i4] == 2;
                if (i4 == 0) {
                    int i27 = dVar18.f4460i0;
                    boolean z11 = i27 == 0;
                    z6 = i27 == 1;
                    z4 = i27 == 2;
                    z5 = z11;
                } else {
                    int i28 = dVar18.f4462j0;
                    boolean z12 = i28 == 0;
                    boolean z13 = i28 == 1;
                    z4 = i28 == 2;
                    z5 = z12;
                    z6 = z13;
                }
                boolean z14 = false;
                while (true) {
                    cVarArr = eVar2.Q;
                    if (z14) {
                        break;
                    }
                    t.c cVar9 = dVar8.Q[i6];
                    int i29 = z4 ? 1 : 4;
                    int iE = cVar9.e();
                    boolean z15 = z14;
                    int[] iArr = dVar8.f4474p0;
                    int i30 = i5;
                    t.b[] bVarArr3 = bVarArr;
                    boolean z16 = iArr[i4] == 3 && dVar8.f4478t[i4] == 0;
                    t.c cVar10 = cVar9.f4439f;
                    if (cVar10 != null && dVar8 != dVar8) {
                        iE = cVar10.e() + iE;
                    }
                    int i31 = iE;
                    if (z4 && dVar8 != dVar8 && dVar8 != dVar16) {
                        i29 = 8;
                    }
                    t.c cVar11 = cVar9.f4439f;
                    if (cVar11 != null) {
                        if (dVar8 == dVar16) {
                            dVar.f(cVar9.f4442i, cVar11.f4442i, i31, 6);
                        } else {
                            dVar.f(cVar9.f4442i, cVar11.f4442i, i31, 8);
                        }
                        if (z16 && !z4) {
                            i29 = 5;
                        }
                        dVar.e(cVar9.f4442i, cVar9.f4439f.f4442i, i31, (dVar8 == dVar16 && z4 && dVar8.S[i4]) ? 5 : i29);
                    } else {
                        bVar = bVar;
                        dVar8 = dVar8;
                    }
                    t.c[] cVarArr4 = dVar8.Q;
                    if (z10) {
                        if (dVar8.f4456g0 == 8 || iArr[i4] != 3) {
                            i13 = 0;
                        } else {
                            i13 = 0;
                            dVar.f(cVarArr4[i6 + 1].f4442i, cVarArr4[i6].f4442i, 0, 5);
                        }
                        dVar.f(cVarArr4[i6].f4442i, cVarArr[i6].f4442i, i13, 8);
                    }
                    t.c cVar12 = cVarArr4[i6 + 1].f4439f;
                    if (cVar12 != null) {
                        dVar6 = cVar12.f4437d;
                        t.c cVar13 = dVar6.Q[i6].f4439f;
                        if (cVar13 == null || cVar13.f4437d != dVar8) {
                            dVar6 = null;
                        }
                    } else {
                        dVar6 = null;
                    }
                    if (dVar6 != null) {
                        dVar8 = dVar6;
                        z14 = z15;
                    } else {
                        z14 = true;
                    }
                    dVar18 = dVar18;
                    i5 = i30;
                    bVarArr = bVarArr3;
                    dVar8 = dVar8;
                    bVar = bVar;
                }
                t.b bVar2 = bVar;
                t.d dVar19 = dVar18;
                t.d dVar20 = dVar8;
                i8 = i5;
                bVarArr2 = bVarArr;
                if (dVar17 != null) {
                    int i32 = i6 + 1;
                    if (dVar15.Q[i32].f4439f != null) {
                        t.c cVar14 = dVar17.Q[i32];
                        if (dVar17.f4474p0[i4] == 3 && dVar17.f4478t[i4] == 0 && !z4) {
                            t.c cVar15 = cVar14.f4439f;
                            if (cVar15.f4437d == eVar2) {
                                dVar.e(cVar14.f4442i, cVar15.f4442i, -cVar14.e(), 5);
                            } else if (z4) {
                                cVar6 = cVar14.f4439f;
                                if (cVar6.f4437d == eVar2) {
                                    dVar.e(cVar14.f4442i, cVar6.f4442i, -cVar14.e(), 4);
                                }
                            }
                        } else if (z4) {
                            cVar6 = cVar14.f4439f;
                            if (cVar6.f4437d == eVar2) {
                                dVar.e(cVar14.f4442i, cVar6.f4442i, -cVar14.e(), 4);
                            }
                        }
                        dVar.g(cVar14.f4442i, dVar15.Q[i32].f4439f.f4442i, -cVar14.e(), 6);
                    }
                }
                if (z10) {
                    int i33 = i6 + 1;
                    r.i iVar6 = cVarArr[i33].f4442i;
                    t.c cVar16 = dVar15.Q[i33];
                    dVar.f(iVar6, cVar16.f4442i, cVar16.e(), 8);
                }
                ArrayList arrayList2 = bVar2.f4424h;
                if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                    float f6 = (!bVar2.f4430n || bVar2.f4432p) ? f5 : bVar2.f4426j;
                    t.d dVar21 = null;
                    float f7 = 0.0f;
                    int i34 = 0;
                    while (i34 < size) {
                        t.d dVar22 = (t.d) arrayList2.get(i34);
                        float f8 = dVar22.f4464k0[i4];
                        t.c[] cVarArr5 = dVar22.Q;
                        if (f8 < 0.0f) {
                            if (bVar2.f4432p) {
                                r.i iVar7 = cVarArr5[i6 + 1].f4442i;
                                r.i iVar8 = cVarArr5[i6].f4442i;
                                z7 = false;
                                dVar.e(iVar7, iVar8, 0, 4);
                            } else {
                                f8 = 1.0f;
                            }
                            arrayList2 = arrayList2;
                            size = size;
                            i34++;
                            size = size;
                            arrayList2 = arrayList2;
                        }
                        if (f8 == 0.0f) {
                            r.i iVar9 = cVarArr5[i6 + 1].f4442i;
                            r.i iVar10 = cVarArr5[i6].f4442i;
                            z7 = false;
                            dVar.e(iVar9, iVar10, 0, 8);
                            arrayList2 = arrayList2;
                            size = size;
                        } else {
                            if (dVar21 != null) {
                                t.c[] cVarArr6 = dVar21.Q;
                                r.i iVar11 = cVarArr6[i6].f4442i;
                                int i35 = i6 + 1;
                                r.i iVar12 = cVarArr6[i35].f4442i;
                                r.i iVar13 = cVarArr5[i6].f4442i;
                                r.i iVar14 = cVarArr5[i35].f4442i;
                                r.c cVarL = dVar.l();
                                cVarL.f4272b = 0.0f;
                                if (f6 == 0.0f || f7 == f8) {
                                    cVarL.f4274d.d(iVar11, 1.0f);
                                    cVarL.f4274d.d(iVar12, -1.0f);
                                    cVarL.f4274d.d(iVar14, 1.0f);
                                    cVarL.f4274d.d(iVar13, -1.0f);
                                } else if (f7 == 0.0f) {
                                    cVarL.f4274d.d(iVar11, 1.0f);
                                    cVarL.f4274d.d(iVar12, -1.0f);
                                } else if (f8 == 0.0f) {
                                    cVarL.f4274d.d(iVar13, 1.0f);
                                    cVarL.f4274d.d(iVar14, -1.0f);
                                } else {
                                    float f9 = (f7 / f6) / (f8 / f6);
                                    cVarL.f4274d.d(iVar11, 1.0f);
                                    cVarL.f4274d.d(iVar12, -1.0f);
                                    cVarL.f4274d.d(iVar14, f9);
                                    cVarL.f4274d.d(iVar13, -f9);
                                }
                                dVar.c(cVarL);
                            } else {
                                f8 = f8;
                            }
                            f7 = f8;
                            dVar21 = dVar22;
                        }
                        i34++;
                        size = size;
                        arrayList2 = arrayList2;
                    }
                }
                if (dVar16 == null || !(dVar16 == dVar17 || z4)) {
                    dVar2 = dVar17;
                    i9 = i7;
                    if (!z5 || dVar16 == null) {
                        int i36 = 8;
                        if (z6 && dVar16 != null) {
                            int i37 = bVar2.f4426j;
                            boolean z17 = i37 > 0 && bVar2.f4425i == i37;
                            t.d dVar23 = dVar16;
                            t.d dVar24 = dVar23;
                            while (dVar24 != null) {
                                t.d dVar25 = dVar24.f4468m0[i4];
                                while (dVar25 != null && dVar25.f4456g0 == i36) {
                                    dVar25 = dVar25.f4468m0[i4];
                                }
                                if (dVar24 == dVar16 || dVar24 == dVar2 || dVar25 == null) {
                                    dVar23 = dVar23;
                                    i9 = i9;
                                    i11 = i36;
                                } else {
                                    t.d dVar26 = dVar25 == dVar2 ? null : dVar25;
                                    t.c[] cVarArr7 = dVar24.Q;
                                    t.c cVar17 = cVarArr7[i6];
                                    r.i iVar15 = cVar17.f4442i;
                                    int i38 = i6 + 1;
                                    r.i iVar16 = dVar23.Q[i38].f4442i;
                                    int iE2 = cVar17.e();
                                    int iE3 = cVarArr7[i38].e();
                                    if (dVar26 != null) {
                                        cVar = dVar26.Q[i6];
                                        iVar = cVar.f4442i;
                                        dVar3 = dVar26;
                                        t.c cVar18 = cVar.f4439f;
                                        iVar2 = cVar18 != null ? cVar18.f4442i : null;
                                    } else {
                                        dVar3 = dVar26;
                                        t.c cVar19 = dVar2.Q[i6];
                                        iVar = cVar19 != null ? cVar19.f4442i : null;
                                        iVar2 = cVarArr7[i38].f4442i;
                                        cVar = cVar19;
                                    }
                                    int iE4 = cVar != null ? cVar.e() + iE3 : iE3;
                                    int iE5 = dVar23.Q[i38].e() + iE2;
                                    int i39 = z17 ? 8 : 4;
                                    if (iVar15 == null || iVar16 == null || iVar == null || iVar2 == null) {
                                        i11 = 8;
                                    } else {
                                        i11 = 8;
                                        dVar.b(iVar15, iVar16, iE5, 0.5f, iVar, iVar2, iE4, i39);
                                    }
                                    dVar25 = dVar3;
                                }
                                dVar23 = dVar24.f4456g0 != i11 ? dVar24 : dVar23;
                                dVar24 = dVar25;
                                i36 = i11;
                                i9 = i9;
                            }
                            i10 = i9;
                            t.c cVar20 = dVar16.Q[i6];
                            t.c cVar21 = dVar20.Q[i6].f4439f;
                            int i40 = i6 + 1;
                            t.c cVar22 = dVar2.Q[i40];
                            t.c cVar23 = dVar15.Q[i40].f4439f;
                            if (cVar21 != null) {
                                if (dVar16 != dVar2) {
                                    dVar.e(cVar20.f4442i, cVar21.f4442i, cVar20.e(), 5);
                                } else if (cVar23 != null) {
                                    dVar.b(cVar20.f4442i, cVar21.f4442i, cVar20.e(), 0.5f, cVar22.f4442i, cVar23.f4442i, cVar22.e(), 5);
                                }
                            }
                            if (cVar23 != null && dVar16 != dVar2) {
                                dVar.e(cVar22.f4442i, cVar23.f4442i, -cVar22.e(), 5);
                            }
                        }
                        if ((z5 || z6) && dVar16 != null && dVar16 != dVar2) {
                            cVarArr2 = dVar16.Q;
                            t.c cVar24 = cVarArr2[i6];
                            if (dVar2 == null) {
                                dVar5 = dVar16;
                            } else {
                                dVar5 = dVar2;
                            }
                            i12 = i6 + 1;
                            t.c[] cVarArr8 = dVar5.Q;
                            cVar3 = cVarArr8[i12];
                            cVar4 = cVar24.f4439f;
                            if (cVar4 != null) {
                                iVar4 = cVar4.f4442i;
                            } else {
                                iVar4 = null;
                            }
                            cVar5 = cVar3.f4439f;
                            if (cVar5 != null) {
                                iVar5 = cVar5.f4442i;
                            } else {
                                iVar5 = null;
                            }
                            if (dVar15 != dVar5) {
                                t.c cVar25 = dVar15.Q[i12].f4439f;
                                iVar5 = cVar25 != null ? cVar25.f4442i : null;
                            }
                            if (dVar16 == dVar5) {
                                cVar3 = cVarArr2[i12];
                            }
                            if (iVar4 == null && iVar5 != null) {
                                dVar.b(cVar24.f4442i, iVar4, cVar24.e(), 0.5f, iVar5, cVar3.f4442i, cVarArr8[i12].e(), 5);
                            }
                        }
                    } else {
                        int i41 = bVar2.f4426j;
                        boolean z18 = i41 > 0 && bVar2.f4425i == i41;
                        t.d dVar27 = dVar16;
                        t.d dVar28 = dVar27;
                        while (dVar28 != null) {
                            t.d dVar29 = dVar28.f4468m0[i4];
                            while (dVar29 != null && dVar29.f4456g0 == 8) {
                                dVar29 = dVar29.f4468m0[i4];
                            }
                            if (dVar29 != null || dVar28 == dVar2) {
                                t.c[] cVarArr9 = dVar28.Q;
                                t.c cVar26 = cVarArr9[i6];
                                r.i iVar17 = cVar26.f4442i;
                                t.c cVar27 = cVar26.f4439f;
                                r.i iVar18 = cVar27 != null ? cVar27.f4442i : null;
                                if (dVar27 != dVar28) {
                                    iVar18 = dVar27.Q[i6 + 1].f4442i;
                                } else if (dVar28 == dVar16) {
                                    t.c cVar28 = dVar20.Q[i6].f4439f;
                                    iVar18 = cVar28 != null ? cVar28.f4442i : null;
                                }
                                int iE6 = cVar26.e();
                                int i42 = i6 + 1;
                                int iE7 = cVarArr9[i42].e();
                                if (dVar29 != null) {
                                    cVar2 = dVar29.Q[i6];
                                    iVar3 = cVar2.f4442i;
                                } else {
                                    cVar2 = dVar15.Q[i42].f4439f;
                                    iVar3 = cVar2 != null ? cVar2.f4442i : null;
                                }
                                r.i iVar19 = cVarArr9[i42].f4442i;
                                if (cVar2 != null) {
                                    iE7 = cVar2.e() + iE7;
                                }
                                int iE8 = dVar27.Q[i42].e() + iE6;
                                if (iVar17 == null || iVar18 == null || iVar3 == null || iVar19 == null) {
                                    dVar4 = dVar29;
                                } else {
                                    if (dVar28 == dVar16) {
                                        iE8 = dVar16.Q[i6].e();
                                    }
                                    if (dVar28 == dVar2) {
                                        iE7 = dVar2.Q[i42].e();
                                    }
                                    int i43 = iE7;
                                    dVar4 = dVar29;
                                    dVar.b(iVar17, iVar18, iE8, 0.5f, iVar3, iVar19, i43, z18 ? 8 : 5);
                                }
                            } else {
                                dVar4 = dVar29;
                            }
                            dVar27 = dVar28.f4456g0 != 8 ? dVar28 : dVar27;
                            dVar28 = dVar4;
                        }
                    }
                } else {
                    t.c cVar29 = dVar20.Q[i6];
                    int i44 = i6 + 1;
                    t.c cVar30 = dVar15.Q[i44];
                    t.c cVar31 = cVar29.f4439f;
                    r.i iVar20 = cVar31 != null ? cVar31.f4442i : null;
                    t.c cVar32 = cVar30.f4439f;
                    r.i iVar21 = cVar32 != null ? cVar32.f4442i : null;
                    t.c cVar33 = dVar16.Q[i6];
                    if (dVar17 != null) {
                        cVar30 = dVar17.Q[i44];
                    }
                    if (iVar20 == null || iVar21 == null) {
                        dVar2 = dVar17;
                        i9 = i7;
                    } else {
                        dVar2 = dVar17;
                        i9 = i7;
                        dVar.b(cVar33.f4442i, iVar20, cVar33.e(), i4 == 0 ? dVar19.f4450d0 : dVar19.f4452e0, iVar21, cVar30.f4442i, cVar30.e(), 7);
                    }
                }
                i10 = i9;
                if (z5) {
                    cVarArr2 = dVar16.Q;
                    t.c cVar210 = cVarArr2[i6];
                    if (dVar2 == null) {
                        dVar5 = dVar16;
                    } else {
                        dVar5 = dVar2;
                    }
                    i12 = i6 + 1;
                    t.c[] cVarArr10 = dVar5.Q;
                    cVar3 = cVarArr10[i12];
                    cVar4 = cVar210.f4439f;
                    if (cVar4 != null) {
                        iVar4 = cVar4.f4442i;
                    } else {
                        iVar4 = null;
                    }
                    cVar5 = cVar3.f4439f;
                    if (cVar5 != null) {
                        iVar5 = cVar5.f4442i;
                    } else {
                        iVar5 = null;
                    }
                    if (dVar15 != dVar5) {
                        t.c cVar211 = dVar15.Q[i12].f4439f;
                        iVar5 = cVar211 != null ? cVar211.f4442i : null;
                    }
                    if (dVar16 == dVar5) {
                        cVar3 = cVarArr2[i12];
                    }
                    if (iVar4 == null) {
                    }
                } else {
                    cVarArr2 = dVar16.Q;
                    t.c cVar212 = cVarArr2[i6];
                    if (dVar2 == null) {
                        dVar5 = dVar16;
                    } else {
                        dVar5 = dVar2;
                    }
                    i12 = i6 + 1;
                    t.c[] cVarArr11 = dVar5.Q;
                    cVar3 = cVarArr11[i12];
                    cVar4 = cVar212.f4439f;
                    if (cVar4 != null) {
                        iVar4 = cVar4.f4442i;
                    } else {
                        iVar4 = null;
                    }
                    cVar5 = cVar3.f4439f;
                    if (cVar5 != null) {
                        iVar5 = cVar5.f4442i;
                    } else {
                        iVar5 = null;
                    }
                    if (dVar15 != dVar5) {
                        t.c cVar213 = dVar15.Q[i12].f4439f;
                        iVar5 = cVar213 != null ? cVar213.f4442i : null;
                    }
                    if (dVar16 == dVar5) {
                        cVar3 = cVarArr2[i12];
                    }
                    if (iVar4 == null) {
                    }
                }
            } else {
                i8 = i5;
                bVarArr2 = bVarArr;
                i10 = i7;
            }
            i15 = i10 + 1;
            i14 = 2;
            eVar2 = eVar;
            i5 = i8;
            bVarArr = bVarArr2;
        }
    }

    public static boolean b(d0.f[] fVarArr, d0.f[] fVarArr2) {
        if (fVarArr == null || fVarArr2 == null || fVarArr.length != fVarArr2.length) {
            return false;
        }
        for (int i4 = 0; i4 < fVarArr.length; i4++) {
            d0.f fVar = fVarArr[i4];
            char c4 = fVar.f1218a;
            d0.f fVar2 = fVarArr2[i4];
            if (c4 != fVar2.f1218a || fVar.f1219b.length != fVar2.f1219b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] c(float[] fArr, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i4, length);
        float[] fArr2 = new float[i4];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1 A[Catch: NumberFormatException -> 0x00af, TryCatch #0 {NumberFormatException -> 0x00af, blocks: (B:26:0x0059, B:29:0x006d, B:31:0x0073, B:35:0x007f, B:48:0x009b, B:50:0x00a1, B:56:0x00b6, B:57:0x00b9), top: B:71:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6 A[Catch: NumberFormatException -> 0x00af, TryCatch #0 {NumberFormatException -> 0x00af, blocks: (B:26:0x0059, B:29:0x006d, B:31:0x0073, B:35:0x007f, B:48:0x009b, B:50:0x00a1, B:56:0x00b6, B:57:0x00b9), top: B:71:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb A[SYNTHETIC] */
    public static d0.f[] d(String str) {
        String strTrim;
        int i4;
        float[] fArrC;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        int i6 = 0;
        int i7 = 1;
        while (i7 < str.length()) {
            while (i7 < str.length()) {
                char cCharAt = str.charAt(i7);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i6, i7).trim();
                        if (strTrim.length() <= 0) {
                            if (strTrim.charAt(i5) != 'z' || strTrim.charAt(i5) == 'Z') {
                                i4 = i5;
                                fArrC = new float[i4];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i8 = i5;
                                    int i9 = 1;
                                    while (i9 < length) {
                                        int i10 = i5;
                                        int i11 = i10;
                                        int i12 = i11;
                                        int i13 = i12;
                                        for (int i14 = i9; i14 < strTrim.length(); i14++) {
                                            char cCharAt2 = strTrim.charAt(i14);
                                            if (cCharAt2 == ' ') {
                                                i10 = 0;
                                                i12 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i10 = 0;
                                                        i12 = 1;
                                                        break;
                                                    case '-':
                                                        if (i14 == i9 || i10 != 0) {
                                                            i10 = 0;
                                                        } else {
                                                            i10 = 0;
                                                            i12 = 1;
                                                            i13 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i11 == 0) {
                                                            i10 = 0;
                                                            i11 = 1;
                                                        } else {
                                                            i10 = 0;
                                                            i12 = 1;
                                                            i13 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i10 = 0;
                                                        break;
                                                }
                                            } else {
                                                i10 = 1;
                                            }
                                            if (i12 != 0) {
                                                if (i9 < i14) {
                                                    fArr[i8] = Float.parseFloat(strTrim.substring(i9, i14));
                                                    i8++;
                                                }
                                                if (i13 != 0) {
                                                    i9 = i14;
                                                } else {
                                                    i9 = i14 + 1;
                                                }
                                                i5 = 0;
                                            }
                                        }
                                        if (i9 < i14) {
                                            fArr[i8] = Float.parseFloat(strTrim.substring(i9, i14));
                                            i8++;
                                        }
                                        if (i13 != 0) {
                                            i9 = i14;
                                        } else {
                                            i9 = i14 + 1;
                                        }
                                        i5 = 0;
                                    }
                                    fArrC = c(fArr, i8);
                                    i4 = 0;
                                } catch (NumberFormatException e4) {
                                    throw new RuntimeException("error in parsing \"" + strTrim + "\"", e4);
                                }
                            }
                            char cCharAt3 = strTrim.charAt(i4);
                            d0.f fVar = new d0.f();
                            fVar.f1218a = cCharAt3;
                            fVar.f1219b = fArrC;
                            arrayList.add(fVar);
                        }
                        i6 = i7;
                        i5 = 0;
                        i7++;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i7++;
            }
            strTrim = str.substring(i6, i7).trim();
            if (strTrim.length() <= 0) {
                if (strTrim.charAt(i5) != 'z') {
                    i4 = i5;
                    fArrC = new float[i4];
                } else {
                    i4 = i5;
                    fArrC = new float[i4];
                }
                char cCharAt4 = strTrim.charAt(i4);
                d0.f fVar2 = new d0.f();
                fVar2.f1218a = cCharAt4;
                fVar2.f1219b = fArrC;
                arrayList.add(fVar2);
            }
            i6 = i7;
            i5 = 0;
            i7++;
        }
        if (i7 - i6 == 1 && i6 < str.length()) {
            char cCharAt5 = str.charAt(i6);
            d0.f fVar3 = new d0.f();
            fVar3.f1218a = cCharAt5;
            fVar3.f1219b = new float[0];
            arrayList.add(fVar3);
        }
        return (d0.f[]) arrayList.toArray(new d0.f[arrayList.size()]);
    }

    public static Path e(String str) {
        Path path = new Path();
        d0.f[] fVarArrD = d(str);
        if (fVarArrD == null) {
            return null;
        }
        try {
            d0.f.b(fVarArrD, path);
            return path;
        } catch (RuntimeException e4) {
            throw new RuntimeException("Error in parsing " + str, e4);
        }
    }

    public static d0.f[] f(d0.f[] fVarArr) {
        if (fVarArr == null) {
            return null;
        }
        d0.f[] fVarArr2 = new d0.f[fVarArr.length];
        for (int i4 = 0; i4 < fVarArr.length; i4++) {
            d0.f fVar = fVarArr[i4];
            d0.f fVar2 = new d0.f();
            fVar2.f1218a = fVar.f1218a;
            float[] fArr = fVar.f1219b;
            fVar2.f1219b = c(fArr, fArr.length);
            fVarArr2[i4] = fVar2;
        }
        return fVarArr2;
    }

    public static void g(Object obj) {
        LongSparseArray longSparseArray;
        if (!f3407d) {
            try {
                f3406c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e4) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e4);
            }
            f3407d = true;
        }
        Class cls = f3406c;
        if (cls == null) {
            return;
        }
        if (!f3409f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f3408e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e5) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e5);
            }
            f3409f = true;
        }
        Field field = f3408e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e6) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e6);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            f.s0.a(longSparseArray);
        }
    }

    public static final String h(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final void i(v2.j jVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Throwable runtimeException;
        Iterator it = o3.c.f3926a.iterator();
        while (it.hasNext()) {
            try {
                ((l3.b) ((m) it.next())).d(jVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    e2.a.d(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            e2.a.d(th, new o3.d(jVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static c0.f j(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (xmlResourceParser.getName().equals("font-family")) {
            TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), z.a.f5028b);
            String string = typedArrayObtainAttributes.getString(0);
            String string2 = typedArrayObtainAttributes.getString(4);
            String string3 = typedArrayObtainAttributes.getString(5);
            int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
            int integer = typedArrayObtainAttributes.getInteger(2, 1);
            int integer2 = typedArrayObtainAttributes.getInteger(3, 500);
            String string4 = typedArrayObtainAttributes.getString(6);
            typedArrayObtainAttributes.recycle();
            if (string != null && string2 != null && string3 != null) {
                while (xmlResourceParser.next() != 3) {
                    t(xmlResourceParser);
                }
                return new c0.i(new k.r(string, string2, string3, l(resourceId, resources)), integer, integer2, string4);
            }
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), z.a.f5029c);
                        int i4 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z3 = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i5 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string5 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i6 = typedArrayObtainAttributes2.getInt(i5, 0);
                        int i7 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i7, 0);
                        String string6 = typedArrayObtainAttributes2.getString(i7);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            t(xmlResourceParser);
                        }
                        arrayList.add(new c0.h(i4, i6, resourceId2, string6, string5, z3));
                    } else {
                        t(xmlResourceParser);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return new c0.g((c0.h[]) arrayList.toArray(new c0.h[0]));
            }
        } else {
            t(xmlResourceParser);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void k(Context context, String str) {
        if (str.equals("")) {
            context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            return;
        }
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            try {
                try {
                    xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                    xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                    xmlSerializerNewSerializer.startTag(null, "locales");
                    xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                    xmlSerializerNewSerializer.endTag(null, "locales");
                    xmlSerializerNewSerializer.endDocument();
                    Log.d("AppLocalesStorageHelper", "Storing App Locales : app-locales: " + str + " persisted successfully.");
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (Throwable th) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e4) {
                Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales: ".concat(str), e4);
                if (fileOutputStreamOpenFileOutput != null) {
                    fileOutputStreamOpenFileOutput.close();
                }
            }
        } catch (FileNotFoundException unused3) {
            Log.w("AppLocalesStorageHelper", String.format("Storing App Locales : FileNotFoundException: Cannot open file %s for writing ", "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"));
        }
    }

    public static List l(int i4, Resources resources) {
        if (i4 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i4);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (c0.e.a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i5 = 0; i5 < typedArrayObtainTypedArray.length(); i5++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i5, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i4);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0045 A[EXC_TOP_SPLITTER, PHI: r2
  0x0045: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:25:0x004e, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static String m(Context context) {
        String attributeValue = "";
        try {
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                    int depth = xmlPullParserNewPullParser.getDepth();
                    while (true) {
                        int next = xmlPullParserNewPullParser.next();
                        if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                            if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException | XmlPullParserException unused2) {
                    Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                }
                if (attributeValue.isEmpty()) {
                    context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                } else {
                    Log.d("AppLocalesStorageHelper", "Reading app Locales : Locales read from file: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file , appLocales: ".concat(attributeValue));
                }
                return attributeValue;
            } catch (Throwable th) {
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused4) {
            Log.w("AppLocalesStorageHelper", "Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void n(Resources.Theme theme) {
        Method method;
        if (Build.VERSION.SDK_INT >= 29) {
            c0.p.a(theme);
            return;
        }
        synchronized (c0.o.f738a) {
            if (c0.o.f740c) {
                method = c0.o.f739b;
                if (method != null) {
                    method.invoke(theme, new Object[0]);
                }
            } else {
                try {
                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                    c0.o.f739b = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e4) {
                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e4);
                }
                c0.o.f740c = true;
                method = c0.o.f739b;
                if (method != null) {
                    try {
                        method.invoke(theme, new Object[0]);
                    } catch (IllegalAccessException | InvocationTargetException e5) {
                        Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e5);
                        c0.o.f739b = null;
                    }
                }
            }
            throw th;
        }
    }

    public static void o(Drawable drawable, int i4) {
        e0.b.g(drawable, i4);
    }

    public static void p(Drawable drawable, ColorStateList colorStateList) {
        e0.b.h(drawable, colorStateList);
    }

    public static void q(Drawable drawable, PorterDuff.Mode mode) {
        e0.b.i(drawable, mode);
    }

    public static void r(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            c4.a(view, charSequence);
            return;
        }
        e4 e4Var = e4.f2689k;
        if (e4Var != null && e4Var.f2691a == view) {
            e4.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new e4(view, charSequence);
            return;
        }
        e4 e4Var2 = e4.f2690l;
        if (e4Var2 != null && e4Var2.f2691a == view) {
            e4Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static final Object s(c1 c1Var, c3.p pVar) throws Throwable {
        Object fVar;
        Object objF;
        v2.h hVarH = c1Var.f3953f.d().h(v2.f.f4771c);
        s sVar = hVarH instanceof s ? (s) hVarH : null;
        if (sVar == null) {
            sVar = r.f3431a;
        }
        c1Var.D(false, true, new x(0, sVar.c(c1Var.f3367g, c1Var, c1Var.f3357e)));
        try {
            e2.a.h(pVar);
            fVar = pVar.e(c1Var, c1Var);
        } catch (Throwable th) {
            fVar = new f(th);
        }
        w2.a aVar = w2.a.f4952c;
        if (fVar == aVar || (objF = c1Var.F(fVar)) == f3415l) {
            return aVar;
        }
        if (objF instanceof f) {
            Throwable th2 = ((f) objF).f3377a;
            if (!(th2 instanceof b1) || ((b1) th2).f3363c != c1Var) {
                throw th2;
            }
            if (fVar instanceof f) {
                throw ((f) fVar).f3377a;
            }
        } else {
            fVar = y(objF);
        }
        return fVar;
    }

    public static void t(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i4 = 1;
        while (i4 > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i4++;
            } else if (next == 3) {
                i4--;
            }
        }
    }

    public static void u(c3.p pVar, a aVar, a aVar2) {
        try {
            o3.a.b(g2.j.W(g2.j.B(aVar, aVar2, pVar)), s2.g.f4412a, null);
        } catch (Throwable th) {
            aVar2.f(e2.a.s(th));
            throw th;
        }
    }

    public static final Object v(o3.q qVar, o3.q qVar2, c3.p pVar) throws Throwable {
        Object fVar;
        Object objF;
        try {
            e2.a.h(pVar);
            fVar = pVar.e(qVar2, qVar);
        } catch (Throwable th) {
            fVar = new f(th);
        }
        w2.a aVar = w2.a.f4952c;
        if (fVar == aVar || (objF = qVar.F(fVar)) == f3415l) {
            return aVar;
        }
        if (objF instanceof f) {
            throw ((f) objF).f3377a;
        }
        return y(objF);
    }

    public static final long w(String str, long j4, long j5, long j6) {
        String property;
        int i4 = o3.r.f3954a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j4;
        }
        Long lC0 = j3.k.C0(property);
        if (lC0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lC0.longValue();
        if (j5 <= jLongValue && jLongValue <= j6) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j5 + ".." + j6 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int x(String str, int i4, int i5, int i6, int i7) {
        if ((i7 & 4) != 0) {
            i5 = 1;
        }
        if ((i7 & 8) != 0) {
            i6 = Integer.MAX_VALUE;
        }
        return (int) w(str, i4, i5, i6);
    }

    public static final Object y(Object obj) {
        h0 h0Var;
        i0 i0Var = obj instanceof i0 ? (i0) obj : null;
        return (i0Var == null || (h0Var = i0Var.f3391a) == null) ? obj : h0Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object z(long j4, c3.p pVar, v2.e eVar) throws Throwable {
        d1 d1Var;
        d3.m mVar;
        if (eVar instanceof d1) {
            d1Var = (d1) eVar;
            int i4 = d1Var.f3374h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                d1Var.f3374h = i4 - Integer.MIN_VALUE;
            } else {
                d1Var = new d1(eVar);
            }
        } else {
            d1Var = new d1(eVar);
        }
        Object objS = d1Var.f3373g;
        w2.a aVar = w2.a.f4952c;
        int i5 = d1Var.f3374h;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = d1Var.f3372f;
            try {
                e2.a.m0(objS);
            } catch (b1 e4) {
                e = e4;
                if (e.f3363c == mVar.f1320c) {
                    return null;
                }
                throw e;
            }
        }
        e2.a.m0(objS);
        if (j4 <= 0) {
            return null;
        }
        d3.m mVar2 = new d3.m();
        try {
            d1Var.getClass();
            d1Var.f3372f = mVar2;
            d1Var.f3374h = 1;
            c1 c1Var = new c1(j4, d1Var);
            mVar2.f1320c = c1Var;
            objS = s(c1Var, pVar);
            return objS == aVar ? aVar : objS;
        } catch (b1 e5) {
            e = e5;
            mVar = mVar2;
            if (e.f3363c == mVar.f1320c) {
                return null;
            }
            throw e;
        }
    }
}
