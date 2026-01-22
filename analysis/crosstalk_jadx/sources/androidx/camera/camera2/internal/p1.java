package androidx.camera.camera2.internal;
/* loaded from: classes.dex */
public final class p1 {
    public static x.s a(androidx.camera.camera2.internal.compat.j jVar) {
        int d10 = jVar.d();
        int i10 = 5;
        if (d10 == 1) {
            i10 = 1;
        } else if (d10 == 2) {
            i10 = 2;
        } else if (d10 == 3) {
            i10 = 3;
        } else if (d10 == 4) {
            i10 = 4;
        } else if (d10 != 5) {
            i10 = d10 != 10001 ? 0 : 6;
        }
        return new x.s(i10, jVar);
    }
}
