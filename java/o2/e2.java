package o2;

import android.content.Context;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class e2 extends f1.l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c3.l f3694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c3.p f3695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3698i;

    public e2(List list, t0 t0Var, u0 u0Var) {
        g2.j.q(list, "listParameter");
        this.f3693d = list;
        this.f3694e = t0Var;
        this.f3695f = u0Var;
        this.f3696g = -1;
        this.f3698i = 16L;
    }

    @Override // f1.l0
    public final int a() {
        return this.f3693d.size();
    }

    @Override // f1.l0
    public final void d(f1.l1 l1Var, final int i4) {
        int iA;
        final c2 c2Var = (c2) l1Var;
        final f2 f2Var = (f2) this.f3693d.get(i4);
        String str = f2Var.f3707b;
        TextView textView = c2Var.f3668u;
        textView.setText(str);
        EditText editText = c2Var.f3669v;
        if (editText.getTag() instanceof TextWatcher) {
            Object tag = editText.getTag();
            g2.j.o(tag, "null cannot be cast to non-null type android.text.TextWatcher");
            editText.removeTextChangedListener((TextWatcher) tag);
        }
        String str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f2Var.f3708c)}, 1));
        g2.j.p(str2, "format(...)");
        editText.setText(str2);
        d2 d2Var = new d2(f2Var, this);
        editText.addTextChangedListener(d2Var);
        editText.setTag(d2Var);
        boolean z3 = i4 == this.f3696g;
        int i5 = z3 ? R.drawable.bg_param_box_active : R.drawable.bg_param_box;
        View view = c2Var.f1711a;
        if (z3) {
            Context context = view.getContext();
            Object obj = b0.e.f632a;
            iA = b0.d.a(context, android.R.color.white);
        } else {
            Context context2 = view.getContext();
            Object obj2 = b0.e.f632a;
            iA = b0.d.a(context2, android.R.color.black);
        }
        textView.setBackgroundResource(i5);
        editText.setBackgroundResource(i5);
        textView.setTextColor(iA);
        editText.setTextColor(iA);
        view.setOnClickListener(new View.OnClickListener() { // from class: o2.z1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                e2 e2Var = this.f3916a;
                g2.j.q(e2Var, "this$0");
                c2 c2Var2 = c2Var;
                g2.j.q(c2Var2, "$holder");
                f2 f2Var2 = f2Var;
                g2.j.q(f2Var2, "$param");
                int i6 = e2Var.f3696g;
                e2Var.f3696g = i4;
                c2Var2.f1711a.post(new b2(e2Var, i6, 0));
                e2Var.f3694e.c(f2Var2);
            }
        });
        final d3.l lVar = new d3.l();
        final d3.l lVar2 = new d3.l();
        final d3.m mVar = new d3.m();
        mVar.f1320c = "";
        c2Var.f3670w.setOnTouchListener(new View.OnTouchListener() { // from class: o2.a2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                e2 e2Var = this.f3634a;
                g2.j.q(e2Var, "this$0");
                c2 c2Var2 = c2Var;
                g2.j.q(c2Var2, "$holder");
                f2 f2Var2 = f2Var;
                g2.j.q(f2Var2, "$param");
                d3.l lVar3 = lVar;
                g2.j.q(lVar3, "$nilaiAwalGeser");
                d3.l lVar4 = lVar2;
                g2.j.q(lVar4, "$startX");
                d3.m mVar2 = mVar;
                g2.j.q(mVar2, "$lastNilaiTampil");
                int action = motionEvent.getAction();
                int i6 = 1;
                EditText editText2 = c2Var2.f3669v;
                if (action == 0) {
                    int i7 = e2Var.f3696g;
                    int i8 = i4;
                    if (i7 != i8) {
                        e2Var.f3696g = i8;
                        c2Var2.f1711a.post(new b2(e2Var, i7, i6));
                        e2Var.f3694e.c(f2Var2);
                    }
                    lVar3.f1319c = f2Var2.f3708c;
                    lVar4.f1319c = motionEvent.getRawX();
                    mVar2.f1320c = editText2.getText().toString();
                    ViewParent parent = view2.getParent().getParent();
                    if (parent == null) {
                        return true;
                    }
                    parent.requestDisallowInterceptTouchEvent(true);
                    return true;
                }
                c3.p pVar = e2Var.f3695f;
                View view3 = c2Var2.f3671x;
                if (action != 1) {
                    if (action == 2) {
                        float rawX = motionEvent.getRawX() - lVar4.f1319c;
                        float f4 = (0.005f * rawX) + lVar3.f1319c;
                        f2Var2.f3708c = f4;
                        String str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f4)}, 1));
                        g2.j.p(str3, "format(...)");
                        if (!g2.j.d(str3, mVar2.f1320c)) {
                            editText2.setText(str3);
                            mVar2.f1320c = str3;
                        }
                        view3.setTranslationX(rawX % 30.0f);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - e2Var.f3697h <= e2Var.f3698i) {
                            return true;
                        }
                        pVar.e(f2Var2, Float.valueOf(f4));
                        e2Var.f3697h = jCurrentTimeMillis;
                        return true;
                    }
                    if (action != 3) {
                        return false;
                    }
                }
                ViewParent parent2 = view2.getParent().getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(false);
                }
                view3.setTranslationX(0.0f);
                String str4 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f2Var2.f3708c)}, 1));
                g2.j.p(str4, "format(...)");
                Float fA0 = j3.k.A0(str4);
                float fFloatValue = fA0 != null ? fA0.floatValue() : f2Var2.f3708c;
                editText2.setText(str4);
                f2Var2.f3708c = fFloatValue;
                pVar.e(f2Var2, Float.valueOf(fFloatValue));
                return true;
            }
        });
    }

    @Override // f1.l0
    public final f1.l1 e(RecyclerView recyclerView) {
        g2.j.q(recyclerView, "parent");
        View viewInflate = LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.item_parameter_efek, (ViewGroup) recyclerView, false);
        g2.j.n(viewInflate);
        return new c2(viewInflate);
    }

    public final f2 f() {
        int i4 = this.f3696g;
        if (i4 != -1) {
            return (f2) this.f3693d.get(i4);
        }
        return null;
    }
}
