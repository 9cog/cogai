package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
/* compiled from: PG */
/* renamed from: nml  reason: default package */
/* loaded from: classes.dex */
final class nml extends nmm {
    public nml(IBinder iBinder) {
        super(iBinder);
    }

    @Override // defpackage.nmm
    public final void a(int i, nmq nmqVar) {
        if (c(i, nmqVar.b())) {
            return;
        }
        throw new RemoteException(a.ar(i, "BinderProxy#transact(", ", FLAG_ONEWAY) returned false"));
    }
}
