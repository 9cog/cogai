package z1;

import android.annotation.SuppressLint;
import android.view.View;
/* loaded from: classes.dex */
class d0 extends m0 {

    /* renamed from: e  reason: collision with root package name */
    private static boolean f16670e = true;

    @Override // z1.m0
    public void a(View view) {
    }

    @Override // z1.m0
    @SuppressLint({"NewApi"})
    public float c(View view) {
        float transitionAlpha;
        if (f16670e) {
            try {
                transitionAlpha = view.getTransitionAlpha();
                return transitionAlpha;
            } catch (NoSuchMethodError unused) {
                f16670e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // z1.m0
    public void d(View view) {
    }

    @Override // z1.m0
    @SuppressLint({"NewApi"})
    public void f(View view, float f10) {
        if (f16670e) {
            try {
                view.setTransitionAlpha(f10);
                return;
            } catch (NoSuchMethodError unused) {
                f16670e = false;
            }
        }
        view.setAlpha(f10);
    }
}
