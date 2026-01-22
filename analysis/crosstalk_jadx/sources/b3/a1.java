package b3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import b3.c;
/* loaded from: classes.dex */
public final class a1 extends p0 {

    /* renamed from: g  reason: collision with root package name */
    public final IBinder f5534g;

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ c f5535h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c cVar, int i10, IBinder iBinder, Bundle bundle) {
        super(cVar, i10, bundle);
        this.f5535h = cVar;
        this.f5534g = iBinder;
    }

    @Override // b3.p0
    protected final void f(y2.a aVar) {
        if (this.f5535h.f5558v != null) {
            this.f5535h.f5558v.g(aVar);
        }
        this.f5535h.K(aVar);
    }

    @Override // b3.p0
    protected final boolean g() {
        String str;
        String interfaceDescriptor;
        c.a aVar;
        c.a aVar2;
        try {
            IBinder iBinder = this.f5534g;
            r.k(iBinder);
            interfaceDescriptor = iBinder.getInterfaceDescriptor();
        } catch (RemoteException unused) {
            str = "service probably died";
        }
        if (!this.f5535h.D().equals(interfaceDescriptor)) {
            str = "service descriptor mismatch: " + this.f5535h.D() + " vs. " + interfaceDescriptor;
            Log.w("GmsClient", str);
            return false;
        }
        IInterface r9 = this.f5535h.r(this.f5534g);
        if (r9 == null || !(c.e0(this.f5535h, 2, 4, r9) || c.e0(this.f5535h, 3, 4, r9))) {
            return false;
        }
        this.f5535h.f5562z = null;
        c cVar = this.f5535h;
        Bundle w9 = cVar.w();
        aVar = cVar.f5557u;
        if (aVar != null) {
            aVar2 = this.f5535h.f5557u;
            aVar2.l(w9);
            return true;
        }
        return true;
    }
}
