package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import java.util.concurrent.Executor;
import java.util.logging.Level;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nmk  reason: default package */
/* loaded from: classes.dex */
public final class nmk extends nmm {
    private final nwi d;

    public nmk(IBinder iBinder, Executor executor) {
        super(iBinder);
        this.d = new nwi(executor);
    }

    @Override // defpackage.nmm
    public final void a(final int i, nmq nmqVar) {
        final Parcel a = nmqVar.a();
        this.d.execute(new Runnable() { // from class: nmj
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (!nmk.this.c(i, a)) {
                        nmm.a.logp(Level.FINEST, "io.grpc.binder.internal.OneWayBinderProxy$InProcessImpl", "transact", "A oneway transaction was not understood - ignoring");
                    }
                } catch (Exception e) {
                    nmm.a.logp(Level.FINEST, "io.grpc.binder.internal.OneWayBinderProxy$InProcessImpl", "transact", "A oneway transaction threw - ignoring", (Throwable) e);
                }
            }
        });
        nmqVar.b();
    }
}
