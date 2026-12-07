package c0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.util.ArrayList;
import k.a0;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Shader f716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f718c;

    public d(Shader shader, ColorStateList colorStateList, int i4) {
        this.f716a = shader;
        this.f717b = colorStateList;
        this.f718c = i4;
    }

    public static d a(Resources resources, int i4, Resources.Theme theme) {
        int next;
        float f4;
        float f5;
        int i5;
        Shader radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i4);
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
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = c.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new d(null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayS = d3.g.s(resources, theme, attributeSetAsAttributeSet, z.a.f5030d);
        float f6 = !d3.g.q(xml, "startX") ? 0.0f : typedArrayS.getFloat(8, 0.0f);
        float f7 = !d3.g.q(xml, "startY") ? 0.0f : typedArrayS.getFloat(9, 0.0f);
        float f8 = !d3.g.q(xml, "endX") ? 0.0f : typedArrayS.getFloat(10, 0.0f);
        float f9 = !d3.g.q(xml, "endY") ? 0.0f : typedArrayS.getFloat(11, 0.0f);
        float f10 = !d3.g.q(xml, "centerX") ? 0.0f : typedArrayS.getFloat(3, 0.0f);
        float f11 = !d3.g.q(xml, "centerY") ? 0.0f : typedArrayS.getFloat(4, 0.0f);
        int i6 = !d3.g.q(xml, "type") ? 0 : typedArrayS.getInt(2, 0);
        int color = !d3.g.q(xml, "startColor") ? 0 : typedArrayS.getColor(0, 0);
        boolean zQ = d3.g.q(xml, "centerColor");
        int color2 = !d3.g.q(xml, "centerColor") ? 0 : typedArrayS.getColor(7, 0);
        int color3 = !d3.g.q(xml, "endColor") ? 0 : typedArrayS.getColor(1, 0);
        int i7 = !d3.g.q(xml, "tileMode") ? 0 : typedArrayS.getInt(6, 0);
        float f12 = !d3.g.q(xml, "gradientRadius") ? 0.0f : typedArrayS.getFloat(5, 0.0f);
        typedArrayS.recycle();
        int depth = xml.getDepth() + 1;
        float f13 = f12;
        ArrayList arrayList = new ArrayList(20);
        float f14 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f4 = f8;
            if (next2 == 1) {
                f5 = f7;
                break;
            }
            int depth2 = xml.getDepth();
            f5 = f7;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayS2 = d3.g.s(resources, theme, attributeSetAsAttributeSet, z.a.f5031e);
                boolean zHasValue = typedArrayS2.hasValue(0);
                boolean zHasValue2 = typedArrayS2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayS2.getColor(0, 0);
                float f15 = typedArrayS2.getFloat(1, 0.0f);
                typedArrayS2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f15));
            }
            f8 = f4;
            f7 = f5;
        }
        a0 a0Var = arrayList2.size() > 0 ? new a0(arrayList2, arrayList) : null;
        if (a0Var == null) {
            a0Var = zQ ? new a0(color, color2, color3) : new a0(color, color3);
        }
        if (i6 == 1) {
            float f16 = f10;
            float f17 = f11;
            i5 = 0;
            if (f13 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr = (int[]) a0Var.f2619b;
            float[] fArr = (float[]) a0Var.f2620c;
            if (i7 != 1) {
                tileMode = i7 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f16, f17, f13, iArr, fArr, tileMode);
        } else if (i6 != 2) {
            int[] iArr2 = (int[]) a0Var.f2619b;
            float[] fArr2 = (float[]) a0Var.f2620c;
            if (i7 != 1) {
                tileMode2 = i7 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            i5 = 0;
            radialGradient = new LinearGradient(f6, f5, f4, f14, iArr2, fArr2, tileMode2);
        } else {
            i5 = 0;
            radialGradient = new SweepGradient(f10, f11, (int[]) a0Var.f2619b, (float[]) a0Var.f2620c);
        }
        return new d(radialGradient, null, i5);
    }

    public final boolean b() {
        ColorStateList colorStateList;
        return this.f716a == null && (colorStateList = this.f717b) != null && colorStateList.isStateful();
    }
}
