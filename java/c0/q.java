package c0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f741a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f742b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f743c = new Object();

    public static void a(m mVar, int i4, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f743c) {
            try {
                WeakHashMap weakHashMap = f742b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(mVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(mVar, sparseArray);
                }
                sparseArray.append(i4, new l(colorStateList, mVar.f733a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface b(Context context, int i4) {
        if (context.isRestricted()) {
            return null;
        }
        return c(context, i4, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    public static Typeface c(Context context, int i4, TypedValue typedValue, int i5, g2.j jVar, boolean z3, boolean z4) {
        Resources resources = context.getResources();
        resources.getValue(i4, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i4) + "\" (" + Integer.toHexString(i4) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i6 = typedValue.assetCookie;
            p.f fVar = d0.g.f1221b;
            Typeface typefaceT = (Typeface) fVar.a(d0.g.b(resources, i4, string, i6, i5));
            if (typefaceT != null) {
                if (jVar != null) {
                    jVar.i(typefaceT);
                }
            } else if (!z4) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        f fVarJ = k3.p.j(resources.getXml(i4), resources);
                        if (fVarJ == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (jVar != null) {
                                jVar.g(-3);
                            }
                        } else {
                            typefaceA = d0.g.a(context, fVarJ, resources, i4, string, typedValue.assetCookie, i5, jVar, z3);
                        }
                    } else {
                        int i7 = typedValue.assetCookie;
                        typefaceT = d0.g.f1220a.t(context, resources, i4, string, i5);
                        if (typefaceT != null) {
                            fVar.b(d0.g.b(resources, i4, string, i7, i5), typefaceT);
                        }
                        if (jVar != null) {
                            if (typefaceT != null) {
                                jVar.i(typefaceT);
                            } else {
                                jVar.g(-3);
                            }
                        }
                    }
                } catch (IOException e4) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e4);
                    if (jVar != null) {
                        jVar.g(-3);
                    }
                } catch (XmlPullParserException e5) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e5);
                    if (jVar != null) {
                        jVar.g(-3);
                    }
                }
            }
            typefaceA = typefaceT;
        } else if (jVar != null) {
            jVar.g(-3);
        }
        if (typefaceA != null || jVar != null || z4) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i4) + " could not be retrieved.");
    }
}
