package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hke  reason: default package */
/* loaded from: classes.dex */
public abstract class hke extends hkd {
    protected final ico a;

    public hke(ico icoVar) {
        super(4);
        this.a = icoVar;
    }

    protected abstract void c(hks hksVar);

    @Override // defpackage.hkh
    public final void d(Status status) {
        this.a.e(new hjp(status));
    }

    @Override // defpackage.hkh
    public final void e(Exception exc) {
        this.a.e(exc);
    }

    @Override // defpackage.hkh
    public final void f(hks hksVar) {
        try {
            c(hksVar);
        } catch (DeadObjectException e) {
            d(hkh.h(e));
            throw e;
        } catch (RemoteException e2) {
            d(hkh.h(e2));
        } catch (RuntimeException e3) {
            e(e3);
        }
    }

    @Override // defpackage.hkh
    public void g(icq icqVar, boolean z) {
    }
}
