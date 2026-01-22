package z1;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
/* loaded from: classes.dex */
class g0 extends d0 {

    /* renamed from: f  reason: collision with root package name */
    private static boolean f16685f = true;

    /* renamed from: g  reason: collision with root package name */
    private static boolean f16686g = true;

    @Override // z1.m0
    @SuppressLint({"NewApi"})
    public void h(View view, Matrix matrix) {
        if (f16685f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f16685f = false;
            }
        }
    }

    @Override // z1.m0
    @SuppressLint({"NewApi"})
    public void i(View view, Matrix matrix) {
        if (f16686g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f16686g = false;
            }
        }
    }
}
