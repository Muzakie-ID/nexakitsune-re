package v0;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Spannable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4698c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Spannable f4699d;

    public d0(Spannable spannable) {
        this.f4699d = spannable;
    }

    public final void a() {
        Spannable spannable = this.f4699d;
        if (!this.f4698c) {
            if ((Build.VERSION.SDK_INT < 28 ? new g2.e(14) : new c0(14)).i(spannable)) {
                this.f4699d = new SpannableString(spannable);
            }
        }
        this.f4698c = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i4) {
        return this.f4699d.charAt(i4);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return j$.util.stream.IntStream.Wrapper.convert(j$.util.stream.IntStream.VivifiedWrapper.convert(this.f4699d.chars()));
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return j$.util.stream.IntStream.Wrapper.convert(j$.util.stream.IntStream.VivifiedWrapper.convert(this.f4699d.codePoints()));
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f4699d.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f4699d.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f4699d.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i4, int i5, Class cls) {
        return this.f4699d.getSpans(i4, i5, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f4699d.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i4, int i5, Class cls) {
        return this.f4699d.nextSpanTransition(i4, i5, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f4699d.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i4, int i5, int i6) {
        a();
        this.f4699d.setSpan(obj, i4, i5, i6);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i4, int i5) {
        return this.f4699d.subSequence(i4, i5);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f4699d.toString();
    }

    public d0(CharSequence charSequence) {
        this.f4699d = new SpannableString(charSequence);
    }

    @Override // java.lang.CharSequence
    public final j$.util.stream.IntStream chars() {
        return j$.util.stream.IntStream.VivifiedWrapper.convert(this.f4699d.chars());
    }

    @Override // java.lang.CharSequence
    public final j$.util.stream.IntStream codePoints() {
        return j$.util.stream.IntStream.VivifiedWrapper.convert(this.f4699d.codePoints());
    }
}
