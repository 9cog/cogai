package b3;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
/* loaded from: classes.dex */
public final class y0 extends r0 {

    /* renamed from: f  reason: collision with root package name */
    private c f5699f;

    /* renamed from: g  reason: collision with root package name */
    private final int f5700g;

    public y0(c cVar, int i10) {
        this.f5699f = cVar;
        this.f5700g = i10;
    }

    @Override // b3.m
    public final void Y(int i10, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // b3.m
    public final void p0(int i10, IBinder iBinder, c1 c1Var) {
        c cVar = this.f5699f;
        r.l(cVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        r.k(c1Var);
        c.a0(cVar, c1Var);
        y0(i10, iBinder, c1Var.f5565e);
    }

    @Override // b3.m
    public final void y0(int i10, IBinder iBinder, Bundle bundle) {
        r.l(this.f5699f, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f5699f.M(i10, iBinder, bundle, this.f5700g);
        this.f5699f = null;
    }
}
