package f;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.Constructor;
import k.i1;

/* JADX INFO: loaded from: classes.dex */
public class l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class[] f1479b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f1480c = {R.attr.onClick};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f1481d = {R.attr.accessibilityHeading};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f1482e = {R.attr.accessibilityPaneTitle};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f1483f = {R.attr.screenReaderFocusable};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f1484g = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p.k f1485h = new p.k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f1486a = new Object[2];

    public k.q a(Context context, AttributeSet attributeSet) {
        return new k.q(context, attributeSet);
    }

    public k.s b(Context context, AttributeSet attributeSet) {
        return new k.s(context, attributeSet, top.niunaijun.blackbox.R.attr.buttonStyle);
    }

    public k.t c(Context context, AttributeSet attributeSet) {
        return new k.t(context, attributeSet, top.niunaijun.blackbox.R.attr.checkboxStyle);
    }

    public k.i0 d(Context context, AttributeSet attributeSet) {
        return new k.i0(context, attributeSet);
    }

    public i1 e(Context context, AttributeSet attributeSet) {
        return new i1(context, attributeSet);
    }

    public final View f(String str, String str2, Context context) {
        String strConcat;
        p.k kVar = f1485h;
        Constructor constructor = (Constructor) kVar.getOrDefault(str, null);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f1479b);
            kVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f1486a);
    }

    public final void g(TextView textView, String str) {
        if (textView != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }
}
