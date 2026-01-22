package z1;

import android.annotation.SuppressLint;
import android.view.View;
/* loaded from: classes.dex */
class i0 extends g0 {

    /* renamed from: h  reason: collision with root package name */
    private static boolean f16687h = true;

    @Override // z1.m0
    @SuppressLint({"NewApi"})
    public void e(View view, int i10, int i11, int i12, int i13) {
        if (f16687h) {
            try {
                view.setLeftTopRightBottom(i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f16687h = false;
            }
        }
    }
}
