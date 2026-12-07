package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SparseIntArray f4915n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4927l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4928m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f4915n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f4944i);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i4);
            switch (f4915n.get(index)) {
                case 1:
                    this.f4916a = typedArrayObtainStyledAttributes.getFloat(index, this.f4916a);
                    break;
                case 2:
                    this.f4917b = typedArrayObtainStyledAttributes.getFloat(index, this.f4917b);
                    break;
                case 3:
                    this.f4918c = typedArrayObtainStyledAttributes.getFloat(index, this.f4918c);
                    break;
                case 4:
                    this.f4919d = typedArrayObtainStyledAttributes.getFloat(index, this.f4919d);
                    break;
                case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                    this.f4920e = typedArrayObtainStyledAttributes.getFloat(index, this.f4920e);
                    break;
                case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                    this.f4921f = typedArrayObtainStyledAttributes.getDimension(index, this.f4921f);
                    break;
                case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                    this.f4922g = typedArrayObtainStyledAttributes.getDimension(index, this.f4922g);
                    break;
                case 8:
                    this.f4924i = typedArrayObtainStyledAttributes.getDimension(index, this.f4924i);
                    break;
                case 9:
                    this.f4925j = typedArrayObtainStyledAttributes.getDimension(index, this.f4925j);
                    break;
                case JarConfig.MAX_CACHE_SIZE /* 10 */:
                    this.f4926k = typedArrayObtainStyledAttributes.getDimension(index, this.f4926k);
                    break;
                case 11:
                    this.f4927l = true;
                    this.f4928m = typedArrayObtainStyledAttributes.getDimension(index, this.f4928m);
                    break;
                case 12:
                    this.f4923h = n.f(typedArrayObtainStyledAttributes, index, this.f4923h);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
