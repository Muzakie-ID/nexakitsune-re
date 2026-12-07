package j1;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.HashMap;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class i extends r {
    public static final String[] A = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2532z;

    public i(int i4) {
        this.f2532z = 3;
        if ((i4 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f2532z = i4;
    }

    public static void H(y yVar) {
        int visibility = yVar.f2586b.getVisibility();
        HashMap map = yVar.f2585a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = yVar.f2586b;
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static h0 J(y yVar, y yVar2) {
        h0 h0Var = new h0();
        h0Var.f2526a = false;
        h0Var.f2527b = false;
        if (yVar != null) {
            HashMap map = yVar.f2585a;
            if (map.containsKey("android:visibility:visibility")) {
                h0Var.f2528c = ((Integer) map.get("android:visibility:visibility")).intValue();
                h0Var.f2530e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                h0Var.f2528c = -1;
                h0Var.f2530e = null;
            }
        } else {
            h0Var.f2528c = -1;
            h0Var.f2530e = null;
        }
        if (yVar2 != null) {
            HashMap map2 = yVar2.f2585a;
            if (map2.containsKey("android:visibility:visibility")) {
                h0Var.f2529d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                h0Var.f2531f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                h0Var.f2529d = -1;
                h0Var.f2531f = null;
            }
        } else {
            h0Var.f2529d = -1;
            h0Var.f2531f = null;
        }
        if (yVar != null && yVar2 != null) {
            int i4 = h0Var.f2528c;
            int i5 = h0Var.f2529d;
            if (i4 != i5 || h0Var.f2530e != h0Var.f2531f) {
                if (i4 != i5) {
                    if (i4 == 0) {
                        h0Var.f2527b = false;
                        h0Var.f2526a = true;
                    } else if (i5 == 0) {
                        h0Var.f2527b = true;
                        h0Var.f2526a = true;
                    }
                } else if (h0Var.f2531f == null) {
                    h0Var.f2527b = false;
                    h0Var.f2526a = true;
                } else if (h0Var.f2530e == null) {
                    h0Var.f2527b = true;
                    h0Var.f2526a = true;
                }
            }
        } else if (yVar == null && h0Var.f2529d == 0) {
            h0Var.f2527b = true;
            h0Var.f2526a = true;
        } else if (yVar2 == null && h0Var.f2528c == 0) {
            h0Var.f2527b = false;
            h0Var.f2526a = true;
        }
        return h0Var;
    }

    public final ObjectAnimator I(View view, float f4, float f5) {
        if (f4 == f5) {
            return null;
        }
        z.f2588a.e(view, f4);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, z.f2589b, f5);
        objectAnimatorOfFloat.addListener(new f1.n(view));
        a(new h(this, 0, view));
        return objectAnimatorOfFloat;
    }

    @Override // j1.r
    public final void d(y yVar) {
        H(yVar);
    }

    @Override // j1.r
    public final void g(y yVar) {
        H(yVar);
        yVar.f2585a.put("android:fade:transitionAlpha", Float.valueOf(z.f2588a.d(yVar.f2586b)));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00be  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x0136  */
    /* JADX WARN: Code duplicated, block: B:65:0x0140  */
    /* JADX WARN: Code duplicated, block: B:68:0x0147 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x0172  */
    /* JADX WARN: Code duplicated, block: B:75:0x018a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:88:0x0213  */
    /* JADX WARN: Code duplicated, block: B:90:0x0223  */
    /* JADX WARN: Code duplicated, block: B:93:0x022a  */
    @Override // j1.r
    public final Animator k(ViewGroup viewGroup, y yVar, y yVar2) {
        boolean z3;
        View view;
        int i4;
        Object obj;
        View view2;
        float f4;
        View view3;
        int id;
        ImageView imageView;
        boolean z4;
        boolean zIsAttachedToWindow;
        boolean z5;
        ViewGroup viewGroup2;
        int i5;
        int iRound;
        Bitmap bitmapCreateBitmap;
        float f5;
        float fFloatValue;
        ObjectAnimator objectAnimatorI;
        Float f6;
        h0 h0VarJ = J(yVar, yVar2);
        if (h0VarJ.f2526a && (h0VarJ.f2530e != null || h0VarJ.f2531f != null)) {
            boolean z6 = false;
            if (h0VarJ.f2527b) {
                if ((this.f2532z & 1) != 1 || yVar2 == null) {
                    objectAnimatorI = null;
                } else {
                    View view4 = yVar2.f2586b;
                    if (yVar == null) {
                        View view5 = (View) view4.getParent();
                        if (J(n(view5, false), q(view5, false)).f2526a) {
                            objectAnimatorI = null;
                        }
                    }
                    float fFloatValue2 = (yVar == null || (f6 = (Float) yVar.f2585a.get("android:fade:transitionAlpha")) == null) ? 0.0f : f6.floatValue();
                    objectAnimatorI = I(view4, fFloatValue2 != 1.0f ? fFloatValue2 : 0.0f, 1.0f);
                }
                return objectAnimatorI;
            }
            int i6 = h0VarJ.f2529d;
            if ((this.f2532z & 2) == 2 && yVar != null) {
                View view6 = yVar2 != null ? yVar2.f2586b : null;
                View view7 = yVar.f2586b;
                View view8 = (View) view7.getTag(R.id.save_overlay_view);
                if (view8 != null) {
                    yVar = yVar;
                    i4 = i6;
                    obj = "android:fade:transitionAlpha";
                    f4 = 1.0f;
                    z6 = true;
                    view2 = null;
                } else {
                    if (view6 == null || view6.getParent() == null) {
                        if (view6 != null) {
                            z3 = false;
                        }
                        view = null;
                        if (!z3) {
                            i4 = i6;
                            obj = "android:fade:transitionAlpha";
                            view = view;
                            view8 = view6;
                            view2 = view;
                            f4 = 1.0f;
                            z6 = false;
                        } else if (view7.getParent() == null) {
                            yVar = yVar;
                            i4 = i6;
                            obj = "android:fade:transitionAlpha";
                            f4 = 1.0f;
                            view2 = view;
                            view8 = view7;
                        } else {
                            if (view7.getParent() instanceof View) {
                                view3 = (View) view7.getParent();
                                if (J(q(view3, true), n(view3, true)).f2526a) {
                                    i4 = i6;
                                    obj = "android:fade:transitionAlpha";
                                    view = view;
                                    id = view3.getId();
                                    if (view3.getParent() == null && id != -1) {
                                        viewGroup.findViewById(id);
                                    }
                                } else {
                                    boolean z7 = x.f2582a;
                                    Matrix matrix = new Matrix();
                                    matrix.setTranslate(-view3.getScrollX(), -view3.getScrollY());
                                    d0 d0Var = z.f2588a;
                                    d0Var.f(view7, matrix);
                                    d0Var.g(viewGroup, matrix);
                                    RectF rectF = new RectF(0.0f, 0.0f, view7.getWidth(), view7.getHeight());
                                    matrix.mapRect(rectF);
                                    int iRound2 = Math.round(rectF.left);
                                    int iRound3 = Math.round(rectF.top);
                                    int iRound4 = Math.round(rectF.right);
                                    int iRound5 = Math.round(rectF.bottom);
                                    imageView = new ImageView(view7.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    if (x.f2582a) {
                                        z4 = !view7.isAttachedToWindow();
                                        zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                    } else {
                                        z4 = false;
                                        zIsAttachedToWindow = false;
                                    }
                                    z5 = x.f2583b;
                                    if (z5 || !z4) {
                                        viewGroup2 = null;
                                        i5 = 0;
                                    } else {
                                        if (zIsAttachedToWindow) {
                                            ViewGroup viewGroup3 = (ViewGroup) view7.getParent();
                                            int iIndexOfChild = viewGroup3.indexOfChild(view7);
                                            viewGroup.getOverlay().add(view7);
                                            viewGroup2 = viewGroup3;
                                            i5 = iIndexOfChild;
                                        } else {
                                            i4 = i6;
                                            obj = "android:fade:transitionAlpha";
                                            view = view;
                                            bitmapCreateBitmap = null;
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                        imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                        view8 = imageView;
                                    }
                                    i4 = i6;
                                    iRound = Math.round(rectF.width());
                                    int iRound6 = Math.round(rectF.height());
                                    if (iRound > 0 || iRound6 <= 0) {
                                        obj = "android:fade:transitionAlpha";
                                        bitmapCreateBitmap = null;
                                    } else {
                                        obj = "android:fade:transitionAlpha";
                                        float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound6));
                                        int iRound7 = Math.round(iRound * fMin);
                                        int iRound8 = Math.round(iRound6 * fMin);
                                        matrix.postTranslate(-rectF.left, -rectF.top);
                                        matrix.postScale(fMin, fMin);
                                        if (x.f2584c) {
                                            Picture picture = new Picture();
                                            Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                            canvasBeginRecording.concat(matrix);
                                            view7.draw(canvasBeginRecording);
                                            picture.endRecording();
                                            bitmapCreateBitmap = Bitmap.createBitmap(picture);
                                        } else {
                                            bitmapCreateBitmap = Bitmap.createBitmap(iRound7, iRound8, Bitmap.Config.ARGB_8888);
                                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                                            canvas.concat(matrix);
                                            view7.draw(canvas);
                                        }
                                    }
                                    if (z5 && z4) {
                                        viewGroup.getOverlay().remove(view7);
                                        viewGroup2.addView(view7, i5);
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                    imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                    view8 = imageView;
                                }
                                view2 = view;
                                f4 = 1.0f;
                                z6 = false;
                            } else {
                                i4 = i6;
                                obj = "android:fade:transitionAlpha";
                                view = view;
                            }
                            view8 = view6;
                            view2 = view;
                            f4 = 1.0f;
                            z6 = false;
                        }
                    } else {
                        if (i6 == 4 || view7 == view6) {
                            view = view6;
                            z3 = false;
                            view6 = null;
                        }
                        if (!z3) {
                            i4 = i6;
                            obj = "android:fade:transitionAlpha";
                            view = view;
                            view8 = view6;
                            view2 = view;
                            f4 = 1.0f;
                            z6 = false;
                        } else if (view7.getParent() == null) {
                            yVar = yVar;
                            i4 = i6;
                            obj = "android:fade:transitionAlpha";
                            f4 = 1.0f;
                            view2 = view;
                            view8 = view7;
                        } else {
                            if (view7.getParent() instanceof View) {
                                view3 = (View) view7.getParent();
                                if (J(q(view3, true), n(view3, true)).f2526a) {
                                    boolean z8 = x.f2582a;
                                    Matrix matrix2 = new Matrix();
                                    matrix2.setTranslate(-view3.getScrollX(), -view3.getScrollY());
                                    d0 d0Var2 = z.f2588a;
                                    d0Var2.f(view7, matrix2);
                                    d0Var2.g(viewGroup, matrix2);
                                    RectF rectF2 = new RectF(0.0f, 0.0f, view7.getWidth(), view7.getHeight());
                                    matrix2.mapRect(rectF2);
                                    int iRound9 = Math.round(rectF2.left);
                                    int iRound10 = Math.round(rectF2.top);
                                    int iRound11 = Math.round(rectF2.right);
                                    int iRound12 = Math.round(rectF2.bottom);
                                    imageView = new ImageView(view7.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    if (x.f2582a) {
                                        z4 = !view7.isAttachedToWindow();
                                        zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                    } else {
                                        z4 = false;
                                        zIsAttachedToWindow = false;
                                    }
                                    z5 = x.f2583b;
                                    if (z5) {
                                        viewGroup2 = null;
                                        i5 = 0;
                                        i4 = i6;
                                        iRound = Math.round(rectF2.width());
                                        int iRound13 = Math.round(rectF2.height());
                                        if (iRound > 0) {
                                            obj = "android:fade:transitionAlpha";
                                            bitmapCreateBitmap = null;
                                        } else {
                                            obj = "android:fade:transitionAlpha";
                                            bitmapCreateBitmap = null;
                                        }
                                        if (z5) {
                                            viewGroup.getOverlay().remove(view7);
                                            viewGroup2.addView(view7, i5);
                                        }
                                    } else {
                                        viewGroup2 = null;
                                        i5 = 0;
                                        i4 = i6;
                                        iRound = Math.round(rectF2.width());
                                        int iRound14 = Math.round(rectF2.height());
                                        if (iRound > 0) {
                                            obj = "android:fade:transitionAlpha";
                                            bitmapCreateBitmap = null;
                                        } else {
                                            obj = "android:fade:transitionAlpha";
                                            bitmapCreateBitmap = null;
                                        }
                                        if (z5) {
                                            viewGroup.getOverlay().remove(view7);
                                            viewGroup2.addView(view7, i5);
                                        }
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, 1073741824));
                                    imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                    view8 = imageView;
                                } else {
                                    i4 = i6;
                                    obj = "android:fade:transitionAlpha";
                                    view = view;
                                    id = view3.getId();
                                    if (view3.getParent() == null) {
                                        viewGroup.findViewById(id);
                                    }
                                }
                                view2 = view;
                                f4 = 1.0f;
                                z6 = false;
                            } else {
                                i4 = i6;
                                obj = "android:fade:transitionAlpha";
                                view = view;
                            }
                            view8 = view6;
                            view2 = view;
                            f4 = 1.0f;
                            z6 = false;
                        }
                    }
                    z3 = true;
                    view6 = null;
                    view = null;
                    if (!z3) {
                        i4 = i6;
                        obj = "android:fade:transitionAlpha";
                        view = view;
                        view8 = view6;
                        view2 = view;
                        f4 = 1.0f;
                        z6 = false;
                    } else if (view7.getParent() == null) {
                        yVar = yVar;
                        i4 = i6;
                        obj = "android:fade:transitionAlpha";
                        f4 = 1.0f;
                        view2 = view;
                        view8 = view7;
                    } else {
                        if (view7.getParent() instanceof View) {
                            view3 = (View) view7.getParent();
                            if (J(q(view3, true), n(view3, true)).f2526a) {
                                boolean z9 = x.f2582a;
                                Matrix matrix3 = new Matrix();
                                matrix3.setTranslate(-view3.getScrollX(), -view3.getScrollY());
                                d0 d0Var3 = z.f2588a;
                                d0Var3.f(view7, matrix3);
                                d0Var3.g(viewGroup, matrix3);
                                RectF rectF3 = new RectF(0.0f, 0.0f, view7.getWidth(), view7.getHeight());
                                matrix3.mapRect(rectF3);
                                int iRound15 = Math.round(rectF3.left);
                                int iRound16 = Math.round(rectF3.top);
                                int iRound17 = Math.round(rectF3.right);
                                int iRound18 = Math.round(rectF3.bottom);
                                imageView = new ImageView(view7.getContext());
                                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                if (x.f2582a) {
                                    z4 = !view7.isAttachedToWindow();
                                    zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                } else {
                                    z4 = false;
                                    zIsAttachedToWindow = false;
                                }
                                z5 = x.f2583b;
                                if (z5) {
                                    viewGroup2 = null;
                                    i5 = 0;
                                    i4 = i6;
                                    iRound = Math.round(rectF3.width());
                                    int iRound19 = Math.round(rectF3.height());
                                    if (iRound > 0) {
                                        obj = "android:fade:transitionAlpha";
                                        bitmapCreateBitmap = null;
                                    } else {
                                        obj = "android:fade:transitionAlpha";
                                        bitmapCreateBitmap = null;
                                    }
                                    if (z5) {
                                        viewGroup.getOverlay().remove(view7);
                                        viewGroup2.addView(view7, i5);
                                    }
                                } else {
                                    viewGroup2 = null;
                                    i5 = 0;
                                    i4 = i6;
                                    iRound = Math.round(rectF3.width());
                                    int iRound110 = Math.round(rectF3.height());
                                    if (iRound > 0) {
                                        obj = "android:fade:transitionAlpha";
                                        bitmapCreateBitmap = null;
                                    } else {
                                        obj = "android:fade:transitionAlpha";
                                        bitmapCreateBitmap = null;
                                    }
                                    if (z5) {
                                        viewGroup.getOverlay().remove(view7);
                                        viewGroup2.addView(view7, i5);
                                    }
                                }
                                if (bitmapCreateBitmap != null) {
                                    imageView.setImageBitmap(bitmapCreateBitmap);
                                }
                                imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound18 - iRound16, 1073741824));
                                imageView.layout(iRound15, iRound16, iRound17, iRound18);
                                view8 = imageView;
                            } else {
                                i4 = i6;
                                obj = "android:fade:transitionAlpha";
                                view = view;
                                id = view3.getId();
                                if (view3.getParent() == null) {
                                    viewGroup.findViewById(id);
                                }
                            }
                            view2 = view;
                            f4 = 1.0f;
                            z6 = false;
                        } else {
                            i4 = i6;
                            obj = "android:fade:transitionAlpha";
                            view = view;
                        }
                        view8 = view6;
                        view2 = view;
                        f4 = 1.0f;
                        z6 = false;
                    }
                }
                HashMap map = yVar.f2585a;
                if (view8 != null) {
                    if (!z6) {
                        int[] iArr = (int[]) map.get("android:visibility:screenLocation");
                        int i7 = iArr[0];
                        int i8 = iArr[1];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        view8.offsetLeftAndRight((i7 - iArr2[0]) - view8.getLeft());
                        view8.offsetTopAndBottom((i8 - iArr2[1]) - view8.getTop());
                        viewGroup.getOverlay().add(view8);
                    }
                    z.f2588a.getClass();
                    Float f7 = (Float) map.get(obj);
                    if (f7 != null) {
                        fFloatValue = f7.floatValue();
                        f5 = 0.0f;
                    } else {
                        f5 = 0.0f;
                        fFloatValue = f4;
                    }
                    ObjectAnimator objectAnimatorI2 = I(view8, fFloatValue, f5);
                    if (z6) {
                        return objectAnimatorI2;
                    }
                    if (objectAnimatorI2 == null) {
                        viewGroup.getOverlay().remove(view8);
                        return objectAnimatorI2;
                    }
                    view7.setTag(R.id.save_overlay_view, view8);
                    a(new f0(this, viewGroup, view8, view7));
                    return objectAnimatorI2;
                }
                Object obj2 = obj;
                if (view2 != null) {
                    int visibility = view2.getVisibility();
                    d0 d0Var4 = z.f2588a;
                    d0Var4.c(view2, 0);
                    d0Var4.getClass();
                    Float f8 = (Float) map.get(obj2);
                    ObjectAnimator objectAnimatorI3 = I(view2, f8 != null ? f8.floatValue() : f4, 0.0f);
                    if (objectAnimatorI3 != null) {
                        g0 g0Var = new g0(view2, i4);
                        objectAnimatorI3.addListener(g0Var);
                        objectAnimatorI3.addPauseListener(g0Var);
                        a(g0Var);
                    } else {
                        d0Var4.c(view2, visibility);
                    }
                    return objectAnimatorI3;
                }
            }
        }
        return null;
    }

    @Override // j1.r
    public final /* bridge */ /* synthetic */ String[] p() {
        return A;
    }

    @Override // j1.r
    public final boolean r(y yVar, y yVar2) {
        if (yVar == null && yVar2 == null) {
            return false;
        }
        if (yVar != null && yVar2 != null && yVar2.f2585a.containsKey("android:visibility:visibility") != yVar.f2585a.containsKey("android:visibility:visibility")) {
            return false;
        }
        h0 h0VarJ = J(yVar, yVar2);
        if (h0VarJ.f2526a) {
            return h0VarJ.f2528c == 0 || h0VarJ.f2529d == 0;
        }
        return false;
    }
}
