package d3;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import b3.h;
import b3.x;
import m3.f;
/* loaded from: classes.dex */
public final class e extends h {
    private final x I;

    public e(Context context, Looper looper, b3.e eVar, x xVar, a3.c cVar, a3.h hVar) {
        super(context, looper, 270, eVar, cVar, hVar);
        this.I = xVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b3.c
    public final String D() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // b3.c
    protected final String E() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // b3.c
    protected final boolean H() {
        return true;
    }

    @Override // b3.c, z2.a.f
    public final int k() {
        return 203400000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b3.c
    public final /* synthetic */ IInterface r(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof a ? (a) queryLocalInterface : new a(iBinder);
    }

    @Override // b3.c
    public final y2.c[] u() {
        return f.f11681b;
    }

    @Override // b3.c
    protected final Bundle z() {
        return this.I.d();
    }
}
