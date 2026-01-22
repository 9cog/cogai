package d3;

import android.os.IBinder;
import android.os.Parcel;
import b3.u;
/* loaded from: classes.dex */
public final class a extends m3.a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void G1(u uVar) {
        Parcel g10 = g();
        m3.c.c(g10, uVar);
        l(1, g10);
    }
}
