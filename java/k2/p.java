package k2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import k.i1;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f3298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f3300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f3301e;

    public p(r rVar, int i4, TextView textView, int i5, TextView textView2) {
        this.f3301e = rVar;
        this.f3297a = i4;
        this.f3298b = textView;
        this.f3299c = i5;
        this.f3300d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        i1 i1Var;
        int i4 = this.f3297a;
        r rVar = this.f3301e;
        rVar.f3316n = i4;
        rVar.f3314l = null;
        TextView textView = this.f3298b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f3299c == 1 && (i1Var = rVar.f3320r) != null) {
                i1Var.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f3300d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f3300d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}
