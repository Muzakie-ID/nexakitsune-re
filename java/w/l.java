package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4914d;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f4942g);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i4);
            if (index == 1) {
                this.f4913c = typedArrayObtainStyledAttributes.getFloat(index, this.f4913c);
            } else if (index == 0) {
                int i5 = typedArrayObtainStyledAttributes.getInt(index, this.f4911a);
                this.f4911a = i5;
                this.f4911a = n.f4929d[i5];
            } else if (index == 4) {
                this.f4912b = typedArrayObtainStyledAttributes.getInt(index, this.f4912b);
            } else if (index == 3) {
                this.f4914d = typedArrayObtainStyledAttributes.getFloat(index, this.f4914d);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
