package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import k.c0;
import k0.w0;
import o1.a;
import top.niunaijun.blackbox.utils.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public class CheckableImageButton extends c0 implements Checkable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f950g = {R.attr.state_checked};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f953f;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, top.niunaijun.blackbox.R.attr.imageButtonStyle);
        this.f952e = true;
        this.f953f = true;
        w0.l(this, new a(3, this));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f951d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        return this.f951d ? View.mergeDrawableStates(super.onCreateDrawableState(i4 + 1), f950g) : super.onCreateDrawableState(i4);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a2.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a2.a aVar = (a2.a) parcelable;
        super.onRestoreInstanceState(aVar.f4315c);
        setChecked(aVar.f116e);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        a2.a aVar = new a2.a(super.onSaveInstanceState());
        aVar.f116e = this.f951d;
        return aVar;
    }

    public void setCheckable(boolean z3) {
        if (this.f952e != z3) {
            this.f952e = z3;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z3) {
        if (!this.f952e || this.f951d == z3) {
            return;
        }
        this.f951d = z3;
        refreshDrawableState();
        sendAccessibilityEvent(FileUtils.FileMode.MODE_ISUID);
    }

    public void setPressable(boolean z3) {
        this.f953f = z3;
    }

    @Override // android.view.View
    public void setPressed(boolean z3) {
        if (this.f953f) {
            super.setPressed(z3);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f951d);
    }
}
