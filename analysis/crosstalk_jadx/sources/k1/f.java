package k1;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final b f11075a;

    /* loaded from: classes.dex */
    private static class a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final TextView f11076a;

        /* renamed from: b  reason: collision with root package name */
        private final d f11077b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f11078c = true;

        a(TextView textView) {
            this.f11076a = textView;
            this.f11077b = new d(textView);
        }

        private InputFilter[] d(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f11077b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f11077b;
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> e(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> e10 = e(inputFilterArr);
            if (e10.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - e10.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (e10.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod h(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void i() {
            this.f11076a.setFilters(a(this.f11076a.getFilters()));
        }

        private TransformationMethod k(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // k1.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f11078c ? f(inputFilterArr) : d(inputFilterArr);
        }

        @Override // k1.f.b
        void b(boolean z9) {
            if (z9) {
                j();
            }
        }

        @Override // k1.f.b
        void c(boolean z9) {
            this.f11078c = z9;
            j();
            i();
        }

        void g(boolean z9) {
            this.f11078c = z9;
        }

        void j() {
            this.f11076a.setTransformationMethod(l(this.f11076a.getTransformationMethod()));
        }

        TransformationMethod l(TransformationMethod transformationMethod) {
            return this.f11078c ? k(transformationMethod) : h(transformationMethod);
        }
    }

    /* loaded from: classes.dex */
    static class b {
        b() {
        }

        InputFilter[] a(InputFilter[] inputFilterArr) {
            throw null;
        }

        void b(boolean z9) {
            throw null;
        }

        void c(boolean z9) {
            throw null;
        }
    }

    /* loaded from: classes.dex */
    private static class c extends b {

        /* renamed from: a  reason: collision with root package name */
        private final a f11079a;

        c(TextView textView) {
            this.f11079a = new a(textView);
        }

        private boolean d() {
            return !androidx.emoji2.text.e.h();
        }

        @Override // k1.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return d() ? inputFilterArr : this.f11079a.a(inputFilterArr);
        }

        @Override // k1.f.b
        void b(boolean z9) {
            if (d()) {
                return;
            }
            this.f11079a.b(z9);
        }

        @Override // k1.f.b
        void c(boolean z9) {
            if (d()) {
                this.f11079a.g(z9);
            } else {
                this.f11079a.c(z9);
            }
        }
    }

    public f(TextView textView, boolean z9) {
        w0.h.l(textView, "textView cannot be null");
        this.f11075a = !z9 ? new c(textView) : new a(textView);
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f11075a.a(inputFilterArr);
    }

    public void b(boolean z9) {
        this.f11075a.b(z9);
    }

    public void c(boolean z9) {
        this.f11075a.c(z9);
    }
}
