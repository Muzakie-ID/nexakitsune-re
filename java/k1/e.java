package k1;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import c0.q;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class e extends g implements Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f3159g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k.d f3162d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f3163e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g.f f3164f = new g.f(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f3160b = new c();

    public e(Context context) {
        this.f3161c = context;
    }

    @Override // k1.g, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            e0.b.a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            return e0.b.b(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        c cVar = this.f3160b;
        cVar.f3153a.draw(canvas);
        if (cVar.f3154b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f3166a;
        return drawable != null ? e0.a.a(drawable) : this.f3160b.f3153a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f3160b.getClass();
        return changingConfigurations | 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f3166a;
        return drawable != null ? e0.b.c(drawable) : this.f3160b.f3153a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f3166a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new d(this.f3166a.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f3166a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f3160b.f3153a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f3166a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f3160b.f3153a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f3166a;
        return drawable != null ? drawable.getOpacity() : this.f3160b.f3153a.getOpacity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws Throwable {
        c cVar;
        XmlResourceParser xmlResourceParser;
        Animator animatorA;
        p pVar;
        int next;
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            e0.b.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            cVar = this.f3160b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayS = d3.g.s(resources, theme, attributeSet, a.f3145e);
                    int resourceId = typedArrayS.getResourceId(0, 0);
                    if (resourceId != 0) {
                        PorterDuff.Mode mode = p.f3223j;
                        if (Build.VERSION.SDK_INT >= 24) {
                            pVar = new p();
                            ThreadLocal threadLocal = q.f741a;
                            pVar.f3166a = c0.j.a(resources, resourceId, theme);
                            new o(pVar.f3166a.getConstantState());
                        } else {
                            try {
                                XmlResourceParser xml = resources.getXml(resourceId);
                                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                                do {
                                    next = xml.next();
                                    if (next == 2) {
                                        break;
                                    }
                                } while (next != 1);
                                if (next != 2) {
                                    throw new XmlPullParserException("No start tag found");
                                }
                                pVar = new p();
                                pVar.inflate(resources, xml, attributeSetAsAttributeSet, theme);
                            } catch (IOException e4) {
                                Log.e("VectorDrawableCompat", "parser error", e4);
                                pVar = null;
                            } catch (XmlPullParserException e5) {
                                Log.e("VectorDrawableCompat", "parser error", e5);
                                pVar = null;
                            }
                        }
                        pVar.f3228f = false;
                        pVar.setCallback(this.f3164f);
                        p pVar2 = cVar.f3153a;
                        if (pVar2 != null) {
                            pVar2.setCallback(null);
                        }
                        cVar.f3153a = pVar;
                    }
                    typedArrayS.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, a.f3146f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f3161c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        if (Build.VERSION.SDK_INT >= 24) {
                            animatorA = AnimatorInflater.loadAnimator(context, resourceId2);
                        } else {
                            Resources resources2 = context.getResources();
                            Resources.Theme theme2 = context.getTheme();
                            try {
                                try {
                                    XmlResourceParser animation = resources2.getAnimation(resourceId2);
                                    try {
                                        animatorA = g2.j.A(context, resources2, theme2, animation, Xml.asAttributeSet(animation), null, 0);
                                        animation.close();
                                    } catch (IOException e6) {
                                        e = e6;
                                        Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException.initCause(e);
                                        throw notFoundException;
                                    } catch (XmlPullParserException e7) {
                                        e = e7;
                                        Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException2.initCause(e);
                                        throw notFoundException2;
                                    } catch (Throwable th) {
                                        th = th;
                                        xmlResourceParser = animation;
                                        if (xmlResourceParser != 0) {
                                            xmlResourceParser.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    xmlResourceParser = context;
                                }
                            } catch (IOException e8) {
                                e = e8;
                            } catch (XmlPullParserException e9) {
                                e = e9;
                            } catch (Throwable th3) {
                                th = th3;
                                xmlResourceParser = 0;
                            }
                        }
                        animatorA.setTarget(cVar.f3153a.f3224b.f3211b.f3209o.getOrDefault(string, null));
                        if (cVar.f3155c == null) {
                            cVar.f3155c = new ArrayList();
                            cVar.f3156d = new p.b();
                        }
                        cVar.f3155c.add(animatorA);
                        cVar.f3156d.put(animatorA, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (cVar.f3154b == null) {
            cVar.f3154b = new AnimatorSet();
        }
        cVar.f3154b.playTogether(cVar.f3155c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f3166a;
        return drawable != null ? e0.a.d(drawable) : this.f3160b.f3153a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f3166a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f3160b.f3154b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f3166a;
        return drawable != null ? drawable.isStateful() : this.f3160b.f3153a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f3160b.f3153a.setBounds(rect);
        }
    }

    @Override // k1.g, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i4) {
        Drawable drawable = this.f3166a;
        return drawable != null ? drawable.setLevel(i4) : this.f3160b.f3153a.setLevel(i4);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f3166a;
        return drawable != null ? drawable.setState(iArr) : this.f3160b.f3153a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.setAlpha(i4);
        } else {
            this.f3160b.f3153a.setAlpha(i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z3) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            e0.a.e(drawable, z3);
        } else {
            this.f3160b.f3153a.setAutoMirrored(z3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f3160b.f3153a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i4) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            k3.p.o(drawable, i4);
        } else {
            this.f3160b.f3153a.setTint(i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            k3.p.p(drawable, colorStateList);
        } else {
            this.f3160b.f3153a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            k3.p.q(drawable, mode);
        } else {
            this.f3160b.f3153a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z4) {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            return drawable.setVisible(z3, z4);
        }
        this.f3160b.f3153a.setVisible(z3, z4);
        return super.setVisible(z3, z4);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        c cVar = this.f3160b;
        if (cVar.f3154b.isStarted()) {
            return;
        }
        cVar.f3154b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f3166a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f3160b.f3154b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws Throwable {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
