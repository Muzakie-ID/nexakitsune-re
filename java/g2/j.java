package g2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.ActionMode;
import android.view.InflateException;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.TextView;
import androidx.lifecycle.x;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import f.o0;
import f1.g0;
import f1.h1;
import f1.u0;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipInputStream;
import k0.e1;
import k0.i0;
import k0.v0;
import k0.w0;
import k3.f1;
import k3.g1;
import k3.k0;
import k3.n0;
import k3.r0;
import k3.y0;
import org.xmlpull.v1.XmlPullParserException;
import top.niunaijun.blackbox.R;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;
import top.niunaijun.blackbox.utils.ShellUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f2062a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f2063b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f2064c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Field f2065d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f2066e = "";

    public static Animator A(Context context, Resources resources, Resources.Theme theme, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i4) throws XmlPullParserException, IOException {
        PropertyValuesHolder[] propertyValuesHolderArr;
        AttributeSet attributeSet2;
        int i5;
        String str;
        int i6;
        int i7;
        int i8;
        PropertyValuesHolder propertyValuesHolderQ;
        int size;
        int i9;
        int i10;
        Keyframe keyframeOfFloat;
        Resources resources2 = resources;
        Resources.Theme theme2 = theme;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        int depth = xmlResourceParser.getDepth();
        Animator animatorE0 = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlResourceParser.next();
            int i11 = 0;
            int i12 = 3;
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                break;
            }
            int i13 = 1;
            if (next == 1) {
                break;
            }
            int i14 = 2;
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    e0(context, resources, theme, attributeSet, objectAnimator, xmlResourceParser);
                    animatorE0 = objectAnimator;
                } else if (name.equals("animator")) {
                    animatorE0 = e0(context, resources, theme, attributeSet, null, xmlResourceParser);
                } else if (name.equals("set")) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    TypedArray typedArrayS = d3.g.s(resources2, theme2, attributeSet, k1.a.f3148h);
                    A(context, resources, theme, xmlResourceParser, attributeSet, animatorSet2, !d3.g.q(xmlResourceParser2, "ordering") ? 0 : typedArrayS.getInt(0, 0));
                    typedArrayS.recycle();
                    animatorE0 = animatorSet2;
                } else {
                    String str2 = "propertyValuesHolder";
                    if (!name.equals("propertyValuesHolder")) {
                        throw new RuntimeException("Unknown animator name: " + xmlResourceParser.getName());
                    }
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                    ArrayList arrayList2 = null;
                    while (true) {
                        int eventType = xmlResourceParser.getEventType();
                        if (eventType == i12 || eventType == i13) {
                            break;
                        }
                        if (eventType != i14) {
                            xmlResourceParser.next();
                        } else {
                            if (xmlResourceParser.getName().equals(str2)) {
                                TypedArray typedArrayS2 = d3.g.s(resources2, theme2, attributeSetAsAttributeSet, k1.a.f3149i);
                                String strL = d3.g.l(typedArrayS2, xmlResourceParser2, "propertyName", i12);
                                int i15 = !d3.g.q(xmlResourceParser2, "valueType") ? 4 : typedArrayS2.getInt(i14, 4);
                                int i16 = i15;
                                ArrayList arrayList3 = null;
                                while (true) {
                                    int next2 = xmlResourceParser.next();
                                    attributeSet2 = attributeSetAsAttributeSet;
                                    if (next2 == i12 || next2 == 1) {
                                        break;
                                    }
                                    if (xmlResourceParser.getName().equals("keyframe")) {
                                        int[] iArr = k1.a.f3150j;
                                        i10 = i16;
                                        if (i10 == 4) {
                                            TypedArray typedArrayS3 = d3.g.s(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                            TypedValue typedValuePeekValue = !d3.g.q(xmlResourceParser2, "value") ? null : typedArrayS3.peekValue(0);
                                            int i17 = (typedValuePeekValue == null || !Z(typedValuePeekValue.type)) ? 0 : 3;
                                            typedArrayS3.recycle();
                                            i10 = i17;
                                        }
                                        TypedArray typedArrayS4 = d3.g.s(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                        float f4 = d3.g.q(xmlResourceParser2, "fraction") ? typedArrayS4.getFloat(3, -1.0f) : -1.0f;
                                        TypedValue typedValuePeekValue2 = !d3.g.q(xmlResourceParser2, "value") ? null : typedArrayS4.peekValue(0);
                                        boolean z3 = typedValuePeekValue2 != null;
                                        int i18 = i10 == 4 ? (z3 && Z(typedValuePeekValue2.type)) ? 3 : 0 : i10;
                                        if (!z3) {
                                            keyframeOfFloat = i18 == 0 ? Keyframe.ofFloat(f4) : Keyframe.ofInt(f4);
                                        } else if (i18 == 0) {
                                            keyframeOfFloat = Keyframe.ofFloat(f4, !d3.g.q(xmlResourceParser2, "value") ? 0.0f : typedArrayS4.getFloat(0, 0.0f));
                                        } else if (i18 == 1 || i18 == 3) {
                                            keyframeOfFloat = Keyframe.ofInt(f4, !d3.g.q(xmlResourceParser2, "value") ? 0 : typedArrayS4.getInt(0, 0));
                                        } else {
                                            keyframeOfFloat = null;
                                        }
                                        int resourceId = !d3.g.q(xmlResourceParser2, "interpolator") ? 0 : typedArrayS4.getResourceId(1, 0);
                                        if (resourceId > 0) {
                                            keyframeOfFloat.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
                                        }
                                        typedArrayS4.recycle();
                                        if (keyframeOfFloat != null) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(keyframeOfFloat);
                                        }
                                        xmlResourceParser.next();
                                    } else {
                                        i10 = i16;
                                    }
                                    resources2 = resources;
                                    theme2 = theme;
                                    str2 = str2;
                                    attributeSetAsAttributeSet = attributeSet2;
                                    i16 = i10;
                                    i12 = 3;
                                }
                                int i19 = i16;
                                str = str2;
                                if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
                                    i7 = 3;
                                    i5 = 2;
                                    propertyValuesHolderQ = null;
                                } else {
                                    Keyframe keyframe = (Keyframe) arrayList3.get(0);
                                    Keyframe keyframe2 = (Keyframe) arrayList3.get(size - 1);
                                    float fraction = keyframe2.getFraction();
                                    if (fraction < 1.0f) {
                                        if (fraction < 0.0f) {
                                            keyframe2.setFraction(1.0f);
                                        } else {
                                            arrayList3.add(arrayList3.size(), keyframe2.getType() == Float.TYPE ? Keyframe.ofFloat(1.0f) : keyframe2.getType() == Integer.TYPE ? Keyframe.ofInt(1.0f) : Keyframe.ofObject(1.0f));
                                            size++;
                                        }
                                    }
                                    float fraction2 = keyframe.getFraction();
                                    if (fraction2 != 0.0f) {
                                        if (fraction2 < 0.0f) {
                                            keyframe.setFraction(0.0f);
                                        } else {
                                            arrayList3.add(0, keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(0.0f) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(0.0f) : Keyframe.ofObject(0.0f));
                                            size++;
                                        }
                                    }
                                    Keyframe[] keyframeArr = new Keyframe[size];
                                    arrayList3.toArray(keyframeArr);
                                    int i20 = 0;
                                    while (i20 < size) {
                                        Keyframe keyframe3 = keyframeArr[i20];
                                        if (keyframe3.getFraction() >= 0.0f) {
                                            i9 = size;
                                        } else if (i20 == 0) {
                                            keyframe3.setFraction(0.0f);
                                            i9 = size;
                                        } else {
                                            int i21 = size - 1;
                                            if (i20 == i21) {
                                                keyframe3.setFraction(1.0f);
                                                i9 = size;
                                            } else {
                                                int i22 = i20;
                                                for (int i23 = i20 + 1; i23 < i21 && keyframeArr[i23].getFraction() < 0.0f; i23++) {
                                                    i22 = i23;
                                                }
                                                float fraction3 = (keyframeArr[i22 + 1].getFraction() - keyframeArr[i20 - 1].getFraction()) / ((i22 - i20) + 2);
                                                int i24 = i20;
                                                while (i24 <= i22) {
                                                    keyframeArr[i24].setFraction(keyframeArr[i24 - 1].getFraction() + fraction3);
                                                    i24++;
                                                    size = size;
                                                }
                                                i9 = size;
                                            }
                                        }
                                        i20++;
                                        size = i9;
                                    }
                                    i5 = 2;
                                    propertyValuesHolderQ = PropertyValuesHolder.ofKeyframe(strL, keyframeArr);
                                    i7 = 3;
                                    if (i19 == 3) {
                                        propertyValuesHolderQ.setEvaluator(k1.f.f3165a);
                                    }
                                }
                                i8 = 0;
                                i6 = 1;
                                if (propertyValuesHolderQ == null) {
                                    propertyValuesHolderQ = Q(typedArrayS2, i15, 0, 1, strL);
                                }
                                if (propertyValuesHolderQ != null) {
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(propertyValuesHolderQ);
                                }
                                typedArrayS2.recycle();
                            } else {
                                attributeSet2 = attributeSetAsAttributeSet;
                                i5 = i14;
                                str = str2;
                                i6 = i13;
                                i7 = i12;
                                i8 = i11;
                            }
                            xmlResourceParser.next();
                            resources2 = resources;
                            theme2 = theme;
                            xmlResourceParser2 = xmlResourceParser;
                            i11 = i8;
                            i12 = i7;
                            i13 = i6;
                            i14 = i5;
                            str2 = str;
                            attributeSetAsAttributeSet = attributeSet2;
                        }
                    }
                    int i25 = i13;
                    int i26 = i11;
                    if (arrayList2 != null) {
                        int size2 = arrayList2.size();
                        propertyValuesHolderArr = new PropertyValuesHolder[size2];
                        for (int i27 = i26; i27 < size2; i27++) {
                            propertyValuesHolderArr[i27] = (PropertyValuesHolder) arrayList2.get(i27);
                        }
                    } else {
                        propertyValuesHolderArr = null;
                    }
                    if (propertyValuesHolderArr != null && (animatorE0 instanceof ValueAnimator)) {
                        ((ValueAnimator) animatorE0).setValues(propertyValuesHolderArr);
                    }
                    i11 = i25;
                }
                if (animatorSet != null && i11 == 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(animatorE0);
                }
                resources2 = resources;
                theme2 = theme;
                xmlResourceParser2 = xmlResourceParser;
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i28 = 0;
            while (it.hasNext()) {
                animatorArr[i28] = (Animator) it.next();
                i28++;
            }
            if (i4 == 0) {
                animatorSet.playTogether(animatorArr);
            } else {
                animatorSet.playSequentially(animatorArr);
            }
        }
        return animatorE0;
    }

    public static int A0(Context context, int i4, int i5) {
        TypedValue typedValueC0 = e2.a.c0(context, i4);
        return (typedValueC0 == null || typedValueC0.type != 16) ? i5 : typedValueC0.data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static v2.e B(Object obj, v2.e eVar, c3.p pVar) {
        q(pVar, "<this>");
        q(eVar, "completion");
        if (pVar instanceof x2.a) {
            return ((x2.a) pVar).a(obj, eVar);
        }
        v2.j jVarD = eVar.d();
        return jVarD == v2.k.f4773c ? new w2.b(obj, eVar, pVar) : new w2.c(eVar, jVarD, pVar, obj);
    }

    public static TimeInterpolator B0(Context context, int i4, Interpolator interpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i4, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!b0(strValueOf, "cubic-bezier") && !b0(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (!b0(strValueOf, "cubic-bezier")) {
            if (b0(strValueOf, "path")) {
                return m0.a.c(k3.p.e(strValueOf.substring(5, strValueOf.length() - 1)));
            }
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
        if (strArrSplit.length == 4) {
            return m0.a.b(O(strArrSplit, 0), O(strArrSplit, 1), O(strArrSplit, 2), O(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    public static void C(AmProjectActivity amProjectActivity, String str) {
        q(str, "path");
        if (!c0(amProjectActivity)) {
            try {
                b3.k.x0(new File(str));
            } catch (Exception unused) {
            }
        } else {
            J0("rm -rf \"" + str + "\"");
        }
    }

    public static boolean D(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z3 = true;
        for (File file2 : fileArrListFiles) {
            z3 = D(file2) && z3;
        }
        return z3;
    }

    public static String D0(String str, String str2, AmProjectActivity amProjectActivity) {
        q(amProjectActivity, "ctx");
        q(str, "draftFolderId");
        q(str2, "srcPath");
        File file = new File(str2);
        String str3 = null;
        if (!file.exists() || file.length() == 0) {
            return null;
        }
        String hexString = Integer.toHexString(str2.hashCode());
        String name = file.getName();
        p(name, "getName(...)");
        String strA1 = j3.m.a1(name, name);
        String strX0 = j3.m.X0(name, '.', "");
        Pattern patternCompile = Pattern.compile("[^A-Za-z0-9]");
        p(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strX0).replaceAll("");
        p(strReplaceAll, "replaceAll(...)");
        String strF1 = j3.n.f1(8, strReplaceAll);
        Pattern patternCompile2 = Pattern.compile("[^A-Za-z0-9_-]+");
        p(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strA1).replaceAll("_");
        p(strReplaceAll2, "replaceAll(...)");
        String strD1 = j3.m.d1(strReplaceAll2, '_');
        if (j3.m.K0(strD1)) {
            strD1 = "media";
        }
        int length = strD1.length();
        String strSubstring = strD1.substring(length - (60 > length ? length : 60));
        p(strSubstring, "substring(...)");
        if (strF1.length() != 0) {
            strSubstring = strSubstring + "." + strF1;
        }
        String str4 = "am_" + hexString + "_" + strSubstring;
        File file2 = new File(amProjectActivity.getCacheDir(), "preset_" + str4);
        try {
            b3.k.w0(file, file2);
            String str5 = H(amProjectActivity) + "/" + str + "/vec_assets/" + str4;
            String absolutePath = file2.getAbsolutePath();
            p(absolutePath, "getAbsolutePath(...)");
            if (x(absolutePath, str5, amProjectActivity)) {
                str3 = str5;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        } finally {
            file2.delete();
        }
        return str3;
    }

    public static boolean E(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = w0.f3122a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = v0.f3111d;
        v0 v0Var = (v0) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (v0Var == null) {
            v0Var = new v0();
            v0Var.f3112a = null;
            v0Var.f3113b = null;
            v0Var.f3114c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, v0Var);
        }
        WeakReference weakReference2 = v0Var.f3114c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        v0Var.f3114c = new WeakReference(keyEvent);
        if (v0Var.f3113b == null) {
            v0Var.f3113b = new SparseArray();
        }
        SparseArray sparseArray = v0Var.f3113b;
        if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
            weakReference = null;
        } else {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !i0.b(view2) || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        x.q(arrayList.get(size));
        throw null;
    }

    public static void E0(String str, RuntimeException runtimeException) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i4 = -1;
        for (int i5 = 0; i5 < length; i5++) {
            if (str.equals(stackTrace[i5].getClassName())) {
                i4 = i5;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i4 + 1, length));
    }

    public static boolean F(k0.m mVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        if (mVar == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return mVar.b(keyEvent);
        }
        if (callback instanceof Activity) {
            Activity activity = (Activity) callback;
            activity.onUserInteraction();
            Window window = activity.getWindow();
            if (window.hasFeature(8)) {
                ActionBar actionBar = activity.getActionBar();
                if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                    if (!f2062a) {
                        try {
                            f2063b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                        } catch (NoSuchMethodException unused) {
                        }
                        f2062a = true;
                    }
                    Method method = f2063b;
                    if (method != null) {
                        try {
                            Object objInvoke = method.invoke(actionBar, keyEvent);
                            if (objInvoke != null && ((Boolean) objInvoke).booleanValue()) {
                                return true;
                            }
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                        }
                    }
                }
            }
            if (window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window.getDecorView();
            if (w0.b(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
        }
        if (!(callback instanceof Dialog)) {
            return (view != null && w0.b(view, keyEvent)) || mVar.b(keyEvent);
        }
        Dialog dialog = (Dialog) callback;
        if (!f2064c) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f2065d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused3) {
            }
            f2064c = true;
        }
        Field field = f2065d;
        if (field != null) {
            try {
                onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
            } catch (IllegalAccessException unused4) {
                onKeyListener = null;
            }
        } else {
            onKeyListener = null;
        }
        if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window2 = dialog.getWindow();
        if (window2.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window2.getDecorView();
        if (w0.b(decorView2, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
    }

    public static void F0(TextView textView, int i4) {
        d3.g.b(i4);
        if (Build.VERSION.SDK_INT >= 28) {
            o0.s.d(textView, i4);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i5 = o0.o.a(textView) ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i4 > Math.abs(i5)) {
            textView.setPadding(textView.getPaddingLeft(), i4 + i5, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static String G(Context context, String str) {
        q(context, "ctx");
        q(str, "id");
        return H(context) + "/" + str + "/" + str + ".json";
    }

    public static void G0(TextView textView, int i4) {
        d3.g.b(i4);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i5 = o0.o.a(textView) ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i4 > Math.abs(i5)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i4 - i5);
        }
    }

    public static String H(Context context) {
        q(context, "ctx");
        return x.g(c0(context) ? "/data/data/com.lemon.lvoverseas/files" : x.g(context.getApplicationInfo().dataDir, "/blackbox/data/user/0/com.lemon.lvoverseas/files"), "/newdrafts");
    }

    public static final v2.j I(v2.j jVar, v2.j jVar2, boolean z3) {
        Boolean bool = Boolean.FALSE;
        k3.h hVar = k3.h.f3385f;
        boolean zBooleanValue = ((Boolean) jVar.b(bool, hVar)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) jVar2.b(bool, hVar)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return jVar.g(jVar2);
        }
        d3.m mVar = new d3.m();
        mVar.f1320c = jVar2;
        v2.k kVar = v2.k.f4773c;
        v2.j jVar3 = (v2.j) jVar.b(kVar, new j3.l(1, mVar, z3));
        if (zBooleanValue2) {
            mVar.f1320c = ((v2.j) mVar.f1320c).b(kVar, k3.h.f3384e);
        }
        return jVar3.g((v2.j) mVar.f1320c);
    }

    public static ColorStateList J(Context context, TypedArray typedArray, int i4) {
        int resourceId;
        ColorStateList colorStateListB;
        return (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0 || (colorStateListB = b0.e.b(context, resourceId)) == null) ? typedArray.getColorStateList(i4) : colorStateListB;
    }

    public static String J0(String str) {
        q(str, "cmd");
        try {
            Process processExec = Runtime.getRuntime().exec(new String[]{ShellUtils.COMMAND_SU, "-mm"});
            DataOutputStream dataOutputStream = new DataOutputStream(processExec.getOutputStream());
            dataOutputStream.writeBytes(str.concat("\nexit\n"));
            dataOutputStream.flush();
            InputStream inputStream = processExec.getInputStream();
            p(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, j3.a.f2591a);
            String strZ0 = z0(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, JarConfig.DEFAULT_BUFFER_SIZE));
            processExec.waitFor();
            return strZ0;
        } catch (Exception unused) {
            return "";
        }
    }

    public static ColorStateList K(Context context, f.c cVar, int i4) {
        int iR;
        ColorStateList colorStateListB;
        return (!cVar.u(i4) || (iR = cVar.r(i4, 0)) == 0 || (colorStateListB = b0.e.b(context, iR)) == null) ? cVar.j(i4) : colorStateListB;
    }

    public static void K0(String str) {
        s2.f fVar = new s2.f("lateinit property " + str + " has not been initialized");
        E0(j.class.getName(), fVar);
        throw fVar;
    }

    public static float M(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return o0.e.b(edgeEffect);
        }
        return 0.0f;
    }

    public static ActionMode.Callback M0(ActionMode.Callback callback) {
        return (!(callback instanceof o0.t) || Build.VERSION.SDK_INT < 26) ? callback : ((o0.t) callback).f3603a;
    }

    public static Drawable N(Context context, TypedArray typedArray, int i4) {
        int resourceId;
        Drawable drawableJ;
        return (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0 || (drawableJ = d3.g.j(context, resourceId)) == null) ? typedArray.getDrawable(i4) : drawableJ;
    }

    public static final f1 N0(v2.e eVar, v2.j jVar, Object obj) {
        f1 f1Var = null;
        if (!(eVar instanceof x2.d)) {
            return null;
        }
        if (jVar.h(g1.f3383c) != null) {
            x2.d dVarC = (x2.d) eVar;
            while (!(dVarC instanceof k3.t) && (dVarC = dVarC.c()) != null) {
                if (dVarC instanceof f1) {
                    f1Var = (f1) dVarC;
                    break;
                }
            }
            if (f1Var != null) {
                f1Var.P(jVar, obj);
            }
        }
        return f1Var;
    }

    public static float O(String[] strArr, int i4) {
        float f4 = Float.parseFloat(strArr[i4]);
        if (f4 >= 0.0f && f4 <= 1.0f) {
            return f4;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f4);
    }

    public static ActionMode.Callback O0(ActionMode.Callback callback, TextView textView) {
        int i4 = Build.VERSION.SDK_INT;
        return (i4 < 26 || i4 > 27 || (callback instanceof o0.t) || callback == null) ? callback : new o0.t(callback, textView);
    }

    public static final androidx.lifecycle.p P(androidx.lifecycle.u uVar) {
        androidx.lifecycle.p pVar;
        q(uVar, "<this>");
        androidx.lifecycle.w wVarH = uVar.h();
        q(wVarH, "<this>");
        loop0: while (true) {
            AtomicReference atomicReference = wVarH.f524a;
            pVar = (androidx.lifecycle.p) atomicReference.get();
            if (pVar != null) {
                break;
            }
            y0 y0Var = new y0(null);
            p3.d dVar = k3.v.f3437a;
            pVar = new androidx.lifecycle.p(wVarH, y0Var.g(((l3.d) o3.m.f3951a).f3490h));
            do {
                if (atomicReference.compareAndSet(null, pVar)) {
                    p3.d dVar2 = k3.v.f3437a;
                    e2.a.H(pVar, ((l3.d) o3.m.f3951a).f3490h, new androidx.lifecycle.o(pVar, null), 2);
                    break loop0;
                }
            } while (atomicReference.get() == null);
        }
        return pVar;
    }

    public static PropertyValuesHolder Q(TypedArray typedArray, int i4, int i5, int i6, String str) {
        int color;
        int color2;
        int color3;
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i5);
        int i7 = 1;
        boolean z3 = typedValuePeekValue != null;
        int i8 = z3 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i6);
        boolean z4 = typedValuePeekValue2 != null;
        int i9 = z4 ? typedValuePeekValue2.type : 0;
        if (i4 == 4) {
            i4 = ((z3 && Z(i8)) || (z4 && Z(i9))) ? 3 : 0;
        }
        boolean z5 = i4 == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i4 == 2) {
            String string = typedArray.getString(i5);
            String string2 = typedArray.getString(i6);
            d0.f[] fVarArrD = k3.p.d(string);
            d0.f[] fVarArrD2 = k3.p.d(string2);
            if (fVarArrD == null && fVarArrD2 == null) {
                return null;
            }
            if (fVarArrD == null) {
                if (fVarArrD2 != null) {
                    return PropertyValuesHolder.ofObject(str, new j1.n(i7), fVarArrD2);
                }
                return null;
            }
            j1.n nVar = new j1.n(i7);
            if (fVarArrD2 == null) {
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, nVar, fVarArrD);
            } else {
                if (!k3.p.b(fVarArrD, fVarArrD2)) {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, nVar, fVarArrD, fVarArrD2);
            }
            return propertyValuesHolderOfObject;
        }
        k1.f fVar = i4 == 3 ? k1.f.f3165a : null;
        if (z5) {
            if (z3) {
                float dimension = i8 == 5 ? typedArray.getDimension(i5, 0.0f) : typedArray.getFloat(i5, 0.0f);
                if (z4) {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i9 == 5 ? typedArray.getDimension(i6, 0.0f) : typedArray.getFloat(i6, 0.0f));
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i9 == 5 ? typedArray.getDimension(i6, 0.0f) : typedArray.getFloat(i6, 0.0f));
            }
            propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
        } else if (z3) {
            if (i8 == 5) {
                color2 = (int) typedArray.getDimension(i5, 0.0f);
            } else {
                color2 = Z(i8) ? typedArray.getColor(i5, 0) : typedArray.getInt(i5, 0);
            }
            if (z4) {
                if (i9 == 5) {
                    color3 = (int) typedArray.getDimension(i6, 0.0f);
                } else {
                    color3 = Z(i9) ? typedArray.getColor(i6, 0) : typedArray.getInt(i6, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        } else if (z4) {
            if (i9 == 5) {
                color = (int) typedArray.getDimension(i6, 0.0f);
            } else {
                color = Z(i9) ? typedArray.getColor(i6, 0) : typedArray.getInt(i6, 0);
            }
            propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
        }
        if (propertyValuesHolderOfInt == null || fVar == null) {
            return propertyValuesHolderOfInt;
        }
        propertyValuesHolderOfInt.setEvaluator(fVar);
        return propertyValuesHolderOfInt;
    }

    public static i0.g R(TextView textView) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            return new i0.g(o0.s.c(textView));
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iA = o0.q.a(textView);
        int iD = o0.q.d(textView);
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i4 < 28 || (textView.getInputType() & 15) != 3) {
            boolean z3 = o0.p.b(textView) == 1;
            switch (o0.p.c(textView)) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                    break;
                case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z3) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(o0.s.b(o0.r.a(o0.p.d(textView)))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new i0.g(textPaint, textDirectionHeuristic, iA, iD);
    }

    public static s2.a U(Context context, String str) {
        int i4;
        q(context, "ctx");
        int i5 = 1080;
        try {
            File fileG0 = g0(str, "dim_img", context);
            if (fileG0 == null) {
                return new s2.a(1080, 1080);
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(fileG0.getAbsolutePath(), options);
            int i6 = options.outWidth;
            if (i6 <= 0) {
                i6 = 1080;
            }
            try {
                int i7 = options.outHeight;
                i5 = i7 > 0 ? i7 : 1080;
                int attributeInt = new ExifInterface(fileG0.getAbsolutePath()).getAttributeInt("Orientation", 1);
                if (attributeInt == 6 || attributeInt == 8) {
                    int i8 = i6;
                    i6 = i5;
                    i5 = i8;
                }
            } catch (Exception unused) {
                i4 = i5;
                i5 = i6;
                i6 = i5;
                i5 = i4;
            }
            return new s2.a(Integer.valueOf(i6), Integer.valueOf(i5));
        } catch (Exception unused2) {
            i4 = 1080;
        }
    }

    public static int V(int i4) {
        if (i4 == 1) {
            return 0;
        }
        if (i4 == 2) {
            return 1;
        }
        if (i4 == 4) {
            return 2;
        }
        if (i4 == 8) {
            return 3;
        }
        if (i4 == 16) {
            return 4;
        }
        if (i4 == 32) {
            return 5;
        }
        if (i4 == 64) {
            return 6;
        }
        if (i4 == 128) {
            return 7;
        }
        if (i4 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(x.f("type needs to be >= FIRST and <= LAST, type=", i4));
    }

    public static v2.e W(v2.e eVar) {
        q(eVar, "<this>");
        x2.c cVar = eVar instanceof x2.c ? (x2.c) eVar : null;
        if (cVar == null) {
            return eVar;
        }
        v2.e eVar2 = cVar.f4995e;
        if (eVar2 != null) {
            return eVar2;
        }
        v2.j jVar = cVar.f4994d;
        n(jVar);
        v2.g gVar = (v2.g) jVar.h(v2.f.f4771c);
        v2.e eVar3 = gVar != null ? new o3.e((k3.k) gVar, cVar) : cVar;
        cVar.f4995e = eVar3;
        return eVar3;
    }

    public static /* synthetic */ k3.w X(k0 k0Var, boolean z3, n0 n0Var, int i4) {
        if ((i4 & 1) != 0) {
            z3 = false;
        }
        return ((r0) k0Var).D(z3, (i4 & 2) != 0, n0Var);
    }

    public static k3.w Y(long j4, Runnable runnable, v2.j jVar) {
        return k3.r.f3431a.c(j4, runnable, jVar);
    }

    public static boolean Z(int i4) {
        return i4 >= 28 && i4 <= 31;
    }

    public static boolean a0(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean b0(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static final j3.e c(Matcher matcher, int i4, CharSequence charSequence) {
        if (matcher.find(i4)) {
            return new j3.e(matcher, charSequence);
        }
        return null;
    }

    public static boolean c0(Context context) {
        q(context, "ctx");
        return context.getSharedPreferences("NexaPrefs", 0).getBoolean("IS_ROOT_MODE", false);
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static s2.d d0(c3.a aVar) {
        return new s2.d(aVar);
    }

    public static final void e(View view) {
        q(view, "<this>");
        e1 e1Var = new e1(view, null);
        i3.e eVar = new i3.e();
        eVar.f2299f = B(eVar, eVar, e1Var);
        while (eVar.hasNext()) {
            View view2 = (View) eVar.next();
            q0.a aVar = (q0.a) view2.getTag(R.id.pooling_container_listener_holder_tag);
            if (aVar == null) {
                aVar = new q0.a();
                view2.setTag(R.id.pooling_container_listener_holder_tag, aVar);
            }
            ArrayList arrayList = aVar.f4222a;
            int iA = e2.a.A(arrayList);
            if (-1 < iA) {
                x.q(arrayList.get(iA));
                throw null;
            }
        }
    }

    public static ValueAnimator e0(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ObjectAnimator objectAnimator, XmlResourceParser xmlResourceParser) {
        ValueAnimator valueAnimator;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator2;
        TypedArray typedArrayS = d3.g.s(resources, theme, attributeSet, k1.a.f3147g);
        TypedArray typedArrayS2 = d3.g.s(resources, theme, attributeSet, k1.a.f3151k);
        ValueAnimator valueAnimator3 = objectAnimator == null ? new ValueAnimator() : objectAnimator;
        long j4 = d3.g.q(xmlResourceParser, "duration") ? typedArrayS.getInt(1, 300) : 300;
        int resourceId = 0;
        long j5 = !d3.g.q(xmlResourceParser, "startOffset") ? 0 : typedArrayS.getInt(2, 0);
        int i4 = !d3.g.q(xmlResourceParser, "valueType") ? 4 : typedArrayS.getInt(7, 4);
        if (d3.g.q(xmlResourceParser, "valueFrom") && d3.g.q(xmlResourceParser, "valueTo")) {
            if (i4 == 4) {
                TypedValue typedValuePeekValue = typedArrayS.peekValue(5);
                boolean z3 = typedValuePeekValue != null;
                int i5 = z3 ? typedValuePeekValue.type : 0;
                TypedValue typedValuePeekValue2 = typedArrayS.peekValue(6);
                boolean z4 = typedValuePeekValue2 != null;
                i4 = ((z3 && Z(i5)) || (z4 && Z(z4 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder propertyValuesHolderQ = Q(typedArrayS, i4, 5, 6, "");
            if (propertyValuesHolderQ != null) {
                valueAnimator3.setValues(propertyValuesHolderQ);
            }
        }
        valueAnimator3.setDuration(j4);
        valueAnimator3.setStartDelay(j5);
        valueAnimator3.setRepeatCount(!d3.g.q(xmlResourceParser, "repeatCount") ? 0 : typedArrayS.getInt(3, 0));
        valueAnimator3.setRepeatMode(!d3.g.q(xmlResourceParser, "repeatMode") ? 1 : typedArrayS.getInt(4, 1));
        if (typedArrayS2 != null) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) valueAnimator3;
            String strL = d3.g.l(typedArrayS2, xmlResourceParser, "pathData", 1);
            if (strL != null) {
                String strL2 = d3.g.l(typedArrayS2, xmlResourceParser, "propertyXName", 2);
                String strL3 = d3.g.l(typedArrayS2, xmlResourceParser, "propertyYName", 3);
                if (strL2 == null && strL3 == null) {
                    throw new InflateException(typedArrayS2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path pathE = k3.p.e(strL);
                PathMeasure pathMeasure = new PathMeasure(pathE, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float length = 0.0f;
                do {
                    length += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(length));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(pathE, false);
                int iMin = Math.min(100, ((int) (length / 0.5f)) + 1);
                float[] fArr = new float[iMin];
                float[] fArr2 = new float[iMin];
                float[] fArr3 = new float[2];
                float f4 = length / (iMin - 1);
                valueAnimator = valueAnimator3;
                typedArray = typedArrayS;
                int i6 = 0;
                float f5 = 0.0f;
                while (true) {
                    if (resourceId >= iMin) {
                        break;
                    }
                    int i7 = iMin;
                    pathMeasure2.getPosTan(f5 - ((Float) arrayList.get(i6)).floatValue(), fArr3, null);
                    fArr[resourceId] = fArr3[0];
                    fArr2[resourceId] = fArr3[1];
                    f5 += f4;
                    int i8 = i6 + 1;
                    if (i8 < arrayList.size() && f5 > ((Float) arrayList.get(i8)).floatValue()) {
                        pathMeasure2.nextContour();
                        i6 = i8;
                    }
                    resourceId++;
                    iMin = i7;
                }
                PropertyValuesHolder propertyValuesHolderOfFloat = strL2 != null ? PropertyValuesHolder.ofFloat(strL2, fArr) : null;
                PropertyValuesHolder propertyValuesHolderOfFloat2 = strL3 != null ? PropertyValuesHolder.ofFloat(strL3, fArr2) : null;
                if (propertyValuesHolderOfFloat == null) {
                    resourceId = 0;
                    objectAnimator2.setValues(propertyValuesHolderOfFloat2);
                } else {
                    resourceId = 0;
                    if (propertyValuesHolderOfFloat2 == null) {
                        objectAnimator2.setValues(propertyValuesHolderOfFloat);
                    } else {
                        objectAnimator2.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
                    }
                }
            } else {
                valueAnimator = valueAnimator3;
                typedArray = typedArrayS;
                objectAnimator2.setPropertyName(d3.g.l(typedArrayS2, xmlResourceParser, "propertyName", 0));
            }
        } else {
            valueAnimator = valueAnimator3;
            typedArray = typedArrayS;
        }
        if (d3.g.q(xmlResourceParser, "interpolator")) {
            typedArray2 = typedArray;
            resourceId = typedArray2.getResourceId(resourceId, resourceId);
        } else {
            typedArray2 = typedArray;
        }
        if (resourceId > 0) {
            valueAnimator2 = valueAnimator;
            valueAnimator2.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            valueAnimator2 = valueAnimator;
        }
        typedArray2.recycle();
        if (typedArrayS2 != null) {
            typedArrayS2.recycle();
        }
        return valueAnimator2;
    }

    public static int f0(int i4) {
        if (i4 < 0) {
            return i4;
        }
        if (i4 < 3) {
            return i4 + 1;
        }
        if (i4 < 1073741824) {
            return (int) ((i4 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static File g0(String str, String str2, Context context) {
        q(context, "ctx");
        q(str, "path");
        File file = new File(str);
        if (file.canRead() && file.length() > 0) {
            return file;
        }
        if (!c0(context)) {
            return null;
        }
        File file2 = new File(context.getCacheDir(), str2 + "_" + str.hashCode() + ".jpg");
        if (!file2.exists() || file2.length() == 0) {
            J0("cat \"" + str + "\" > \"" + file2.getAbsolutePath() + "\"");
        }
        if (!file2.exists() || file2.length() <= 0) {
            return null;
        }
        return file2;
    }

    public static void n(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        E0(j.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void o(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        E0(j.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static float o0(EdgeEffect edgeEffect, float f4, float f5) {
        if (Build.VERSION.SDK_INT >= 31) {
            return o0.e.c(edgeEffect, f4, f5);
        }
        o0.d.a(edgeEffect, f4, f5);
        return f4;
    }

    public static void p(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        E0(j.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void q(Object obj, String str) {
        if (obj == null) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = j.class.getName();
            int i4 = 0;
            while (!stackTrace[i4].getClassName().equals(name)) {
                i4++;
            }
            while (stackTrace[i4].getClassName().equals(name)) {
                i4++;
            }
            StackTraceElement stackTraceElement = stackTrace[i4];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            E0(j.class.getName(), nullPointerException);
            throw nullPointerException;
        }
    }

    public static int t(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static void t0(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Animator animator = (Animator) arrayList.get(i4);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static int u(h1 h1Var, g0 g0Var, View view, View view2, u0 u0Var, boolean z3) {
        if (u0Var.v() == 0 || h1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z3) {
            return Math.abs(u0.J(view) - u0.J(view2)) + 1;
        }
        return Math.min(g0Var.g(), g0Var.b(view2) - g0Var.d(view));
    }

    public static v2.j u0(v2.j jVar, v2.j jVar2) {
        q(jVar2, "context");
        return jVar2 == v2.k.f4773c ? jVar : (v2.j) jVar2.b(jVar, v2.c.f4767f);
    }

    public static int v(h1 h1Var, g0 g0Var, View view, View view2, u0 u0Var, boolean z3, boolean z4) {
        if (u0Var.v() == 0 || h1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z4 ? Math.max(0, (h1Var.b() - Math.max(u0.J(view), u0.J(view2))) - 1) : Math.max(0, Math.min(u0.J(view), u0.J(view2)));
        if (z3) {
            return Math.round((iMax * (Math.abs(g0Var.b(view2) - g0Var.d(view)) / (Math.abs(u0.J(view) - u0.J(view2)) + 1))) + (g0Var.f() - g0Var.d(view)));
        }
        return iMax;
    }

    public static int w(h1 h1Var, g0 g0Var, View view, View view2, u0 u0Var, boolean z3) {
        if (u0Var.v() == 0 || h1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z3) {
            return h1Var.b();
        }
        return (int) (((g0Var.b(view2) - g0Var.d(view)) / (Math.abs(u0.J(view) - u0.J(view2)) + 1)) * h1Var.b());
    }

    public static boolean x(String str, String str2, AmProjectActivity amProjectActivity) {
        q(amProjectActivity, "ctx");
        q(str2, "dst");
        if (!c0(amProjectActivity)) {
            try {
                File parentFile = new File(str2).getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                b3.k.w0(new File(str), new File(str2));
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        String strB1 = j3.m.b1(str2, "/", "");
        if (strB1.length() <= 0) {
            J0("cat \"" + str + "\" > \"" + str2 + "\" && chmod 666 \"" + str2 + "\"");
            return true;
        }
        J0("mkdir -p \"" + strB1 + "\" && chmod 777 \"" + strB1 + "\" && cat \"" + str + "\" > \"" + str2 + "\" && chmod 666 \"" + str2 + "\"");
        return true;
    }

    public static w0.b x0(MappedByteBuffer mappedByteBuffer) throws IOException {
        long jX;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        f.r0 r0Var = new f.r0(byteBufferDuplicate);
        r0Var.y(4);
        int i4 = ((ByteBuffer) r0Var.f1508b).getShort() & 65535;
        if (i4 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        r0Var.y(6);
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                jX = -1;
                break;
            }
            int i6 = ((ByteBuffer) r0Var.f1508b).getInt();
            r0Var.y(4);
            jX = r0Var.x();
            r0Var.y(4);
            if (1835365473 == i6) {
                break;
            }
            i5++;
        }
        if (jX != -1) {
            r0Var.y((int) (jX - ((long) ((ByteBuffer) r0Var.f1508b).position())));
            r0Var.y(12);
            long jX2 = r0Var.x();
            for (int i7 = 0; i7 < jX2; i7++) {
                int i8 = ((ByteBuffer) r0Var.f1508b).getInt();
                long jX3 = r0Var.x();
                r0Var.x();
                if (1164798569 == i8 || 1701669481 == i8) {
                    byteBufferDuplicate.position((int) (jX3 + jX));
                    w0.b bVar = new w0.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f4949b = byteBufferDuplicate;
                    bVar.f4948a = iPosition;
                    int i9 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f4950c = i9;
                    bVar.f4951d = bVar.f4949b.getShort(i9);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final long y(InputStream inputStream, OutputStream outputStream, int i4) throws IOException {
        byte[] bArr = new byte[i4];
        int i5 = inputStream.read(bArr);
        long j4 = 0;
        while (i5 >= 0) {
            outputStream.write(bArr, 0, i5);
            j4 += (long) i5;
            i5 = inputStream.read(bArr);
        }
        return j4;
    }

    public static final byte[] y0(ZipInputStream zipInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(JarConfig.DEFAULT_BUFFER_SIZE, zipInputStream.available()));
        y(zipInputStream, byteArrayOutputStream, JarConfig.DEFAULT_BUFFER_SIZE);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        p(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static v0.v z(Context context) {
        ProviderInfo providerInfo;
        k.r rVar;
        ApplicationInfo applicationInfo;
        e dVar = Build.VERSION.SDK_INT >= 28 ? new v0.d() : new v0.c();
        PackageManager packageManager = context.getPackageManager();
        d3.g.c(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            rVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrD = dVar.d(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrD) {
                    arrayList.add(signature.toByteArray());
                }
                rVar = new k.r(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e4) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e4);
                rVar = null;
            }
        }
        if (rVar == null) {
            return null;
        }
        return new v0.v(new v0.u(context, rVar));
    }

    public static final String z0(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[JarConfig.DEFAULT_BUFFER_SIZE];
        int i4 = reader.read(cArr);
        while (i4 >= 0) {
            stringWriter.write(cArr, 0, i4);
            i4 = reader.read(cArr);
        }
        String string = stringWriter.toString();
        p(string, "toString(...)");
        return string;
    }

    public void C0() {
    }

    public abstract void H0();

    public abstract void I0();

    public abstract void L(float f4, float f5, v vVar);

    public abstract boolean L0(View view, int i4);

    public int S(View view) {
        return 0;
    }

    public int T() {
        return 0;
    }

    public void g(int i4) {
        new Handler(Looper.getMainLooper()).post(new c0.n(i4, 0, this));
    }

    public void h0(int i4, int i5) {
    }

    public void i(Typeface typeface) {
        new Handler(Looper.getMainLooper()).post(new o0(this, 1, typeface));
    }

    public void i0() {
    }

    public boolean j() {
        return false;
    }

    public abstract View j0(int i4);

    public abstract boolean k(q.g gVar, q.c cVar);

    public abstract void k0(int i4);

    public abstract boolean l(q.g gVar, Object obj, Object obj2);

    public abstract void l0(Typeface typeface);

    public abstract boolean m(q.g gVar, q.f fVar, q.f fVar2);

    public abstract void m0(Typeface typeface, boolean z3);

    public abstract boolean n0();

    public void p0(View view, int i4) {
    }

    public abstract void q0(int i4);

    public abstract int r(View view, int i4);

    public abstract void r0(View view, int i4, int i5);

    public abstract int s(View view, int i4);

    public abstract void s0(View view, float f4, float f5);

    public abstract void v0(q.f fVar, q.f fVar2);

    public abstract void w0(q.f fVar, Thread thread);
}
