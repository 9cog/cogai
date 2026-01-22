package f3;

import android.os.IBinder;
import android.os.Parcel;
/* loaded from: classes.dex */
public final class i extends m3.a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void G1(h hVar, a aVar) {
        Parcel g10 = g();
        m3.c.d(g10, hVar);
        m3.c.c(g10, aVar);
        j(1, g10);
    }

    public final void H1(h hVar, a aVar, k kVar) {
        Parcel g10 = g();
        m3.c.d(g10, hVar);
        m3.c.c(g10, aVar);
        m3.c.d(g10, kVar);
        j(2, g10);
    }

    public final void I1(a3.d dVar, k kVar) {
        Parcel g10 = g();
        m3.c.d(g10, dVar);
        m3.c.d(g10, kVar);
        j(6, g10);
    }
}
