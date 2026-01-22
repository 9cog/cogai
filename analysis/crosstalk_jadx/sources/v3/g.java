package v3;

import android.os.IBinder;
import android.os.Parcel;
/* loaded from: classes.dex */
public final class g extends m3.a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void G1(j jVar, f fVar) {
        Parcel g10 = g();
        m3.c.c(g10, jVar);
        m3.c.d(g10, fVar);
        j(12, g10);
    }
}
