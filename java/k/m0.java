package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends h0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeekBar f2807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f2808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f2809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f2810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2812i;

    public m0(SeekBar seekBar) {
        super(seekBar);
        this.f2809f = null;
        this.f2810g = null;
        this.f2811h = false;
        this.f2812i = false;
        this.f2807d = seekBar;
    }

    @Override // k.h0
    public final void a(AttributeSet attributeSet, int i4) {
        super.a(attributeSet, R.attr.seekBarStyle);
        SeekBar seekBar = this.f2807d;
        Context context = seekBar.getContext();
        int[] iArr = e.a.f1328g;
        f.c cVarW = f.c.w(context, attributeSet, iArr, R.attr.seekBarStyle);
        k0.w0.k(seekBar, seekBar.getContext(), iArr, attributeSet, (TypedArray) cVarW.f1371c, R.attr.seekBarStyle);
        Drawable drawableN = cVarW.n(0);
        if (drawableN != null) {
            seekBar.setThumb(drawableN);
        }
        Drawable drawableM = cVarW.m(1);
        Drawable drawable = this.f2808e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f2808e = drawableM;
        if (drawableM != null) {
            drawableM.setCallback(seekBar);
            e0.c.b(drawableM, k0.g0.d(seekBar));
            if (drawableM.isStateful()) {
                drawableM.setState(seekBar.getDrawableState());
            }
            c();
        }
        seekBar.invalidate();
        if (cVarW.u(3)) {
            this.f2810g = u1.b(cVarW.p(3, -1), this.f2810g);
            this.f2812i = true;
        }
        if (cVarW.u(2)) {
            this.f2809f = cVarW.j(2);
            this.f2811h = true;
        }
        cVarW.x();
        c();
    }

    public final void c() {
        Drawable drawable = this.f2808e;
        if (drawable != null) {
            if (this.f2811h || this.f2812i) {
                Drawable drawableMutate = drawable.mutate();
                this.f2808e = drawableMutate;
                if (this.f2811h) {
                    e0.b.h(drawableMutate, this.f2809f);
                }
                if (this.f2812i) {
                    e0.b.i(this.f2808e, this.f2810g);
                }
                if (this.f2808e.isStateful()) {
                    this.f2808e.setState(this.f2807d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.f2808e != null) {
            SeekBar seekBar = this.f2807d;
            int max = seekBar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f2808e.getIntrinsicWidth();
                int intrinsicHeight = this.f2808e.getIntrinsicHeight();
                int i4 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i5 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f2808e.setBounds(-i4, -i5, i4, i5);
                float width = ((seekBar.getWidth() - seekBar.getPaddingLeft()) - seekBar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(seekBar.getPaddingLeft(), seekBar.getHeight() / 2);
                for (int i6 = 0; i6 <= max; i6++) {
                    this.f2808e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
