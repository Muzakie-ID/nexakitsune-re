package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4777a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4783g;

    public b(b bVar, Object obj) {
        bVar.getClass();
        this.f4778b = bVar.f4778b;
        b(obj);
    }

    public static void a(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), r.f4939d);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        int i4 = 0;
        boolean z3 = false;
        Object objValueOf = null;
        for (int i5 = 0; i5 < indexCount; i5++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i5);
            int i6 = 1;
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z3 = true;
            } else if (index == 1) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i4 = 6;
            } else {
                int i7 = 3;
                if (index == 3) {
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else {
                    i7 = 4;
                    if (index == 2) {
                        objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                    } else {
                        if (index == 7) {
                            objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                        } else if (index == 4) {
                            objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                        } else {
                            i7 = 5;
                            if (index == 5) {
                                objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                                i4 = 2;
                            } else {
                                if (index == 6) {
                                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                                } else if (index == 9) {
                                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                                } else {
                                    i6 = 8;
                                    if (index == 8) {
                                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                        if (resourceId == -1) {
                                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                                        }
                                        objValueOf = Integer.valueOf(resourceId);
                                    }
                                }
                                i4 = i6;
                            }
                        }
                        i4 = 7;
                    }
                }
                i4 = i7;
            }
        }
        if (string != null && objValueOf != null) {
            b bVar = new b();
            bVar.f4778b = i4;
            bVar.f4777a = z3;
            bVar.b(objValueOf);
            map.put(string, bVar);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void b(Object obj) {
        switch (r.h.a(this.f4778b)) {
            case 0:
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                this.f4779c = ((Integer) obj).intValue();
                break;
            case 1:
                this.f4780d = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f4783g = ((Integer) obj).intValue();
                break;
            case 4:
                this.f4781e = (String) obj;
                break;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                this.f4782f = ((Boolean) obj).booleanValue();
                break;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                this.f4780d = ((Float) obj).floatValue();
                break;
        }
    }
}
