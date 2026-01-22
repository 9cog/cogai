package x;

import android.graphics.Matrix;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.utils.j;
/* loaded from: classes.dex */
public abstract class p0 implements k0 {
    public static k0 e(o2 o2Var, long j10, int i10, Matrix matrix) {
        return new d(o2Var, j10, i10, matrix);
    }

    @Override // x.k0
    public abstract o2 a();

    @Override // x.k0
    public void b(j.b bVar) {
        bVar.m(d());
    }

    @Override // x.k0
    public abstract long c();

    @Override // x.k0
    public abstract int d();

    public abstract Matrix f();
}
