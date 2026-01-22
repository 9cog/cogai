package z1;

import android.graphics.Matrix;
import android.view.View;
/* loaded from: classes.dex */
class l0 extends k0 {
    @Override // z1.d0, z1.m0
    public float c(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // z1.i0, z1.m0
    public void e(View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // z1.d0, z1.m0
    public void f(View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // z1.k0, z1.m0
    public void g(View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // z1.g0, z1.m0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // z1.g0, z1.m0
    public void i(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
