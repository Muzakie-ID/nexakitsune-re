package k1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import top.niunaijun.blackbox.utils.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public final class p extends g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PorterDuff.Mode f3223j = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f3224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f3225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorFilter f3226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f3229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f3230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f3231i;

    public p() {
        this.f3228f = true;
        this.f3229g = new float[9];
        this.f3230h = new Matrix();
        this.f3231i = new Rect();
        n nVar = new n();
        nVar.f3212c = null;
        nVar.f3213d = f3223j;
        nVar.f3211b = new m();
        this.f3224b = nVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f3166a;
        if (drawable == null) {
            return false;
        }
        e0.b.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f3231i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f3226d;
        if (colorFilter == null) {
            colorFilter = this.f3225c;
        }
        Matrix matrix = this.f3230h;
        canvas.getMatrix(matrix);
        float[] fArr = this.f3229g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(FileUtils.FileMode.MODE_ISUID, iWidth);
        int iMin2 = Math.min(FileUtils.FileMode.MODE_ISUID, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && e0.c.a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        n nVar = this.f3224b;
        Bitmap bitmap = nVar.f3215f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != nVar.f3215f.getHeight()) {
            nVar.f3215f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            nVar.f3220k = true;
        }
        if (this.f3228f) {
            n nVar2 = this.f3224b;
            if (nVar2.f3220k || nVar2.f3216g != nVar2.f3212c || nVar2.f3217h != nVar2.f3213d || nVar2.f3219j != nVar2.f3214e || nVar2.f3218i != nVar2.f3211b.getRootAlpha()) {
                n nVar3 = this.f3224b;
                nVar3.f3215f.eraseColor(0);
                Canvas canvas2 = new Canvas(nVar3.f3215f);
                m mVar = nVar3.f3211b;
                mVar.a(mVar.f3201g, m.f3194p, canvas2, iMin, iMin2);
                n nVar4 = this.f3224b;
                nVar4.f3216g = nVar4.f3212c;
                nVar4.f3217h = nVar4.f3213d;
                nVar4.f3218i = nVar4.f3211b.getRootAlpha();
                nVar4.f3219j = nVar4.f3214e;
                nVar4.f3220k = false;
            }
        } else {
            n nVar5 = this.f3224b;
            nVar5.f3215f.eraseColor(0);
            Canvas canvas3 = new Canvas(nVar5.f3215f);
            m mVar2 = nVar5.f3211b;
            mVar2.a(mVar2.f3201g, m.f3194p, canvas3, iMin, iMin2);
        }
        n nVar6 = this.f3224b;
        if (nVar6.f3211b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (nVar6.f3221l == null) {
                Paint paint2 = new Paint();
                nVar6.f3221l = paint2;
                paint2.setFilterBitmap(true);
            }
            nVar6.f3221l.setAlpha(nVar6.f3211b.getRootAlpha());
            nVar6.f3221l.setColorFilter(colorFilter);
            paint = nVar6.f3221l;
        }
        canvas.drawBitmap(nVar6.f3215f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f3166a;
        return drawable != null ? e0.a.a(drawable) : this.f3224b.f3211b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f3166a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f3224b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f3166a;
        return drawable != null ? e0.b.c(drawable) : this.f3226d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f3166a != null && Build.VERSION.SDK_INT >= 24) {
            return new o(this.f3166a.getConstantState());
        }
        this.f3224b.f3210a = getChangingConfigurations();
        return this.f3224b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f3166a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f3224b.f3211b.f3203i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f3166a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f3224b.f3211b.f3202h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        m mVar;
        int i4;
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        Paint.Join join;
        Paint.Cap cap;
        Paint.Join join2;
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            e0.b.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        n nVar = this.f3224b;
        nVar.f3211b = new m();
        TypedArray typedArrayS = d3.g.s(resources, theme, attributeSet, a.f3141a);
        n nVar2 = this.f3224b;
        m mVar2 = nVar2.f3211b;
        int i7 = !d3.g.q(xmlPullParser, "tintMode") ? -1 : typedArrayS.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i8 = 3;
        if (i7 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i7 != 5) {
            if (i7 != 9) {
                switch (i7) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        nVar2.f3213d = mode;
        int i9 = 1;
        ColorStateList colorStateListA = null;
        boolean z5 = false;
        if (d3.g.q(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayS.getValue(1, typedValue);
            int i10 = typedValue.type;
            if (i10 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i10 < 28 || i10 > 31) {
                Resources resources2 = typedArrayS.getResources();
                int resourceId = typedArrayS.getResourceId(1, 0);
                ThreadLocal threadLocal = c0.c.f715a;
                try {
                    colorStateListA = c0.c.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e4) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e4);
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            nVar2.f3212c = colorStateList;
        }
        boolean z6 = nVar2.f3214e;
        if (d3.g.q(xmlPullParser, "autoMirrored")) {
            z6 = typedArrayS.getBoolean(5, z6);
        }
        nVar2.f3214e = z6;
        float f4 = mVar2.f3204j;
        if (d3.g.q(xmlPullParser, "viewportWidth")) {
            f4 = typedArrayS.getFloat(7, f4);
        }
        mVar2.f3204j = f4;
        float f5 = mVar2.f3205k;
        if (d3.g.q(xmlPullParser, "viewportHeight")) {
            f5 = typedArrayS.getFloat(8, f5);
        }
        mVar2.f3205k = f5;
        if (mVar2.f3204j <= 0.0f) {
            throw new XmlPullParserException(typedArrayS.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f5 <= 0.0f) {
            throw new XmlPullParserException(typedArrayS.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        mVar2.f3202h = typedArrayS.getDimension(3, mVar2.f3202h);
        float dimension = typedArrayS.getDimension(2, mVar2.f3203i);
        mVar2.f3203i = dimension;
        if (mVar2.f3202h <= 0.0f) {
            throw new XmlPullParserException(typedArrayS.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayS.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = mVar2.getAlpha();
        if (d3.g.q(xmlPullParser, "alpha")) {
            alpha = typedArrayS.getFloat(4, alpha);
        }
        mVar2.setAlpha(alpha);
        String string = typedArrayS.getString(0);
        if (string != null) {
            mVar2.f3207m = string;
            mVar2.f3209o.put(string, mVar2);
        }
        typedArrayS.recycle();
        nVar.f3210a = getChangingConfigurations();
        nVar.f3220k = true;
        n nVar3 = this.f3224b;
        m mVar3 = nVar3.f3211b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(mVar3.f3201g);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z7 = true;
        while (eventType != i9 && (xmlPullParser.getDepth() >= depth || eventType != i8)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                j jVar = (j) arrayDeque.peek();
                boolean zEquals = "path".equals(name);
                i4 = depth;
                p.b bVar = mVar3.f3209o;
                if (zEquals) {
                    i iVar = new i();
                    iVar.f3168f = 0.0f;
                    iVar.f3170h = 1.0f;
                    iVar.f3171i = 1.0f;
                    iVar.f3172j = 0.0f;
                    iVar.f3173k = 1.0f;
                    iVar.f3174l = 0.0f;
                    Paint.Cap cap2 = Paint.Cap.BUTT;
                    iVar.f3175m = cap2;
                    Paint.Join join3 = Paint.Join.MITER;
                    iVar.f3176n = join3;
                    mVar = mVar3;
                    iVar.f3177o = 4.0f;
                    TypedArray typedArrayS2 = d3.g.s(resources, theme, attributeSet, a.f3143c);
                    if (d3.g.q(xmlPullParser, "pathData")) {
                        String string2 = typedArrayS2.getString(0);
                        if (string2 != null) {
                            iVar.f3191b = string2;
                        }
                        String string3 = typedArrayS2.getString(2);
                        if (string3 != null) {
                            iVar.f3190a = k3.p.d(string3);
                        }
                        iVar.f3169g = d3.g.k(typedArrayS2, xmlPullParser, theme, "fillColor", 1);
                        float f6 = iVar.f3171i;
                        if (d3.g.q(xmlPullParser, "fillAlpha")) {
                            f6 = typedArrayS2.getFloat(12, f6);
                        }
                        iVar.f3171i = f6;
                        int i11 = !d3.g.q(xmlPullParser, "strokeLineCap") ? -1 : typedArrayS2.getInt(8, -1);
                        Paint.Cap cap3 = iVar.f3175m;
                        if (i11 != 0) {
                            join = join3;
                            if (i11 != 1) {
                                cap = i11 != 2 ? cap3 : Paint.Cap.SQUARE;
                            } else {
                                cap = Paint.Cap.ROUND;
                            }
                        } else {
                            join = join3;
                            cap = cap2;
                        }
                        iVar.f3175m = cap;
                        int i12 = !d3.g.q(xmlPullParser, "strokeLineJoin") ? -1 : typedArrayS2.getInt(9, -1);
                        Paint.Join join4 = iVar.f3176n;
                        if (i12 == 0) {
                            join2 = join;
                        } else if (i12 != 1) {
                            join2 = i12 != 2 ? join4 : Paint.Join.BEVEL;
                        } else {
                            join2 = Paint.Join.ROUND;
                        }
                        iVar.f3176n = join2;
                        float f7 = iVar.f3177o;
                        if (d3.g.q(xmlPullParser, "strokeMiterLimit")) {
                            f7 = typedArrayS2.getFloat(10, f7);
                        }
                        iVar.f3177o = f7;
                        iVar.f3167e = d3.g.k(typedArrayS2, xmlPullParser, theme, "strokeColor", 3);
                        float f8 = iVar.f3170h;
                        if (d3.g.q(xmlPullParser, "strokeAlpha")) {
                            f8 = typedArrayS2.getFloat(11, f8);
                        }
                        iVar.f3170h = f8;
                        float f9 = iVar.f3168f;
                        if (d3.g.q(xmlPullParser, "strokeWidth")) {
                            f9 = typedArrayS2.getFloat(4, f9);
                        }
                        iVar.f3168f = f9;
                        float f10 = iVar.f3173k;
                        if (d3.g.q(xmlPullParser, "trimPathEnd")) {
                            f10 = typedArrayS2.getFloat(6, f10);
                        }
                        iVar.f3173k = f10;
                        float f11 = iVar.f3174l;
                        if (d3.g.q(xmlPullParser, "trimPathOffset")) {
                            f11 = typedArrayS2.getFloat(7, f11);
                        }
                        iVar.f3174l = f11;
                        float f12 = iVar.f3172j;
                        if (d3.g.q(xmlPullParser, "trimPathStart")) {
                            f12 = typedArrayS2.getFloat(5, f12);
                        }
                        iVar.f3172j = f12;
                        int i13 = iVar.f3192c;
                        if (d3.g.q(xmlPullParser, "fillType")) {
                            i13 = typedArrayS2.getInt(13, i13);
                        }
                        iVar.f3192c = i13;
                    }
                    typedArrayS2.recycle();
                    jVar.f3179b.add(iVar);
                    if (iVar.getPathName() != null) {
                        bVar.put(iVar.getPathName(), iVar);
                    }
                    nVar3.f3210a |= iVar.f3193d;
                    z4 = false;
                    i5 = 1;
                    z7 = false;
                } else {
                    mVar = mVar3;
                    if ("clip-path".equals(name)) {
                        h hVar = new h();
                        if (d3.g.q(xmlPullParser, "pathData")) {
                            TypedArray typedArrayS3 = d3.g.s(resources, theme, attributeSet, a.f3144d);
                            String string4 = typedArrayS3.getString(0);
                            if (string4 != null) {
                                hVar.f3191b = string4;
                            }
                            String string5 = typedArrayS3.getString(1);
                            if (string5 != null) {
                                hVar.f3190a = k3.p.d(string5);
                            }
                            hVar.f3192c = !d3.g.q(xmlPullParser, "fillType") ? 0 : typedArrayS3.getInt(2, 0);
                            typedArrayS3.recycle();
                        }
                        jVar.f3179b.add(hVar);
                        if (hVar.getPathName() != null) {
                            bVar.put(hVar.getPathName(), hVar);
                        }
                        nVar3.f3210a = hVar.f3193d | nVar3.f3210a;
                    } else if ("group".equals(name)) {
                        j jVar2 = new j();
                        TypedArray typedArrayS4 = d3.g.s(resources, theme, attributeSet, a.f3142b);
                        float f13 = jVar2.f3180c;
                        if (d3.g.q(xmlPullParser, "rotation")) {
                            f13 = typedArrayS4.getFloat(5, f13);
                        }
                        jVar2.f3180c = f13;
                        i5 = 1;
                        jVar2.f3181d = typedArrayS4.getFloat(1, jVar2.f3181d);
                        jVar2.f3182e = typedArrayS4.getFloat(2, jVar2.f3182e);
                        float f14 = jVar2.f3183f;
                        if (d3.g.q(xmlPullParser, "scaleX")) {
                            f14 = typedArrayS4.getFloat(3, f14);
                        }
                        jVar2.f3183f = f14;
                        float f15 = jVar2.f3184g;
                        if (d3.g.q(xmlPullParser, "scaleY")) {
                            f15 = typedArrayS4.getFloat(4, f15);
                        }
                        jVar2.f3184g = f15;
                        float f16 = jVar2.f3185h;
                        if (d3.g.q(xmlPullParser, "translateX")) {
                            f16 = typedArrayS4.getFloat(6, f16);
                        }
                        jVar2.f3185h = f16;
                        float f17 = jVar2.f3186i;
                        if (d3.g.q(xmlPullParser, "translateY")) {
                            f17 = typedArrayS4.getFloat(7, f17);
                        }
                        jVar2.f3186i = f17;
                        z4 = false;
                        String string6 = typedArrayS4.getString(0);
                        if (string6 != null) {
                            jVar2.f3189l = string6;
                        }
                        jVar2.c();
                        typedArrayS4.recycle();
                        jVar.f3179b.add(jVar2);
                        arrayDeque.push(jVar2);
                        if (jVar2.getGroupName() != null) {
                            bVar.put(jVar2.getGroupName(), jVar2);
                        }
                        nVar3.f3210a = jVar2.f3188k | nVar3.f3210a;
                    }
                    z4 = false;
                    i5 = 1;
                }
                z3 = z4;
                i6 = 3;
            } else {
                mVar = mVar3;
                i4 = depth;
                i5 = i9;
                z3 = z5;
                i6 = 3;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i8 = i6;
            z5 = z3;
            i9 = i5;
            depth = i4;
            mVar3 = mVar;
        }
        if (z7) {
            throw new XmlPullParserException("no path defined");
        }
        this.f3225c = a(nVar.f3212c, nVar.f3213d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f3166a;
        return drawable != null ? e0.a.d(drawable) : this.f3224b.f3214e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            n nVar = this.f3224b;
            if (nVar != null) {
                m mVar = nVar.f3211b;
                if (mVar.f3208n == null) {
                    mVar.f3208n = Boolean.valueOf(mVar.f3201g.a());
                }
                if (mVar.f3208n.booleanValue() || ((colorStateList = this.f3224b.f3212c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f3227e && super.mutate() == this) {
            n nVar = this.f3224b;
            n nVar2 = new n();
            nVar2.f3212c = null;
            nVar2.f3213d = f3223j;
            if (nVar != null) {
                nVar2.f3210a = nVar.f3210a;
                m mVar = new m(nVar.f3211b);
                nVar2.f3211b = mVar;
                if (nVar.f3211b.f3199e != null) {
                    mVar.f3199e = new Paint(nVar.f3211b.f3199e);
                }
                if (nVar.f3211b.f3198d != null) {
                    nVar2.f3211b.f3198d = new Paint(nVar.f3211b.f3198d);
                }
                nVar2.f3212c = nVar.f3212c;
                nVar2.f3213d = nVar.f3213d;
                nVar2.f3214e = nVar.f3214e;
            }
            this.f3224b = nVar2;
            this.f3227e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z3;
        PorterDuff.Mode mode;
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        n nVar = this.f3224b;
        ColorStateList colorStateList = nVar.f3212c;
        if (colorStateList == null || (mode = nVar.f3213d) == null) {
            z3 = false;
        } else {
            this.f3225c = a(colorStateList, mode);
            invalidateSelf();
            z3 = true;
        }
        m mVar = nVar.f3211b;
        if (mVar.f3208n == null) {
            mVar.f3208n = Boolean.valueOf(mVar.f3201g.a());
        }
        if (mVar.f3208n.booleanValue()) {
            boolean zB = nVar.f3211b.f3201g.b(iArr);
            nVar.f3220k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j4) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j4);
        } else {
            super.scheduleSelf(runnable, j4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.setAlpha(i4);
        } else if (this.f3224b.f3211b.getRootAlpha() != i4) {
            this.f3224b.f3211b.setRootAlpha(i4);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z3) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            e0.a.e(drawable, z3);
        } else {
            this.f3224b.f3214e = z3;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f3226d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i4) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            k3.p.o(drawable, i4);
        } else {
            setTintList(ColorStateList.valueOf(i4));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            e0.b.h(drawable, colorStateList);
            return;
        }
        n nVar = this.f3224b;
        if (nVar.f3212c != colorStateList) {
            nVar.f3212c = colorStateList;
            this.f3225c = a(colorStateList, nVar.f3213d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            e0.b.i(drawable, mode);
            return;
        }
        n nVar = this.f3224b;
        if (nVar.f3213d != mode) {
            nVar.f3213d = mode;
            this.f3225c = a(nVar.f3212c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z4) {
        Drawable drawable = this.f3166a;
        return drawable != null ? drawable.setVisible(z3, z4) : super.setVisible(z3, z4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public p(n nVar) {
        this.f3228f = true;
        this.f3229g = new float[9];
        this.f3230h = new Matrix();
        this.f3231i = new Rect();
        this.f3224b = nVar;
        this.f3225c = a(nVar.f3212c, nVar.f3213d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
