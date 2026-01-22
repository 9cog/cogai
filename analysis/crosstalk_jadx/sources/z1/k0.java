package z1;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
/* loaded from: classes.dex */
class k0 extends i0 {

    /* renamed from: i  reason: collision with root package name */
    private static boolean f16691i = true;

    @Override // z1.m0
    @SuppressLint({"NewApi"})
    public void g(View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.g(view, i10);
        } else if (f16691i) {
            try {
                view.setTransitionVisibility(i10);
            } catch (NoSuchMethodError unused) {
                f16691i = false;
            }
        }
    }
}
