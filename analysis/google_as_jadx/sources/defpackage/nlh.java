package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: nlh  reason: default package */
/* loaded from: classes.dex */
final class nlh implements nmd {
    static final nlh a = new nlh();

    @Override // defpackage.nmd
    public final boolean a(int i, Parcel parcel) {
        if (i == 1 && parcel.readInt() > 0) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            try {
                nmq c = nmq.c();
                c.a().writeInt(0);
                readStrongBinder.transact(2, c.a(), null, 1);
                c.close();
            } catch (RemoteException e) {
                nli.a.logp(Level.WARNING, "io.grpc.binder.internal.BinderServer$GoAwayHandler", "handleTransaction", "Couldn't reply to post-shutdown() SETUP_TRANSPORT.", (Throwable) e);
            }
        }
        return false;
    }
}
