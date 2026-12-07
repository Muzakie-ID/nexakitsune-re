package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import e.a;

/* JADX INFO: loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f186b;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1341t);
        this.f186b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f185a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
