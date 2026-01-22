package y3;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
/* loaded from: classes.dex */
public class g implements TypeEvaluator<Matrix> {

    /* renamed from: a  reason: collision with root package name */
    private final float[] f16484a = new float[9];

    /* renamed from: b  reason: collision with root package name */
    private final float[] f16485b = new float[9];

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f16486c = new Matrix();

    public Matrix a(float f10, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f16484a);
        matrix2.getValues(this.f16485b);
        for (int i10 = 0; i10 < 9; i10++) {
            float[] fArr = this.f16485b;
            float f11 = fArr[i10];
            float f12 = this.f16484a[i10];
            fArr[i10] = f12 + ((f11 - f12) * f10);
        }
        this.f16486c.setValues(this.f16485b);
        return this.f16486c;
    }
}
