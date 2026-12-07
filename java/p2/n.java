package p2;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import com.nexa_kitsune.amTcc.NativeInjectorEngine;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import k3.x0;
import o2.e1;
import org.json.JSONObject;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4101b;

    public /* synthetic */ n(AmProjectActivity amProjectActivity, int i4) {
        this.f4100a = i4;
        this.f4101b = amProjectActivity;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x025a  */
    /* JADX WARN: Code duplicated, block: B:113:0x02af  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:118:0x0324  */
    /* JADX WARN: Code duplicated, block: B:121:0x032f  */
    /* JADX WARN: Code duplicated, block: B:123:0x033b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0343  */
    /* JADX WARN: Code duplicated, block: B:127:0x0349  */
    /* JADX WARN: Code duplicated, block: B:128:0x034d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0371  */
    /* JADX WARN: Code duplicated, block: B:137:0x038a  */
    /* JADX WARN: Code duplicated, block: B:138:0x038e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0395  */
    /* JADX WARN: Code duplicated, block: B:142:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:144:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:145:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:170:0x0410  */
    /* JADX WARN: Code duplicated, block: B:267:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0297 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x029b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x0350 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x0382 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x0382 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0196  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ab A[Catch: Exception -> 0x01af, TryCatch #0 {Exception -> 0x01af, blocks: (B:62:0x019c, B:64:0x01ab, B:67:0x01b2, B:69:0x01bc, B:70:0x01be, B:72:0x01c1, B:73:0x01c8, B:75:0x01cc, B:80:0x01fd, B:95:0x0217, B:96:0x021a, B:97:0x021b, B:76:0x01e7, B:79:0x01fa, B:90:0x0210, B:91:0x0213, B:92:0x0214), top: B:240:0x019c, inners: #4, #11 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc A[Catch: Exception -> 0x01af, TryCatch #0 {Exception -> 0x01af, blocks: (B:62:0x019c, B:64:0x01ab, B:67:0x01b2, B:69:0x01bc, B:70:0x01be, B:72:0x01c1, B:73:0x01c8, B:75:0x01cc, B:80:0x01fd, B:95:0x0217, B:96:0x021a, B:97:0x021b, B:76:0x01e7, B:79:0x01fa, B:90:0x0210, B:91:0x0213, B:92:0x0214), top: B:240:0x019c, inners: #4, #11 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01c1 A[Catch: Exception -> 0x01af, TryCatch #0 {Exception -> 0x01af, blocks: (B:62:0x019c, B:64:0x01ab, B:67:0x01b2, B:69:0x01bc, B:70:0x01be, B:72:0x01c1, B:73:0x01c8, B:75:0x01cc, B:80:0x01fd, B:95:0x0217, B:96:0x021a, B:97:0x021b, B:76:0x01e7, B:79:0x01fa, B:90:0x0210, B:91:0x0213, B:92:0x0214), top: B:240:0x019c, inners: #4, #11 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c8 A[Catch: Exception -> 0x01af, TryCatch #0 {Exception -> 0x01af, blocks: (B:62:0x019c, B:64:0x01ab, B:67:0x01b2, B:69:0x01bc, B:70:0x01be, B:72:0x01c1, B:73:0x01c8, B:75:0x01cc, B:80:0x01fd, B:95:0x0217, B:96:0x021a, B:97:0x021b, B:76:0x01e7, B:79:0x01fa, B:90:0x0210, B:91:0x0213, B:92:0x0214), top: B:240:0x019c, inners: #4, #11 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01cc A[Catch: Exception -> 0x01af, TRY_LEAVE, TryCatch #0 {Exception -> 0x01af, blocks: (B:62:0x019c, B:64:0x01ab, B:67:0x01b2, B:69:0x01bc, B:70:0x01be, B:72:0x01c1, B:73:0x01c8, B:75:0x01cc, B:80:0x01fd, B:95:0x0217, B:96:0x021a, B:97:0x021b, B:76:0x01e7, B:79:0x01fa, B:90:0x0210, B:91:0x0213, B:92:0x0214), top: B:240:0x019c, inners: #4, #11 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x01c8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01cc, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.content.Context, com.nexa_kitsune.amTcc.AmProjectActivity, f.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.content.Context, com.nexa_kitsune.amTcc.AmProjectActivity, f.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v18, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r11v19, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.view.View, android.widget.ScrollView] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.ScrollView] */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r8v8, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r9v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Exception {
        Iterator it;
        ?? linearLayout;
        int i4;
        int i5;
        boolean z3;
        x0 x0VarH;
        InputStream inputStreamOpen;
        String str;
        SharedPreferences sharedPreferences;
        JSONObject jSONObject;
        String[] strArr;
        String strG;
        LinkedHashMap linkedHashMap;
        int length;
        int i6;
        boolean z4;
        boolean zProsesSuntikMagic;
        String str2;
        String strZ0;
        String strD0;
        JSONObject jSONObjectS;
        JSONObject jSONObject2;
        File file;
        String[] list;
        int i7;
        InputStream inputStreamOpen2;
        FileOutputStream fileOutputStream;
        String str3 = "substring(...)";
        switch (this.f4100a) {
            case 0:
                int i8 = AmProjectActivity.f1201c0;
                AmProjectActivity amProjectActivity = this.f4101b;
                g2.j.q(amProjectActivity, "this$0");
                amProjectActivity.finish();
                return;
            case 1:
                int i9 = AmProjectActivity.f1201c0;
                ?? r3 = this.f4101b;
                g2.j.q(r3, "this$0");
                float f4 = r3.getResources().getDisplayMetrics().density;
                final SharedPreferences sharedPreferences2 = r3.getSharedPreferences("NexaPrefs", 0);
                ?? linearLayout2 = new LinearLayout(r3);
                linearLayout2.setOrientation(1);
                int i10 = (int) (20 * f4);
                int i11 = (int) (12 * f4);
                linearLayout2.setPadding(i10, i10, i10, i11);
                linearLayout2.setBackground(r3.u(20.0f, r3.D(), r3.A()));
                TextView textView = new TextView(r3);
                textView.setText("Configuration");
                textView.setTextColor(r3.F());
                textView.setTextSize(17.0f);
                textView.setTypeface(textView.getTypeface(), 1);
                linearLayout2.addView(textView);
                TextView textView2 = new TextView(r3);
                textView2.setText("Changes are saved automatically.");
                textView2.setTextColor(r3.G());
                textView2.setTextSize(11.5f);
                int i12 = (int) (10 * f4);
                textView2.setPadding(0, (int) (2 * f4), 0, i12);
                linearLayout2.addView(textView2);
                ?? linearLayout3 = new LinearLayout(r3);
                linearLayout3.setOrientation(1);
                Iterator it2 = ((List) r3.W.a()).iterator();
                int i13 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        e2.a.l0();
                        throw null;
                    }
                    x xVar = (x) next;
                    if (i13 > 0) {
                        View view2 = new View(r3);
                        view2.setBackgroundColor(r3.A());
                        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
                        linearLayout3.addView(view2);
                    }
                    if (xVar instanceof w) {
                        final w wVar = (w) xVar;
                        g2.j.n(sharedPreferences2);
                        LinearLayout linearLayout4 = new LinearLayout(r3);
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        linearLayout4.setPadding(0, i11, 0, i11);
                        View viewW = r3.w(wVar, f4);
                        it = it2;
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                        layoutParams.setMarginEnd(i11);
                        viewW.setLayoutParams(layoutParams);
                        Switch r7 = new Switch(r3);
                        r7.setChecked(sharedPreferences2.getBoolean(wVar.f4147a, wVar.f4150d));
                        r7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: p2.s
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                                int i15 = AmProjectActivity.f1201c0;
                                SharedPreferences sharedPreferences3 = sharedPreferences2;
                                g2.j.q(sharedPreferences3, "$prefs");
                                w wVar2 = wVar;
                                g2.j.q(wVar2, "$item");
                                sharedPreferences3.edit().putBoolean(wVar2.f4147a, z5).apply();
                                wVar2.f4151e.c(Boolean.valueOf(z5));
                            }
                        });
                        linearLayout4.addView(viewW);
                        linearLayout4.addView(r7);
                        linearLayout = linearLayout4;
                    } else {
                        it = it2;
                        if (xVar instanceof v) {
                            v vVar = (v) xVar;
                            g2.j.n(sharedPreferences2);
                            ?? linearLayout5 = new LinearLayout(r3);
                            linearLayout5.setOrientation(1);
                            linearLayout5.setPadding(0, i11, 0, i11);
                            LinearLayout linearLayout6 = new LinearLayout(r3);
                            linearLayout6.setOrientation(0);
                            linearLayout6.setGravity(16);
                            View viewW2 = r3.w(vVar, f4);
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                            layoutParams2.setMarginEnd(i11);
                            viewW2.setLayoutParams(layoutParams2);
                            int iM = e2.a.m(sharedPreferences2.getInt(vVar.f4143a, vVar.f4146d), 0, 100);
                            TextView textView3 = new TextView(r3);
                            textView3.setText(iM + "%");
                            textView3.setTextColor(r3.z());
                            textView3.setTextSize(12.5f);
                            textView3.setTypeface(textView3.getTypeface(), 1);
                            textView3.setGravity(17);
                            textView3.setMinWidth((int) (54 * f4));
                            int i15 = (int) (6 * f4);
                            textView3.setPadding(i12, i15, i12, i15);
                            textView3.setBackground(r3.u(8.0f, r3.B(), r3.A()));
                            SeekBar seekBar = new SeekBar(r3);
                            seekBar.setMax(100);
                            seekBar.setProgress(iM);
                            seekBar.setProgressTintList(ColorStateList.valueOf(r3.z()));
                            seekBar.setThumbTintList(ColorStateList.valueOf(r3.z()));
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                            layoutParams3.topMargin = i15;
                            seekBar.setLayoutParams(layoutParams3);
                            seekBar.setOnSeekBarChangeListener(new z(textView3, sharedPreferences2, vVar));
                            textView3.setOnClickListener(new o2.a(seekBar, 5, vVar));
                            linearLayout6.addView(viewW2);
                            linearLayout6.addView(textView3);
                            linearLayout5.addView(linearLayout6);
                            linearLayout5.addView(seekBar);
                            linearLayout = linearLayout5;
                        } else {
                            i12 = i12;
                            i14 = i14;
                            if (!(xVar instanceof u)) {
                                throw new s2.f();
                            }
                            u uVar = (u) xVar;
                            g2.j.n(sharedPreferences2);
                            linearLayout = new LinearLayout(r3);
                            linearLayout.setOrientation(1);
                            linearLayout.setPadding(0, i11, 0, i11);
                            linearLayout.addView(r3.w(uVar, f4));
                            ?? linearLayout7 = new LinearLayout(r3);
                            linearLayout7.setOrientation(0);
                            linearLayout7.setGravity(16);
                            int i16 = (int) (8 * f4);
                            linearLayout7.setPadding(0, i16, 0, 0);
                            TextView textView4 = new TextView(r3);
                            textView4.setTextSize(12.0f);
                            textView4.setMaxLines(1);
                            textView4.setEllipsize(TextUtils.TruncateAt.END);
                            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                            layoutParams4.setMarginEnd(i16);
                            textView4.setLayoutParams(layoutParams4);
                            TextView textViewC = r0.c(r3, "Reset", r3.H());
                            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams5.setMarginEnd(i16);
                            textViewC.setLayoutParams(layoutParams5);
                            TextView textViewC2 = r0.c(r3, "Browse", r3.z());
                            AmProjectActivity.t(sharedPreferences2, uVar, r3, textView4, textViewC);
                            textViewC2.setOnClickListener(new r((AmProjectActivity) r3, uVar, sharedPreferences2, textView4, textViewC));
                            textViewC2.setOnLongClickListener(new q(r3, 1));
                            textViewC.setOnClickListener(new r(sharedPreferences2, uVar, (AmProjectActivity) r3, textView4, textViewC));
                            linearLayout7.addView(textView4);
                            linearLayout7.addView(textViewC);
                            linearLayout7.addView(textViewC2);
                            linearLayout.addView(linearLayout7);
                        }
                        linearLayout3.addView(linearLayout);
                        it2 = it;
                        i13 = i14;
                        i12 = i12;
                    }
                    linearLayout3.addView(linearLayout);
                    it2 = it;
                    i13 = i14;
                    i12 = i12;
                }
                ?? k0Var = new k0(r3);
                k0Var.setVerticalScrollBarEnabled(false);
                k0Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                k0Var.addView(linearLayout3);
                linearLayout2.addView(k0Var);
                TextView textView5 = new TextView(r3);
                textView5.setText("Done");
                textView5.setTextColor(r3.z());
                textView5.setTextSize(13.5f);
                textView5.setTypeface(textView5.getTypeface(), 1);
                textView5.setGravity(17);
                textView5.setPadding(0, i11, 0, (int) (6 * f4));
                linearLayout2.addView(textView5);
                Dialog dialogV = r3.v(linearLayout2);
                textView5.setOnClickListener(new e1(dialogV, 1));
                dialogV.show();
                return;
            case 2:
                int i17 = AmProjectActivity.f1201c0;
                ?? r4 = this.f4101b;
                g2.j.q(r4, "this$0");
                float f5 = r4.getResources().getDisplayMetrics().density;
                ?? linearLayout8 = new LinearLayout(r4);
                linearLayout8.setOrientation(1);
                int i18 = (int) (20 * f5);
                int i19 = (int) (12 * f5);
                linearLayout8.setPadding(i18, i18, i18, i19);
                linearLayout8.setBackground(r4.u(20.0f, r4.D(), r4.A()));
                TextView textView6 = new TextView(r4);
                textView6.setText("Select Draft");
                textView6.setTextColor(r4.F());
                textView6.setTextSize(17.0f);
                textView6.setTypeface(textView6.getTypeface(), 1);
                linearLayout8.addView(textView6);
                TextView textView7 = new TextView(r4);
                ArrayList arrayList = r4.C;
                textView7.setText(arrayList.isEmpty() ? "No valid drafts found." : arrayList.size() + " drafts available");
                textView7.setTextColor(r4.G());
                textView7.setTextSize(11.5f);
                int i20 = (int) (2 * f5);
                textView7.setPadding(0, i20, 0, i19);
                linearLayout8.addView(textView7);
                Dialog dialogV2 = r4.v(linearLayout8);
                ?? linearLayout9 = new LinearLayout(r4);
                linearLayout9.setOrientation(1);
                Iterator it3 = arrayList.iterator();
                int i21 = 0;
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    int i22 = i21 + 1;
                    if (i21 < 0) {
                        e2.a.l0();
                        throw null;
                    }
                    String strSubstring = (String) next2;
                    boolean z5 = i21 == r4.E;
                    Iterator it4 = it3;
                    if (strSubstring.length() >= 4) {
                        strSubstring = strSubstring.substring(0, 4);
                        g2.j.p(strSubstring, str3);
                    }
                    String upperCase = strSubstring.toUpperCase(Locale.ROOT);
                    g2.j.p(upperCase, "toUpperCase(...)");
                    ?? linearLayout10 = new LinearLayout(r4);
                    linearLayout10.setOrientation(0);
                    linearLayout10.setGravity(16);
                    int i23 = (int) (14 * f5);
                    linearLayout10.setPadding(i23, i19, i23, i19);
                    int i24 = i19;
                    linearLayout10.setBackground(r4.u(12.0f, z5 ? r4.B() : r4.D(), z5 ? r4.z() : r4.A()));
                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams6.setMargins(0, 0, 0, (int) (8 * f5));
                    linearLayout10.setLayoutParams(layoutParams6);
                    linearLayout10.setOnClickListener(new o2.i0(r4, i21, dialogV2, 1));
                    LinearLayout linearLayout11 = new LinearLayout(r4);
                    linearLayout11.setOrientation(1);
                    String str4 = str3;
                    linearLayout11.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                    TextView textView8 = new TextView(r4);
                    textView8.setText((CharSequence) r4.D.get(i21));
                    textView8.setTextColor(r4.F());
                    textView8.setTextSize(13.5f);
                    textView8.setTypeface(textView8.getTypeface(), 1);
                    textView8.setMaxLines(1);
                    textView8.setEllipsize(TextUtils.TruncateAt.END);
                    linearLayout11.addView(textView8);
                    TextView textView9 = new TextView(r4);
                    textView9.setText("ID: ".concat(upperCase));
                    textView9.setTextColor(r4.G());
                    textView9.setTextSize(11.0f);
                    textView9.setPadding(0, i20, 0, 0);
                    linearLayout11.addView(textView9);
                    linearLayout10.addView(linearLayout11);
                    if (z5) {
                        View view3 = new View(r4);
                        int i25 = (int) (10 * f5);
                        view3.setLayoutParams(new LinearLayout.LayoutParams(i25, i25));
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(1);
                        gradientDrawable.setColor(r4.z());
                        view3.setBackground(gradientDrawable);
                        linearLayout10.addView(view3);
                    }
                    linearLayout9.addView(linearLayout10);
                    it3 = it4;
                    i21 = i22;
                    i19 = i24;
                    str3 = str4;
                }
                ?? scrollView = new ScrollView(r4);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.addView(linearLayout9);
                int i26 = (int) (scrollView.getResources().getDisplayMetrics().heightPixels * 0.5f);
                if (arrayList.size() > 5) {
                    i5 = i26;
                    i4 = -1;
                } else {
                    i4 = -1;
                    i5 = -2;
                }
                scrollView.setLayoutParams(new LinearLayout.LayoutParams(i4, i5));
                linearLayout8.addView(scrollView);
                TextView textView10 = new TextView(r4);
                textView10.setText("Close");
                textView10.setTextColor(r4.z());
                textView10.setTextSize(13.5f);
                textView10.setTypeface(textView10.getTypeface(), 1);
                textView10.setGravity(17);
                textView10.setPadding(0, (int) (10 * f5), 0, (int) (6 * f5));
                textView10.setOnClickListener(new e1(dialogV2, 2));
                linearLayout8.addView(textView10);
                dialogV2.show();
                return;
            case 3:
                int i27 = AmProjectActivity.f1201c0;
                AmProjectActivity amProjectActivity2 = this.f4101b;
                g2.j.q(amProjectActivity2, "this$0");
                amProjectActivity2.finish();
                return;
            case 4:
                AmProjectActivity amProjectActivity3 = this.f4101b;
                int i28 = AmProjectActivity.f1201c0;
                g2.j.q(amProjectActivity3, "this$0");
                if (amProjectActivity3.f1203b0) {
                    amProjectActivity3.N(amProjectActivity3.H(), "WARN_204", "Export already running");
                    return;
                }
                amProjectActivity3.f1203b0 = true;
                int i29 = amProjectActivity3.E;
                if (amProjectActivity3.F.length() != 0 && i29 >= 0) {
                    ArrayList arrayList2 = amProjectActivity3.C;
                    if (i29 >= arrayList2.size()) {
                        amProjectActivity3.N(amProjectActivity3.H(), "WARN_201", "Incomplete configuration");
                        z3 = false;
                        Toast.makeText(amProjectActivity3, "Missing XML or target draft", 0).show();
                    } else {
                        amProjectActivity3.N(amProjectActivity3.H(), "SYS_BUSY", "Writing changes to project...");
                        String str5 = (String) arrayList2.get(i29);
                        String str6 = "/data/data/com.lemon.lvoverseas/files/newdrafts/" + str5 + "/" + str5 + ".json";
                        g2.j.q(str5, "draftFolderId");
                        try {
                            try {
                                inputStreamOpen = amProjectActivity3.getAssets().open("Vec_placeholder.png");
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        } catch (Exception unused) {
                            inputStreamOpen = amProjectActivity3.getAssets().open("vec_placeholder.png");
                        }
                        g2.j.n(inputStreamOpen);
                        File file2 = new File(amProjectActivity3.getCacheDir(), "Vec_placeholder.png");
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                            try {
                                g2.j.y(inputStreamOpen, fileOutputStream2, JarConfig.DEFAULT_BUFFER_SIZE);
                                e2.a.k(fileOutputStream2, null);
                                e2.a.k(inputStreamOpen, null);
                                String str7 = (g2.j.H(amProjectActivity3) + "/" + str5 + "/vec_assets") + "/Vec_placeholder.png";
                                String absolutePath = file2.getAbsolutePath();
                                g2.j.p(absolutePath, "getAbsolutePath(...)");
                                g2.j.x(absolutePath, str7, amProjectActivity3);
                                SharedPreferences sharedPreferences3 = amProjectActivity3.getSharedPreferences("NexaPrefs", 0);
                                g2.j.n(sharedPreferences3);
                                if (AmProjectActivity.s(sharedPreferences3, "media_trek_utama") != null) {
                                    str = "";
                                    try {
                                        file = new File(amProjectActivity3.getFilesDir(), "assets_wave_templates");
                                        if (!file.exists()) {
                                            file.mkdirs();
                                        }
                                        list = amProjectActivity3.getAssets().list("assets_wave_templates");
                                        if (list == null) {
                                            list = new String[0];
                                        }
                                        if (list.length == 0) {
                                            Log.w("WaveTemplateAssets", "assets/assets_wave_templates kosong atau tidak ada");
                                        } else {
                                            for (String str8 : list) {
                                                inputStreamOpen2 = amProjectActivity3.getAssets().open("assets_wave_templates/" + str8);
                                                try {
                                                    fileOutputStream = new FileOutputStream(new File(file, str8));
                                                    try {
                                                        g2.j.n(inputStreamOpen2);
                                                        g2.j.y(inputStreamOpen2, fileOutputStream, JarConfig.DEFAULT_BUFFER_SIZE);
                                                        e2.a.k(fileOutputStream, null);
                                                        e2.a.k(inputStreamOpen2, null);
                                                    } catch (Throwable th) {
                                                        try {
                                                            throw th;
                                                        } catch (Throwable th2) {
                                                            e2.a.k(fileOutputStream, th);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    try {
                                                        throw th3;
                                                    } catch (Throwable th4) {
                                                        e2.a.k(inputStreamOpen2, th3);
                                                        throw th4;
                                                    }
                                                }
                                            }
                                            String absolutePath2 = file.getAbsolutePath();
                                            g2.j.n(absolutePath2);
                                            str = absolutePath2;
                                        }
                                        while (true) {
                                            if (i6 < length) {
                                                str2 = amProjectActivity3.H[i6];
                                                if (str2.length() == 0) {
                                                    strZ0 = j3.m.Z0(str2, "|");
                                                    if (j3.m.U0(strZ0, strG)) {
                                                        continue;
                                                    } else {
                                                        strD0 = (String) linkedHashMap.get(strZ0);
                                                        if (strD0 == null) {
                                                            strD0 = g2.j.D0(str5, strZ0, amProjectActivity3);
                                                            if (strD0 != null) {
                                                                linkedHashMap.put(strZ0, strD0);
                                                            } else {
                                                                strD0 = null;
                                                            }
                                                        }
                                                        if (strD0 == null) {
                                                            amProjectActivity3.N(amProjectActivity3.C(), "ERR_1006", "Failed to copy preset media: ".concat(j3.m.Y0(strZ0)));
                                                            Toast.makeText(amProjectActivity3, "Error 1006: Gagal menyalin media preset", 0).show();
                                                        } else {
                                                            String strSubstring2 = str2.substring(strZ0.length());
                                                            g2.j.p(strSubstring2, "substring(...)");
                                                            strArr[i6] = strD0.concat(strSubstring2);
                                                        }
                                                    }
                                                }
                                                i6++;
                                            } else {
                                                if (amProjectActivity3.H.length == 0) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (!z4) {
                                                    zProsesSuntikMagic = NativeInjectorEngine.f1208a.prosesSuntikMagicDenganFoto(amProjectActivity3.F, str6, strArr, amProjectActivity3.G);
                                                } else {
                                                    zProsesSuntikMagic = NativeInjectorEngine.f1208a.prosesSuntikMagic(amProjectActivity3.F, str6, amProjectActivity3.G);
                                                }
                                                if (zProsesSuntikMagic) {
                                                    x0VarH = e2.a.H(g2.j.P(amProjectActivity3), k3.v.f3438b, new c0(amProjectActivity3, str5, null), 2);
                                                    z3 = false;
                                                } else {
                                                    amProjectActivity3.N(amProjectActivity3.C(), "ERR_1004", "Engine write operation failed");
                                                    Toast.makeText(amProjectActivity3, "Error 1004: Gagal memproses", 0).show();
                                                }
                                            }
                                            z3 = false;
                                        }
                                    } catch (Exception e5) {
                                        Log.e("WaveTemplateAssets", "Gagal menyalin template: " + e5.getMessage());
                                    }
                                    NativeInjectorEngine nativeInjectorEngine = NativeInjectorEngine.f1208a;
                                    nativeInjectorEngine.setWaveTemplateDir(str);
                                    sharedPreferences = amProjectActivity3.getSharedPreferences("NexaPrefs", 0);
                                    jSONObject = new JSONObject();
                                    for (x xVar2 : (List) amProjectActivity3.W.a()) {
                                        if (xVar2 instanceof w) {
                                            jSONObject.put(xVar2.c(), sharedPreferences.getBoolean(xVar2.c(), ((w) xVar2).f4150d));
                                        } else if (xVar2 instanceof v) {
                                            jSONObject.put(xVar2.c(), e2.a.m(sharedPreferences.getInt(xVar2.c(), ((v) xVar2).f4146d), 0, 100));
                                        } else if (xVar2 instanceof u) {
                                            g2.j.n(sharedPreferences);
                                            jSONObjectS = AmProjectActivity.s(sharedPreferences, xVar2.c());
                                            jSONObject2 = new JSONObject();
                                            if (jSONObjectS != null) {
                                                jSONObject2.put("aktif", true);
                                                jSONObject2.put("isVideo", jSONObjectS.optBoolean("isVideo", false));
                                                jSONObject2.put("path", jSONObjectS.optString("path"));
                                                jSONObject2.put("w", jSONObjectS.optInt("w", 0));
                                                jSONObject2.put("h", jSONObjectS.optInt("h", 0));
                                                jSONObject2.put("durUs", jSONObjectS.optLong("durUs", 0L));
                                            } else {
                                                jSONObject2.put("aktif", false);
                                            }
                                            jSONObject.put(xVar2.c(), jSONObject2);
                                        }
                                    }
                                    String string = jSONObject.toString();
                                    g2.j.p(string, "toString(...)");
                                    nativeInjectorEngine.setKonfigurasiJson(string);
                                    String[] strArr2 = amProjectActivity3.H;
                                    Object[] objArrCopyOf = Arrays.copyOf(strArr2, strArr2.length);
                                    g2.j.p(objArrCopyOf, "copyOf(...)");
                                    strArr = (String[]) objArrCopyOf;
                                    strG = androidx.lifecycle.x.g(q0.u(amProjectActivity3).getAbsolutePath(), File.separator);
                                    linkedHashMap = new LinkedHashMap();
                                    length = amProjectActivity3.H.length;
                                    i6 = 0;
                                } else {
                                    File file3 = new File(amProjectActivity3.getCacheDir(), "mentahan.mp4");
                                    try {
                                        try {
                                            InputStream inputStreamOpen3 = amProjectActivity3.getAssets().open("mentahan.mp4");
                                            try {
                                                FileOutputStream fileOutputStream3 = new FileOutputStream(file3);
                                                try {
                                                    g2.j.n(inputStreamOpen3);
                                                    g2.j.y(inputStreamOpen3, fileOutputStream3, JarConfig.DEFAULT_BUFFER_SIZE);
                                                    e2.a.k(fileOutputStream3, null);
                                                    e2.a.k(inputStreamOpen3, null);
                                                    String str9 = g2.j.H(amProjectActivity3) + "/" + str5 + "/vec_assets/mentahan.mp4";
                                                    String absolutePath3 = file3.getAbsolutePath();
                                                    g2.j.p(absolutePath3, "getAbsolutePath(...)");
                                                    boolean zX = g2.j.x(absolutePath3, str9, amProjectActivity3);
                                                    file3.delete();
                                                    if (zX) {
                                                        str = "";
                                                        file = new File(amProjectActivity3.getFilesDir(), "assets_wave_templates");
                                                        if (!file.exists()) {
                                                            file.mkdirs();
                                                        }
                                                        list = amProjectActivity3.getAssets().list("assets_wave_templates");
                                                        if (list == null) {
                                                            list = new String[0];
                                                        }
                                                        if (list.length == 0) {
                                                            Log.w("WaveTemplateAssets", "assets/assets_wave_templates kosong atau tidak ada");
                                                        } else {
                                                            while (i7 < r10) {
                                                                inputStreamOpen2 = amProjectActivity3.getAssets().open("assets_wave_templates/" + str8);
                                                                fileOutputStream = new FileOutputStream(new File(file, str8));
                                                                g2.j.n(inputStreamOpen2);
                                                                g2.j.y(inputStreamOpen2, fileOutputStream, JarConfig.DEFAULT_BUFFER_SIZE);
                                                                e2.a.k(fileOutputStream, null);
                                                                e2.a.k(inputStreamOpen2, null);
                                                            }
                                                            String absolutePath4 = file.getAbsolutePath();
                                                            g2.j.n(absolutePath4);
                                                            str = absolutePath4;
                                                        }
                                                        NativeInjectorEngine nativeInjectorEngine2 = NativeInjectorEngine.f1208a;
                                                        nativeInjectorEngine2.setWaveTemplateDir(str);
                                                        sharedPreferences = amProjectActivity3.getSharedPreferences("NexaPrefs", 0);
                                                        jSONObject = new JSONObject();
                                                        while (r6.hasNext()) {
                                                            if (xVar2 instanceof w) {
                                                                jSONObject.put(xVar2.c(), sharedPreferences.getBoolean(xVar2.c(), ((w) xVar2).f4150d));
                                                            } else if (xVar2 instanceof v) {
                                                                jSONObject.put(xVar2.c(), e2.a.m(sharedPreferences.getInt(xVar2.c(), ((v) xVar2).f4146d), 0, 100));
                                                            } else if (xVar2 instanceof u) {
                                                                g2.j.n(sharedPreferences);
                                                                jSONObjectS = AmProjectActivity.s(sharedPreferences, xVar2.c());
                                                                jSONObject2 = new JSONObject();
                                                                if (jSONObjectS != null) {
                                                                    jSONObject2.put("aktif", true);
                                                                    jSONObject2.put("isVideo", jSONObjectS.optBoolean("isVideo", false));
                                                                    jSONObject2.put("path", jSONObjectS.optString("path"));
                                                                    jSONObject2.put("w", jSONObjectS.optInt("w", 0));
                                                                    jSONObject2.put("h", jSONObjectS.optInt("h", 0));
                                                                    jSONObject2.put("durUs", jSONObjectS.optLong("durUs", 0L));
                                                                } else {
                                                                    jSONObject2.put("aktif", false);
                                                                }
                                                                jSONObject.put(xVar2.c(), jSONObject2);
                                                            }
                                                        }
                                                        String string2 = jSONObject.toString();
                                                        g2.j.p(string2, "toString(...)");
                                                        nativeInjectorEngine2.setKonfigurasiJson(string2);
                                                        String[] strArr3 = amProjectActivity3.H;
                                                        Object[] objArrCopyOf2 = Arrays.copyOf(strArr3, strArr3.length);
                                                        g2.j.p(objArrCopyOf2, "copyOf(...)");
                                                        strArr = (String[]) objArrCopyOf2;
                                                        strG = androidx.lifecycle.x.g(q0.u(amProjectActivity3).getAbsolutePath(), File.separator);
                                                        linkedHashMap = new LinkedHashMap();
                                                        length = amProjectActivity3.H.length;
                                                        i6 = 0;
                                                        while (true) {
                                                            if (i6 < length) {
                                                                str2 = amProjectActivity3.H[i6];
                                                                if (str2.length() == 0) {
                                                                    strZ0 = j3.m.Z0(str2, "|");
                                                                    if (j3.m.U0(strZ0, strG)) {
                                                                        strD0 = (String) linkedHashMap.get(strZ0);
                                                                        if (strD0 == null) {
                                                                            strD0 = g2.j.D0(str5, strZ0, amProjectActivity3);
                                                                            if (strD0 != null) {
                                                                                linkedHashMap.put(strZ0, strD0);
                                                                            } else {
                                                                                strD0 = null;
                                                                            }
                                                                        }
                                                                        if (strD0 == null) {
                                                                            amProjectActivity3.N(amProjectActivity3.C(), "ERR_1006", "Failed to copy preset media: ".concat(j3.m.Y0(strZ0)));
                                                                            Toast.makeText(amProjectActivity3, "Error 1006: Gagal menyalin media preset", 0).show();
                                                                        } else {
                                                                            String strSubstring3 = str2.substring(strZ0.length());
                                                                            g2.j.p(strSubstring3, "substring(...)");
                                                                            strArr[i6] = strD0.concat(strSubstring3);
                                                                        }
                                                                    } else {
                                                                        continue;
                                                                    }
                                                                }
                                                                i6++;
                                                            } else {
                                                                if (amProjectActivity3.H.length == 0) {
                                                                    z4 = true;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                if (!z4) {
                                                                    zProsesSuntikMagic = NativeInjectorEngine.f1208a.prosesSuntikMagicDenganFoto(amProjectActivity3.F, str6, strArr, amProjectActivity3.G);
                                                                } else {
                                                                    zProsesSuntikMagic = NativeInjectorEngine.f1208a.prosesSuntikMagic(amProjectActivity3.F, str6, amProjectActivity3.G);
                                                                }
                                                                if (zProsesSuntikMagic) {
                                                                    x0VarH = e2.a.H(g2.j.P(amProjectActivity3), k3.v.f3438b, new c0(amProjectActivity3, str5, null), 2);
                                                                    z3 = false;
                                                                } else {
                                                                    amProjectActivity3.N(amProjectActivity3.C(), "ERR_1004", "Engine write operation failed");
                                                                    Toast.makeText(amProjectActivity3, "Error 1004: Gagal memproses", 0).show();
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        amProjectActivity3.N(amProjectActivity3.C(), "ERR_1005", "Failed to copy mentahan.mp4 from assets");
                                                        Toast.makeText(amProjectActivity3, "Error 1005: mentahan.mp4 not found in assets", 0).show();
                                                    }
                                                    z3 = false;
                                                } catch (Throwable th5) {
                                                    try {
                                                        throw th5;
                                                    } catch (Throwable th6) {
                                                        e2.a.k(fileOutputStream3, th5);
                                                        throw th6;
                                                    }
                                                }
                                            } catch (Throwable th7) {
                                                try {
                                                    throw th7;
                                                } catch (Throwable th8) {
                                                    e2.a.k(inputStreamOpen3, th7);
                                                    throw th8;
                                                }
                                            }
                                        } catch (Exception e6) {
                                            e6.printStackTrace();
                                            file3.delete();
                                        }
                                    } catch (Throwable th9) {
                                        file3.delete();
                                        throw th9;
                                    }
                                }
                            } catch (Throwable th10) {
                                try {
                                    throw th10;
                                } catch (Throwable th11) {
                                    e2.a.k(fileOutputStream2, th10);
                                    throw th11;
                                }
                            }
                        } catch (Throwable th12) {
                            try {
                                throw th12;
                            } catch (Throwable th13) {
                                e2.a.k(inputStreamOpen, th12);
                                throw th13;
                            }
                        }
                    }
                    x0VarH = null;
                } else {
                    amProjectActivity3.N(amProjectActivity3.H(), "WARN_201", "Incomplete configuration");
                    z3 = false;
                    Toast.makeText(amProjectActivity3, "Missing XML or target draft", 0).show();
                    x0VarH = null;
                }
                if (x0VarH == null) {
                    amProjectActivity3.f1203b0 = z3;
                    return;
                } else {
                    x0VarH.D(z3, true, new a0(amProjectActivity3, 1));
                    return;
                }
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                int i30 = AmProjectActivity.f1201c0;
                AmProjectActivity amProjectActivity4 = this.f4101b;
                g2.j.q(amProjectActivity4, "this$0");
                m mVar = q0.f4124a;
                String str10 = amProjectActivity4.f1204w;
                if (str10 == null) {
                    g2.j.K0("projectId");
                    throw null;
                }
                q0.j(amProjectActivity4, str10);
                amProjectActivity4.N(amProjectActivity4.z(), "SND_RESET", "Sound back to preset");
                amProjectActivity4.M();
                return;
            default:
                int i31 = AmProjectActivity.f1201c0;
                AmProjectActivity amProjectActivity5 = this.f4101b;
                g2.j.q(amProjectActivity5, "this$0");
                amProjectActivity5.Z.a("*/*");
                return;
        }
    }
}
