package i;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import j.r;
import java.io.IOException;
import k.u1;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class l extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f2234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f2235f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f2236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f2237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2239d;

    static {
        Class[] clsArr = {Context.class};
        f2234e = clsArr;
        f2235f = clsArr;
    }

    public l(Context context) {
        super(context);
        this.f2238c = context;
        Object[] objArr = {context};
        this.f2236a = objArr;
        this.f2237b = objArr;
    }

    public static Object a(Context context) {
        return (!(context instanceof Activity) && (context instanceof ContextWrapper)) ? a(((ContextWrapper) context).getBaseContext()) : context;
    }

    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i4;
        ColorStateList colorStateList;
        k kVar = new k(this, menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            i4 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z3 = false;
        boolean z4 = false;
        String str = null;
        while (!z3) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i4) {
                if (!z4) {
                    String name2 = xmlResourceParser.getName();
                    boolean zEquals = name2.equals("group");
                    l lVar = kVar.E;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = lVar.f2238c.obtainStyledAttributes(attributeSet, e.a.f1337p);
                        kVar.f2209b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        kVar.f2210c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        kVar.f2211d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        kVar.f2212e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        kVar.f2213f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        kVar.f2214g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        Context context = lVar.f2238c;
                        f.c cVar = new f.c(context, context.obtainStyledAttributes(attributeSet, e.a.f1338q));
                        kVar.f2216i = cVar.r(2, 0);
                        kVar.f2217j = (cVar.p(5, kVar.f2210c) & (-65536)) | (cVar.p(6, kVar.f2211d) & 65535);
                        kVar.f2218k = cVar.t(7);
                        kVar.f2219l = cVar.t(8);
                        kVar.f2220m = cVar.r(0, 0);
                        String strS = cVar.s(9);
                        kVar.f2221n = strS == null ? (char) 0 : strS.charAt(0);
                        kVar.f2222o = cVar.p(16, 4096);
                        String strS2 = cVar.s(10);
                        kVar.f2223p = strS2 == null ? (char) 0 : strS2.charAt(0);
                        kVar.f2224q = cVar.p(20, 4096);
                        if (cVar.u(11)) {
                            kVar.f2225r = cVar.i(11, false) ? 1 : 0;
                        } else {
                            kVar.f2225r = kVar.f2212e;
                        }
                        kVar.f2226s = cVar.i(3, false);
                        kVar.f2227t = cVar.i(4, kVar.f2213f);
                        kVar.f2228u = cVar.i(1, kVar.f2214g);
                        kVar.f2229v = cVar.p(21, -1);
                        kVar.f2232y = cVar.s(12);
                        kVar.f2230w = cVar.r(13, 0);
                        kVar.f2231x = cVar.s(15);
                        String strS3 = cVar.s(14);
                        boolean z5 = strS3 != null;
                        if (z5 && kVar.f2230w == 0 && kVar.f2231x == null) {
                            kVar.f2233z = (r) kVar.a(strS3, f2235f, lVar.f2237b);
                        } else {
                            if (z5) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            kVar.f2233z = null;
                        }
                        kVar.A = cVar.t(17);
                        kVar.B = cVar.t(22);
                        if (cVar.u(19)) {
                            kVar.D = u1.b(cVar.p(19, -1), kVar.D);
                            colorStateList = null;
                        } else {
                            colorStateList = null;
                            kVar.D = null;
                        }
                        if (cVar.u(18)) {
                            kVar.C = cVar.j(18);
                        } else {
                            kVar.C = colorStateList;
                        }
                        cVar.x();
                        kVar.f2215h = false;
                    } else if (name2.equals("menu")) {
                        kVar.f2215h = true;
                        SubMenu subMenuAddSubMenu = kVar.f2208a.addSubMenu(kVar.f2209b, kVar.f2216i, kVar.f2217j, kVar.f2218k);
                        kVar.b(subMenuAddSubMenu.getItem());
                        b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        str = name2;
                        z4 = true;
                    }
                }
                z3 = z3;
            } else if (eventType != 3) {
                z3 = z3;
            } else {
                String name3 = xmlResourceParser.getName();
                if (z4 && name3.equals(str)) {
                    z4 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        kVar.f2209b = 0;
                        kVar.f2210c = 0;
                        kVar.f2211d = 0;
                        kVar.f2212e = 0;
                        kVar.f2213f = true;
                        kVar.f2214g = true;
                    } else if (name3.equals("item")) {
                        if (!kVar.f2215h) {
                            r rVar = kVar.f2233z;
                            if (rVar == null || !rVar.f2482a.hasSubMenu()) {
                                kVar.f2215h = true;
                                kVar.b(kVar.f2208a.add(kVar.f2209b, kVar.f2216i, kVar.f2217j, kVar.f2218k));
                            } else {
                                kVar.f2215h = true;
                                kVar.b(kVar.f2208a.addSubMenu(kVar.f2209b, kVar.f2216i, kVar.f2217j, kVar.f2218k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z3 = true;
                    }
                    z3 = z3;
                }
            }
            eventType = xmlResourceParser.next();
            i4 = 2;
            z3 = z3;
            z4 = z4;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i4, Menu menu) {
        if (!(menu instanceof f0.a)) {
            super.inflate(i4, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f2238c.getResources().getLayout(i4);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e4) {
                    throw new InflateException("Error inflating menu XML", e4);
                }
            } catch (XmlPullParserException e5) {
                throw new InflateException("Error inflating menu XML", e5);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
