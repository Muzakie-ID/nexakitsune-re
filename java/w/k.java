package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SparseIntArray f4901j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4910i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f4901j = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f4941f);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i4);
            switch (f4901j.get(index)) {
                case 1:
                    this.f4906e = typedArrayObtainStyledAttributes.getFloat(index, this.f4906e);
                    break;
                case 2:
                    this.f4904c = typedArrayObtainStyledAttributes.getInt(index, this.f4904c);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        String str = s.a.f4353a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                    this.f4902a = n.f(typedArrayObtainStyledAttributes, index, this.f4902a);
                    break;
                case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                    this.f4903b = typedArrayObtainStyledAttributes.getInteger(index, this.f4903b);
                    break;
                case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                    this.f4905d = typedArrayObtainStyledAttributes.getFloat(index, this.f4905d);
                    break;
                case 8:
                    this.f4908g = typedArrayObtainStyledAttributes.getInteger(index, this.f4908g);
                    break;
                case 9:
                    this.f4907f = typedArrayObtainStyledAttributes.getFloat(index, this.f4907f);
                    break;
                case JarConfig.MAX_CACHE_SIZE /* 10 */:
                    int i5 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i5 == 1) {
                        this.f4910i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    } else if (i5 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f4909h = string;
                        if (string.indexOf("/") > 0) {
                            this.f4910i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        }
                    } else {
                        typedArrayObtainStyledAttributes.getInteger(index, this.f4910i);
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
