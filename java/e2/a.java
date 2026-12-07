package e2;

import a.o;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.util.TypedValue;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.lifecycle.x;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import com.nexa_kitsune.amTcc.NativeInjectorEngine;
import d3.e;
import g2.j;
import g3.c;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import k0.e0;
import k0.f0;
import k0.g0;
import k0.k1;
import k0.w0;
import k3.f1;
import k3.k;
import k3.k0;
import k3.l;
import k3.l0;
import k3.m;
import k3.n;
import k3.p;
import k3.r0;
import k3.s0;
import k3.t;
import k3.v;
import k3.x0;
import org.json.JSONArray;
import org.json.JSONObject;
import p3.d;
import r.h;
import s2.g;
import top.niunaijun.blackbox.R;
import top.niunaijun.blackbox.utils.FileUtils;
import v2.f;
import v2.i;
import z0.q;
import z0.r;
import z0.y;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a implements k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f1349a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f1350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f1351c;

    public static int A(List list) {
        j.q(list, "<this>");
        return list.size() - 1;
    }

    public static final void C(v2.j jVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        try {
            m mVar = (m) jVar.h(l.f3396c);
            if (mVar != null) {
                ((l3.b) mVar).d(jVar, th);
            } else {
                p.i(jVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                d(runtimeException, th);
                th = runtimeException;
            }
            p.i(jVar, th);
        }
    }

    public static boolean D(int i4, Rect rect, Rect rect2) {
        if (i4 == 17) {
            int i5 = rect.right;
            int i6 = rect2.right;
            return (i5 > i6 || rect.left >= i6) && rect.left > rect2.left;
        }
        if (i4 == 33) {
            int i7 = rect.bottom;
            int i8 = rect2.bottom;
            return (i7 > i8 || rect.top >= i8) && rect.top > rect2.top;
        }
        if (i4 == 66) {
            int i9 = rect.left;
            int i10 = rect2.left;
            return (i9 < i10 || rect.right <= i10) && rect.right < rect2.right;
        }
        if (i4 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i11 = rect.top;
        int i12 = rect2.top;
        return (i11 < i12 || rect.bottom <= i12) && rect.bottom < rect2.bottom;
    }

    public static boolean E(int i4) {
        boolean z3;
        if (i4 != 0) {
            ThreadLocal threadLocal = d0.a.f1211a;
            double[] dArr = (double[]) threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int iRed = Color.red(i4);
            int iGreen = Color.green(i4);
            int iBlue = Color.blue(i4);
            if (dArr.length != 3) {
                throw new IllegalArgumentException("outXyz must have a length of 3.");
            }
            double d4 = ((double) iRed) / 255.0d;
            double dPow = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
            double d5 = ((double) iGreen) / 255.0d;
            double dPow2 = d5 < 0.04045d ? d5 / 12.92d : Math.pow((d5 + 0.055d) / 1.055d, 2.4d);
            double d6 = ((double) iBlue) / 255.0d;
            double dPow3 = d6 < 0.04045d ? d6 / 12.92d : Math.pow((d6 + 0.055d) / 1.055d, 2.4d);
            z3 = false;
            dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
            double d7 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
            dArr[1] = d7;
            dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
            if (d7 / 100.0d > 0.5d) {
                return true;
            }
        } else {
            z3 = false;
        }
        return z3;
    }

    public static boolean F() {
        try {
            if (f1351c == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f1351c == null) {
                f1350b = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f1351c = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f1351c.invoke(null, Long.valueOf(f1350b))).booleanValue();
        } catch (Exception e4) {
            if (!(e4 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e4);
                return false;
            }
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static boolean G(View view) {
        WeakHashMap weakHashMap = w0.f3122a;
        return g0.d(view) == 1;
    }

    public static x0 H(n nVar, k kVar, c3.p pVar, int i4) {
        v2.j jVar = kVar;
        if ((i4 & 1) != 0) {
            jVar = v2.k.f4773c;
        }
        int i5 = (i4 & 2) != 0 ? 1 : 0;
        v2.j jVarI = j.I(nVar.e(), jVar, true);
        d dVar = v.f3437a;
        if (jVarI != dVar && jVarI.h(f.f4771c) == null) {
            jVarI = jVarI.g(dVar);
        }
        if (i5 == 0) {
            throw null;
        }
        x0 s0Var = i5 == 2 ? new s0(jVarI, pVar) : new x0(jVarI, true);
        int iA = h.a(i5);
        if (iA == 0) {
            p.u(pVar, s0Var, s0Var);
        } else if (iA != 1) {
            if (iA == 2) {
                j.W(j.B(s0Var, s0Var, pVar)).f(g.f4412a);
            } else {
                if (iA != 3) {
                    throw new s2.f();
                }
                try {
                    v2.j jVar2 = s0Var.f3357e;
                    Object objC = o3.a.c(jVar2, null);
                    try {
                        h(pVar);
                        Object objE = pVar.e(s0Var, s0Var);
                        o3.a.a(jVar2, objC);
                        if (objE != w2.a.f4952c) {
                            s0Var.f(objE);
                        }
                    } catch (Throwable th) {
                        o3.a.a(jVar2, objC);
                        throw th;
                    }
                } catch (Throwable th2) {
                    s0Var.f(s(th2));
                }
            }
        }
        return s0Var;
    }

    public static int I(float f4, int i4, int i5) {
        return d0.a.b(d0.a.d(i5, Math.round(Color.alpha(i5) * f4)), i4);
    }

    public static List J(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        j.p(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static List K(Object... objArr) {
        return objArr.length > 0 ? b3.k.s0(objArr) : t2.l.f4569c;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x009f A[Catch: RuntimeException -> 0x00a5, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x00a5, blocks: (B:59:0x0099, B:61:0x009f), top: B:72:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x000f  */
    public static y L(Context context, r rVar, boolean z3, boolean z4) {
        int i4;
        Animator animatorLoadAnimator;
        int i5;
        q qVar = rVar.H;
        int i6 = qVar == null ? 0 : qVar.f5210h;
        if (z4) {
            if (z3) {
                if (qVar == null) {
                    i4 = 0;
                } else {
                    i4 = qVar.f5208f;
                }
            } else if (qVar == null) {
                i4 = 0;
            } else {
                i4 = qVar.f5209g;
            }
        } else if (z3) {
            if (qVar == null) {
                i4 = 0;
            } else {
                i4 = qVar.f5206d;
            }
        } else if (qVar == null) {
            i4 = 0;
        } else {
            i4 = qVar.f5207e;
        }
        rVar.H(0, 0, 0, 0);
        ViewGroup viewGroup = rVar.D;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            rVar.D.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = rVar.D;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        if (i4 == 0 && i6 != 0) {
            if (i6 == 4097) {
                i5 = z3 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
            } else if (i6 == 4099) {
                i5 = z3 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
            } else if (i6 != 8194) {
                i5 = -1;
            } else {
                i5 = z3 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
            }
            i4 = i5;
        }
        if (i4 != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(i4));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i4);
                    if (animationLoadAnimation != null) {
                        return new y(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e4) {
                    throw e4;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i4);
                        if (animatorLoadAnimator != null) {
                            return new y(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e5) {
                        if (zEquals) {
                            throw e5;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i4);
                        if (animationLoadAnimation2 != null) {
                            return new y(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i4);
                if (animatorLoadAnimator != null) {
                    return new y(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    public static int M(int i4, Rect rect, Rect rect2) {
        int i5;
        int i6;
        if (i4 == 17) {
            i5 = rect.left;
            i6 = rect2.right;
        } else if (i4 == 33) {
            i5 = rect.top;
            i6 = rect2.bottom;
        } else if (i4 == 66) {
            i5 = rect2.left;
            i6 = rect.right;
        } else {
            if (i4 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i5 = rect2.top;
            i6 = rect.bottom;
        }
        return Math.max(0, i5 - i6);
    }

    public static Typeface N(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, d3.g.e(configuration.fontWeightAdjustment + typeface.getWeight(), 1, 1000), typeface.isItalic());
    }

    public static int O(int i4, Rect rect, Rect rect2) {
        if (i4 != 17) {
            if (i4 != 33) {
                if (i4 != 66) {
                    if (i4 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static v2.j P(v2.h hVar, i iVar) {
        j.q(iVar, "key");
        return j.d(hVar.getKey(), iVar) ? v2.k.f4773c : hVar;
    }

    public static ArrayList Q(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new t2.f(objArr, true));
    }

    public static PorterDuff.Mode U(int i4, PorterDuff.Mode mode) {
        if (i4 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i4 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i4 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i4) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static double V(int i4) {
        int iRound;
        double dMin = Math.min(1.0d, ((double) i4) / 32768.0d) * 1000.0d;
        if (Double.isNaN(dMin)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (dMin > 2.147483647E9d) {
            iRound = Integer.MAX_VALUE;
        } else {
            iRound = dMin < -2.147483648E9d ? Integer.MIN_VALUE : (int) Math.round(dMin);
        }
        return ((double) iRound) / 1000.0d;
    }

    public static byte[] W(InputStream inputStream, int i4) throws IOException {
        byte[] bArr = new byte[i4];
        int i5 = 0;
        while (i5 < i4) {
            int i6 = inputStream.read(bArr, i5, i4 - i5);
            if (i6 < 0) {
                throw new IllegalStateException(x.f("Not enough bytes to read: ", i4));
            }
            i5 += i6;
        }
        return bArr;
    }

    public static byte[] X(FileInputStream fileInputStream, int i4, int i5) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i5];
            byte[] bArr2 = new byte[FileUtils.FileMode.MODE_ISUID];
            int i6 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i6 < i4) {
                int i7 = fileInputStream.read(bArr2);
                if (i7 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i4 + " bytes");
                }
                inflater.setInput(bArr2, 0, i7);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i5 - iInflate);
                    i6 += i7;
                } catch (DataFormatException e4) {
                    throw new IllegalStateException(e4.getMessage());
                }
            }
            if (i6 == i4) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i4 + " actual=" + i6);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static String Y(File file) throws IllegalAccessException, IOException, InvocationTargetException {
        Charset charset = j3.a.f2591a;
        j.q(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strZ0 = j.z0(inputStreamReader);
            k(inputStreamReader, null);
            return strZ0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static long Z(InputStream inputStream, int i4) throws IOException {
        byte[] bArrW = W(inputStream, i4);
        long j4 = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            j4 += ((long) (bArrW[i5] & 255)) << (i5 * 8);
        }
        return j4;
    }

    public static final Object a0(Object obj) {
        return obj instanceof k3.f ? s(((k3.f) obj).f3377a) : obj;
    }

    public static void b0(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        e0.b.h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static TypedValue c0(Context context, int i4) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i4, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static void d(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        j.q(th, "<this>");
        j.q(th2, "exception");
        if (th != th2) {
            Integer num = z2.a.f5375a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = y2.a.f5026a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static boolean d0(Context context, int i4, boolean z3) {
        TypedValue typedValueC0 = c0(context, i4);
        if (typedValueC0 == null || typedValueC0.type != 18) {
            return z3;
        }
        return typedValueC0.data != 0;
    }

    public static void e(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                e0.b.h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                e0.b.h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                e0.b.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static TypedValue e0(Context context, String str, int i4) {
        TypedValue typedValueC0 = c0(context, i4);
        if (typedValueC0 != null) {
            return typedValueC0;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i4)));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public static boolean f(int i4, Rect rect, Rect rect2, Rect rect3) {
        int iM;
        int i5;
        int i6;
        boolean zG = g(i4, rect, rect2);
        if (g(i4, rect, rect3) || !zG) {
            return false;
        }
        if (i4 != 17) {
            if (i4 != 33) {
                if (i4 != 66) {
                    if (i4 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    if (rect.bottom <= rect3.top) {
                        if (i4 != 17 && i4 != 66) {
                            iM = M(i4, rect, rect2);
                            if (i4 != 17) {
                                i5 = rect.left;
                                i6 = rect3.left;
                            } else if (i4 != 33) {
                                i5 = rect.top;
                                i6 = rect3.top;
                            } else if (i4 != 66) {
                                i5 = rect3.right;
                                i6 = rect.right;
                            } else {
                                if (i4 == 130) {
                                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                }
                                i5 = rect3.bottom;
                                i6 = rect.bottom;
                            }
                            if (iM < Math.max(1, i5 - i6)) {
                                return true;
                            }
                            return false;
                        }
                    }
                } else if (rect.right <= rect3.left) {
                    if (i4 != 17) {
                        iM = M(i4, rect, rect2);
                        if (i4 != 17) {
                            i5 = rect.left;
                            i6 = rect3.left;
                        } else if (i4 != 33) {
                            i5 = rect.top;
                            i6 = rect3.top;
                        } else if (i4 != 66) {
                            i5 = rect3.right;
                            i6 = rect.right;
                        } else {
                            if (i4 == 130) {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                            i5 = rect3.bottom;
                            i6 = rect.bottom;
                        }
                        if (iM < Math.max(1, i5 - i6)) {
                            return true;
                        }
                        return false;
                    }
                }
            } else if (rect.top >= rect3.bottom) {
                if (i4 != 17) {
                    iM = M(i4, rect, rect2);
                    if (i4 != 17) {
                        i5 = rect.left;
                        i6 = rect3.left;
                    } else if (i4 != 33) {
                        i5 = rect.top;
                        i6 = rect3.top;
                    } else if (i4 != 66) {
                        i5 = rect3.right;
                        i6 = rect.right;
                    } else {
                        if (i4 == 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i5 = rect3.bottom;
                        i6 = rect.bottom;
                    }
                    if (iM < Math.max(1, i5 - i6)) {
                        return true;
                    }
                    return false;
                }
            }
        } else if (rect.left >= rect3.right) {
            if (i4 != 17) {
                iM = M(i4, rect, rect2);
                if (i4 != 17) {
                    i5 = rect.left;
                    i6 = rect3.left;
                } else if (i4 != 33) {
                    i5 = rect.top;
                    i6 = rect3.top;
                } else if (i4 != 66) {
                    i5 = rect3.right;
                    i6 = rect.right;
                } else {
                    if (i4 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i5 = rect3.bottom;
                    i6 = rect.bottom;
                }
                if (iM < Math.max(1, i5 - i6)) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static void f0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = w0.f3122a;
        boolean zA = e0.a(checkableImageButton);
        boolean z3 = onLongClickListener != null;
        boolean z4 = zA || z3;
        checkableImageButton.setFocusable(z4);
        checkableImageButton.setClickable(zA);
        checkableImageButton.setPressable(zA);
        checkableImageButton.setLongClickable(z3);
        f0.s(checkableImageButton, z4 ? 1 : 2);
    }

    public static boolean g(int i4, Rect rect, Rect rect2) {
        if (i4 != 17) {
            if (i4 != 33) {
                if (i4 != 66) {
                    if (i4 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static Set g0(Object... objArr) {
        int length;
        int length2 = objArr.length;
        t2.n nVar = t2.n.f4571c;
        if (length2 <= 0 || (length = objArr.length) == 0) {
            return nVar;
        }
        if (length == 1) {
            Set setSingleton = Collections.singleton(objArr[0]);
            j.p(setSingleton, "singleton(...)");
            return setSingleton;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(j.f0(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    public static void h(c3.p pVar) {
        if (pVar != null) {
            if (pVar instanceof e) {
                if (((e) pVar).b() == 2) {
                    return;
                }
            } else if (!(pVar instanceof c3.a) && !(pVar instanceof c3.l)) {
                return;
            }
            ClassCastException classCastException = new ClassCastException(pVar.getClass().getName().concat(" cannot be cast to kotlin.jvm.functions.Function2"));
            j.E0(a.class.getName(), classCastException);
            throw classCastException;
        }
    }

    public static void h0(Outline outline, Path path) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            outline.setPath(path);
            return;
        }
        if (i4 >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    public static final void i(v2.j jVar, CancellationException cancellationException) {
        k0 k0Var = (k0) jVar.h(l.f3397d);
        if (k0Var != null) {
            r0 r0Var = (r0) k0Var;
            if (cancellationException == null) {
                cancellationException = new l0(r0Var.o(), null, r0Var);
            }
            r0Var.m(cancellationException);
        }
    }

    public static void i0(View view, g2.g gVar) {
        x1.a aVar = gVar.f2039a.f2018b;
        if (aVar == null || !aVar.f4987a) {
            return;
        }
        float fI = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = w0.f3122a;
            fI += k0.l0.i((View) parent);
        }
        g2.f fVar = gVar.f2039a;
        if (fVar.f2029m != fI) {
            fVar.f2029m = fI;
            gVar.n();
        }
    }

    public static final void j() {
        if (10 <= new c(2, 36, 1).f2132d) {
            return;
        }
        throw new IllegalArgumentException("radix 10 was not in valid range " + new c(2, 36, 1));
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01bb A[Catch: Exception -> 0x01be, TRY_LEAVE, TryCatch #1 {Exception -> 0x01be, blocks: (B:77:0x01b6, B:79:0x01bb), top: B:97:0x01b6 }] */
    public static String j0(AmProjectActivity amProjectActivity, String str, List list, String str2) throws Throwable {
        long j4;
        int iDequeueInputBuffer;
        AmProjectActivity amProjectActivity2 = amProjectActivity;
        String str3 = str;
        j.q(amProjectActivity2, "ctx");
        j.q(str3, "draftFolderId");
        j.q(str2, "xml");
        String strG = j.G(amProjectActivity, str);
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (true) {
            MediaCodec mediaCodec = null;
            if (!it.hasNext()) {
                NativeInjectorEngine nativeInjectorEngine = NativeInjectorEngine.f1208a;
                String string = jSONArray.toString();
                j.p(string, "toString(...)");
                if (nativeInjectorEngine.suntikSoundManual(str2, strG, string)) {
                    return null;
                }
                return "Gagal menulis JSON draft";
            }
            p2.l0 l0Var = (p2.l0) it.next();
            if (new File(l0Var.f4091b).exists()) {
                String str4 = l0Var.f4091b;
                String strD0 = j.D0(str3, str4, amProjectActivity2);
                if (strD0 == null) {
                    return "Gagal menyalin file sound";
                }
                JSONObject jSONObjectPut = new JSONObject().put("path", strD0).put("name", l0Var.f4090a).put("durMs", l0Var.f4094e).put("startMs", l0Var.f4092c).put("endMs", l0Var.f4093d);
                JSONArray jSONArray2 = new JSONArray();
                MediaExtractor mediaExtractor = new MediaExtractor();
                try {
                    mediaExtractor.setDataSource(str4);
                    int trackCount = mediaExtractor.getTrackCount();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= trackCount) {
                            i4 = -1;
                            break;
                        }
                        String string2 = mediaExtractor.getTrackFormat(i4).getString("mime");
                        if (string2 != null && j3.m.U0(string2, "audio/")) {
                            break;
                        }
                        i4++;
                    }
                    if (i4 >= 0) {
                        mediaExtractor.selectTrack(i4);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(i4);
                        j.p(trackFormat, "getTrackFormat(...)");
                        String string3 = trackFormat.getString("mime");
                        if (string3 != null) {
                            int iMax = Math.max(1, (trackFormat.getInteger("sample-rate") * trackFormat.getInteger("channel-count")) / 50);
                            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string3);
                            try {
                                mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                                mediaCodecCreateDecoderByType.start();
                                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                boolean z3 = false;
                                int i5 = 0;
                                boolean z4 = false;
                                int i6 = 0;
                                while (!z3) {
                                    if (z4 || (iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(10000L)) < 0) {
                                        j4 = 10000;
                                    } else {
                                        ByteBuffer inputBuffer = mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer);
                                        int sampleData = inputBuffer != null ? mediaExtractor.readSampleData(inputBuffer, 0) : -1;
                                        if (sampleData < 0) {
                                            j4 = 10000;
                                            mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                            z4 = true;
                                        } else {
                                            j4 = 10000;
                                            mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor.getSampleTime(), 0);
                                            mediaExtractor.advance();
                                        }
                                    }
                                    int iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, j4);
                                    if (iDequeueOutputBuffer >= 0) {
                                        ByteBuffer outputBuffer = mediaCodecCreateDecoderByType.getOutputBuffer(iDequeueOutputBuffer);
                                        if (outputBuffer != null && bufferInfo.size > 0) {
                                            outputBuffer.position(bufferInfo.offset);
                                            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                            ShortBuffer shortBufferAsShortBuffer = outputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                                            int i7 = i6;
                                            while (shortBufferAsShortBuffer.hasRemaining()) {
                                                int iAbs = Math.abs((int) shortBufferAsShortBuffer.get());
                                                if (iAbs > i7) {
                                                    i7 = iAbs;
                                                }
                                                int i8 = i5 + 1;
                                                if (i8 >= iMax) {
                                                    jSONArray2.put(V(i7));
                                                    i7 = 0;
                                                    i5 = 0;
                                                } else {
                                                    i5 = i8;
                                                }
                                            }
                                            i6 = i7;
                                        }
                                        mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        if ((bufferInfo.flags & 4) != 0) {
                                            z3 = true;
                                        }
                                    }
                                }
                                if (i5 > 0) {
                                    jSONArray2.put(V(i6));
                                }
                                try {
                                    mediaCodecCreateDecoderByType.stop();
                                    mediaCodecCreateDecoderByType.release();
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                mediaCodec = mediaCodecCreateDecoderByType;
                                if (mediaCodec != null) {
                                    mediaCodec.stop();
                                }
                                if (mediaCodec != null) {
                                    mediaCodec.release();
                                }
                            } catch (Throwable th) {
                                th = th;
                                mediaCodec = mediaCodecCreateDecoderByType;
                                if (mediaCodec != null) {
                                    try {
                                        mediaCodec.stop();
                                        if (mediaCodec != null) {
                                            mediaCodec.release();
                                        }
                                    } catch (Exception unused3) {
                                        mediaExtractor.release();
                                        throw th;
                                    }
                                } else if (mediaCodec != null) {
                                    mediaCodec.release();
                                }
                                mediaExtractor.release();
                                throw th;
                            }
                        }
                    }
                } catch (Exception unused4) {
                } catch (Throwable th2) {
                    th = th2;
                }
                mediaExtractor.release();
                jSONArray.put(jSONObjectPut.put("wave", jSONArray2));
            }
            amProjectActivity2 = amProjectActivity;
            str3 = str;
        }
    }

    public static final void k(Closeable closeable, Throwable th) throws IllegalAccessException, IOException, InvocationTargetException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                d(th, th2);
            }
        }
    }

    public static void k0(ViewGroup viewGroup, boolean z3) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z3);
        } else if (f1349a) {
            try {
                viewGroup.suppressLayout(z3);
            } catch (NoSuchMethodError unused) {
                f1349a = false;
            }
        }
    }

    public static float l(float f4, float f5, float f6) {
        if (f5 <= f6) {
            if (f4 < f5) {
                return f5;
            }
            return f4 > f6 ? f6 : f4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f6 + " is less than minimum " + f5 + '.');
    }

    public static void l0() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static int m(int i4, int i5, int i6) {
        if (i5 <= i6) {
            if (i4 < i5) {
                return i5;
            }
            return i4 > i6 ? i6 : i4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i6 + " is less than minimum " + i5 + '.');
    }

    public static final void m0(Object obj) {
        if (obj instanceof s2.b) {
            throw ((s2.b) obj).f4406c;
        }
    }

    public static List n(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList == null) {
            return arrayList2;
        }
        if (arrayList2 == null) {
            return arrayList;
        }
        p.c cVar = new p.c(arrayList2.size() + arrayList.size());
        cVar.addAll(arrayList);
        cVar.addAll(arrayList2);
        return new ArrayList(cVar);
    }

    public static c n0(int i4, int i5) {
        if (i5 > Integer.MIN_VALUE) {
            return new c(i4, i5 - 1, 1);
        }
        c cVar = c.f2138f;
        return c.f2138f;
    }

    public static byte[] o(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static final Object o0(k kVar, c3.p pVar, v2.e eVar) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        v2.j jVarD = eVar.d();
        Boolean bool = Boolean.FALSE;
        kVar.getClass();
        v2.j jVarG = !Boolean.valueOf(bool.booleanValue()).booleanValue() ? jVarD.g(kVar) : j.I(jVarD, kVar, false);
        k0 k0Var = (k0) jVarG.h(l.f3397d);
        if (k0Var != null && !k0Var.a()) {
            throw ((r0) k0Var).t();
        }
        if (jVarG == jVarD) {
            o3.q qVar = new o3.q(eVar, jVarG);
            return p.v(qVar, qVar, pVar);
        }
        f fVar = f.f4771c;
        if (j.d(jVarG.h(fVar), jVarD.h(fVar))) {
            f1 f1Var = new f1(eVar, jVarG);
            v2.j jVar = f1Var.f3357e;
            Object objC = o3.a.c(jVar, null);
            try {
                return p.v(f1Var, f1Var, pVar);
            } finally {
                o3.a.a(jVar, objC);
            }
        }
        t tVar = new t(eVar, jVarG);
        p.u(pVar, tVar, tVar);
        do {
            atomicIntegerFieldUpdater = t.f3435g;
            int i4 = atomicIntegerFieldUpdater.get(tVar);
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                Object objY = p.y(tVar.z());
                if (objY instanceof k3.f) {
                    throw ((k3.f) objY).f3377a;
                }
                return objY;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(tVar, 0, 1));
        return w2.a.f4952c;
    }

    public static ImageView.ScaleType p(int i4) {
        if (i4 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i4 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i4 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i4 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i4 != 5) {
            return i4 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    public static void p0(File file, String str) throws IllegalAccessException, IOException, InvocationTargetException {
        Charset charset = j3.a.f2591a;
        j.q(str, "text");
        j.q(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        j.p(bytes, "getBytes(...)");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bytes);
            k(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static j q(int i4) {
        if (i4 != 0) {
            return i4 != 1 ? new g2.i() : new g2.d();
        }
        return new g2.i();
    }

    public static void q0(ByteArrayOutputStream byteArrayOutputStream, long j4, int i4) throws IOException {
        byte[] bArr = new byte[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            bArr[i5] = (byte) ((j4 >> (i5 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static g2.e r() {
        return new g2.e(0);
    }

    public static void r0(ByteArrayOutputStream byteArrayOutputStream, int i4) throws IOException {
        q0(byteArrayOutputStream, i4, 2);
    }

    public static final s2.b s(Throwable th) {
        j.q(th, "exception");
        return new s2.b(th);
    }

    public static final boolean u(char c4, char c5, boolean z3) {
        if (c4 == c5) {
            return true;
        }
        if (!z3) {
            return false;
        }
        char upperCase = Character.toUpperCase(c4);
        char upperCase2 = Character.toUpperCase(c5);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static v2.h v(v2.h hVar, i iVar) {
        j.q(iVar, "key");
        if (j.d(hVar.getKey(), iVar)) {
            return hVar;
        }
        return null;
    }

    public static int w(Context context, int i4, int i5) {
        Integer numValueOf;
        int iA;
        TypedValue typedValueC0 = c0(context, i4);
        if (typedValueC0 != null) {
            int i6 = typedValueC0.resourceId;
            if (i6 != 0) {
                Object obj = b0.e.f632a;
                iA = b0.d.a(context, i6);
            } else {
                iA = typedValueC0.data;
            }
            numValueOf = Integer.valueOf(iA);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i5;
    }

    public static int x(View view, int i4) {
        Context context = view.getContext();
        TypedValue typedValueE0 = e0(view.getContext(), view.getClass().getCanonicalName(), i4);
        int i5 = typedValueE0.resourceId;
        if (i5 == 0) {
            return typedValueE0.data;
        }
        Object obj = b0.e.f632a;
        return b0.d.a(context, i5);
    }

    public static ColorStateList y(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !l0.h.g(drawable)) {
            return null;
        }
        return l0.h.b(drawable).getColorStateList();
    }

    public static final Class z(h3.b bVar) {
        j.q(bVar, "<this>");
        Class clsA = ((d3.c) bVar).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    public d.a B(o oVar, Object obj) {
        j.q(oVar, "context");
        return null;
    }

    public abstract void R(Throwable th);

    public abstract void S(i.h hVar);

    public abstract Object T(int i4, Intent intent);

    @Override // k0.k1
    public void b(View view) {
    }

    @Override // k0.k1
    public void c() {
    }

    public abstract Intent t(o oVar, Object obj);
}
