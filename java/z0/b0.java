package z0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f5070a;

    public b0(j0 j0Var) {
        this.f5070a = j0Var;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        o0 o0VarF;
        View view2;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        j0 j0Var = this.f5070a;
        if (zEquals) {
            FragmentContainerView fragmentContainerView = new FragmentContainerView(context, attributeSet);
            fragmentContainerView.f474d = true;
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y0.a.f5025b);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
            }
            String string = typedArrayObtainStyledAttributes.getString(1);
            typedArrayObtainStyledAttributes.recycle();
            int id = fragmentContainerView.getId();
            r rVarZ = j0Var.z(id);
            if (classAttribute != null && rVarZ == null) {
                if (id <= 0) {
                    throw new IllegalStateException("FragmentContainerView must have an android:id to add Fragment " + classAttribute + (string != null ? " with tag ".concat(string) : ""));
                }
                e0 e0VarB = j0Var.B();
                context.getClassLoader();
                r rVarA = e0VarB.a(classAttribute);
                rVarA.C = true;
                u uVar = rVarA.f5244s;
                if ((uVar == null ? null : uVar.f5262f) != null) {
                    rVarA.C = true;
                }
                a aVar = new a(j0Var);
                aVar.f5046o = true;
                rVarA.D = fragmentContainerView;
                aVar.e(fragmentContainerView.getId(), rVarA, string, 1);
                if (aVar.f5038g) {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                j0 j0Var2 = aVar.f5047p;
                if (j0Var2.f5137p != null && !j0Var2.C) {
                    j0Var2.w(true);
                    aVar.a(j0Var2.E, j0Var2.F);
                    j0Var2.f5123b = true;
                    try {
                        j0Var2.N(j0Var2.E, j0Var2.F);
                        j0Var2.d();
                        j0Var2.Y();
                        j0Var2.t();
                        j0Var2.f5124c.f5201b.values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        j0Var2.d();
                        throw th;
                    }
                }
            }
            for (o0 o0Var : j0Var.f5124c.d()) {
                r rVar = o0Var.f5192c;
                if (rVar.f5248w == fragmentContainerView.getId() && (view2 = rVar.E) != null && view2.getParent() == null) {
                    rVar.D = fragmentContainerView;
                    o0Var.b();
                }
            }
            return fragmentContainerView;
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, y0.a.f5024a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes2.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(1, -1);
        String string2 = typedArrayObtainStyledAttributes2.getString(2);
        typedArrayObtainStyledAttributes2.recycle();
        if (attributeValue == null) {
            return null;
        }
        try {
            if (r.class.isAssignableFrom(e0.b(context.getClassLoader(), attributeValue))) {
                int id2 = view != null ? view.getId() : 0;
                if (id2 == -1 && resourceId == -1 && string2 == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                r rVarZ2 = resourceId != -1 ? j0Var.z(resourceId) : null;
                if (rVarZ2 == null && string2 != null) {
                    p0 p0Var = j0Var.f5124c;
                    ArrayList arrayList = p0Var.f5200a;
                    int size = arrayList.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            r rVar2 = (r) arrayList.get(size);
                            if (rVar2 != null && string2.equals(rVar2.f5249x)) {
                                rVarZ2 = rVar2;
                                break;
                            }
                            size--;
                        } else {
                            Iterator it = p0Var.f5201b.values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    rVarZ2 = null;
                                    break;
                                }
                                o0 o0Var2 = (o0) it.next();
                                if (o0Var2 != null) {
                                    r rVar3 = o0Var2.f5192c;
                                    if (string2.equals(rVar3.f5249x)) {
                                        rVarZ2 = rVar3;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                if (rVarZ2 == null && id2 != -1) {
                    rVarZ2 = j0Var.z(id2);
                }
                if (rVarZ2 == null) {
                    e0 e0VarB2 = j0Var.B();
                    context.getClassLoader();
                    rVarZ2 = e0VarB2.a(attributeValue);
                    rVarZ2.f5238m = true;
                    rVarZ2.f5247v = resourceId != 0 ? resourceId : id2;
                    rVarZ2.f5248w = id2;
                    rVarZ2.f5249x = string2;
                    rVarZ2.f5239n = true;
                    rVarZ2.f5243r = j0Var;
                    u uVar2 = j0Var.f5137p;
                    rVarZ2.f5244s = uVar2;
                    Context context2 = uVar2.f5263g;
                    rVarZ2.C = true;
                    if ((uVar2 == null ? null : uVar2.f5262f) != null) {
                        rVarZ2.C = true;
                    }
                    o0VarF = j0Var.a(rVarZ2);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Fragment " + rVarZ2 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else {
                    if (rVarZ2.f5239n) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string2 + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                    }
                    rVarZ2.f5239n = true;
                    rVarZ2.f5243r = j0Var;
                    u uVar3 = j0Var.f5137p;
                    rVarZ2.f5244s = uVar3;
                    Context context3 = uVar3.f5263g;
                    rVarZ2.C = true;
                    if ((uVar3 == null ? null : uVar3.f5262f) != null) {
                        rVarZ2.C = true;
                    }
                    o0VarF = j0Var.f(rVarZ2);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Retained Fragment " + rVarZ2 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                }
                rVarZ2.D = (ViewGroup) view;
                o0VarF.k();
                o0VarF.j();
                View view3 = rVarZ2.E;
                if (view3 == null) {
                    throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
                }
                if (resourceId != 0) {
                    view3.setId(resourceId);
                }
                if (rVarZ2.E.getTag() == null) {
                    rVarZ2.E.setTag(string2);
                }
                rVarZ2.E.addOnAttachStateChangeListener(new a0(this, o0VarF));
                return rVarZ2.E;
            }
        } catch (ClassNotFoundException unused) {
        }
        return null;
    }
}
