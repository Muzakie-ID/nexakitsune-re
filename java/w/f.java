package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4838e;

    public f(Context context, XmlResourceParser xmlResourceParser) {
        this.f4834a = Float.NaN;
        this.f4835b = Float.NaN;
        this.f4836c = Float.NaN;
        this.f4837d = Float.NaN;
        this.f4838e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), r.f4945j);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i4);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f4838e);
                this.f4838e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new n().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f4837d = typedArrayObtainStyledAttributes.getDimension(index, this.f4837d);
            } else if (index == 2) {
                this.f4835b = typedArrayObtainStyledAttributes.getDimension(index, this.f4835b);
            } else if (index == 3) {
                this.f4836c = typedArrayObtainStyledAttributes.getDimension(index, this.f4836c);
            } else if (index == 4) {
                this.f4834a = typedArrayObtainStyledAttributes.getDimension(index, this.f4834a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
