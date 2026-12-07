package x0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class h extends g2.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f4976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f4977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4978e;

    public h(TextView textView) {
        super(19);
        this.f4976c = textView;
        this.f4978e = true;
        this.f4977d = new f(textView);
    }

    @Override // g2.e
    public final InputFilter[] c(InputFilter[] inputFilterArr) {
        if (!this.f4978e) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i4 = 0; i4 < inputFilterArr.length; i4++) {
                InputFilter inputFilter = inputFilterArr[i4];
                if (inputFilter instanceof f) {
                    sparseArray.put(i4, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i5 = 0;
            for (int i6 = 0; i6 < length; i6++) {
                if (sparseArray.indexOfKey(i6) < 0) {
                    inputFilterArr2[i5] = inputFilterArr[i6];
                    i5++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i7 = 0;
        while (true) {
            f fVar = this.f4977d;
            if (i7 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = fVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i7] == fVar) {
                return inputFilterArr;
            }
            i7++;
        }
    }

    @Override // g2.e
    public final void k(boolean z3) {
        if (z3) {
            r();
        }
    }

    @Override // g2.e
    public final void o(boolean z3) {
        this.f4978e = z3;
        r();
        TextView textView = this.f4976c;
        textView.setFilters(c(textView.getFilters()));
    }

    public final void r() {
        TextView textView = this.f4976c;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.f4978e) {
            if (!(transformationMethod instanceof l) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new l(transformationMethod);
            }
        } else if (transformationMethod instanceof l) {
            transformationMethod = ((l) transformationMethod).f4985a;
        }
        textView.setTransformationMethod(transformationMethod);
    }
}
