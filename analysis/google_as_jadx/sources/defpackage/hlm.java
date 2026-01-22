package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
/* compiled from: PG */
/* renamed from: hlm  reason: default package */
/* loaded from: classes.dex */
public final class hlm extends hlg {
    public final IBinder g;
    final /* synthetic */ hlo h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hlm(hlo hloVar, int i, IBinder iBinder, Bundle bundle) {
        super(hloVar, i, bundle);
        this.h = hloVar;
        this.g = iBinder;
    }

    @Override // defpackage.hlg
    protected final void a(his hisVar) {
        pac pacVar = this.h.p;
        if (pacVar != null) {
            pacVar.q(hisVar);
        }
        System.currentTimeMillis();
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, hkn] */
    @Override // defpackage.hlg
    protected final boolean c() {
        try {
            IBinder iBinder = this.g;
            grx.n(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.h.r().equals(interfaceDescriptor)) {
                hlo hloVar = this.h;
                Log.w("GmsClient", "service descriptor mismatch: " + hloVar.r() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface p = this.h.p(this.g);
            if (p == null || (!this.h.w(2, 4, p) && !this.h.w(3, 4, p))) {
                return false;
            }
            hlo hloVar2 = this.h;
            hloVar2.j = null;
            pac pacVar = hloVar2.q;
            if (pacVar != null) {
                pacVar.a.b();
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
