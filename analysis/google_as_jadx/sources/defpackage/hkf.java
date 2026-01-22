package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
/* compiled from: PG */
/* renamed from: hkf  reason: default package */
/* loaded from: classes.dex */
public final class hkf extends hkd {
    private final hlf a;
    private final ico b;

    public hkf(int i, hlf hlfVar, ico icoVar) {
        super(0);
        this.b = icoVar;
        this.a = hlfVar;
    }

    @Override // defpackage.hkd
    public final boolean a(hks hksVar) {
        return this.a.b;
    }

    @Override // defpackage.hkd
    public final hiv[] b(hks hksVar) {
        return this.a.a;
    }

    @Override // defpackage.hkh
    public final void d(Status status) {
        this.b.e(grx.q(status));
    }

    @Override // defpackage.hkh
    public final void e(Exception exc) {
        this.b.e(exc);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, hlb] */
    @Override // defpackage.hkh
    public final void f(hks hksVar) {
        try {
            hlf hlfVar = this.a;
            hlfVar.c.b.a(hksVar.b, this.b);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            d(hkh.h(e2));
        } catch (RuntimeException e3) {
            e(e3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.hkh
    public final void g(icq icqVar, boolean z) {
        ?? r0 = icqVar.a;
        ico icoVar = this.b;
        r0.put(icoVar, Boolean.valueOf(z));
        hko hkoVar = new hko(icqVar, icoVar);
        ((hpd) icoVar.a).d(hpg.a, hkoVar);
    }
}
