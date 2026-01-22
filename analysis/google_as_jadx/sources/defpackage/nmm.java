package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nmm  reason: default package */
/* loaded from: classes.dex */
public abstract class nmm {
    public static final Logger a = Logger.getLogger(nmm.class.getName());
    public static final nxl c = new nxl();
    protected final IBinder b;

    /* JADX INFO: Access modifiers changed from: protected */
    public nmm(IBinder iBinder) {
        this.b = iBinder;
    }

    public static nmm b(IBinder iBinder, Executor executor) {
        if (iBinder instanceof Binder) {
            return new nmk(iBinder, executor);
        }
        return new nml(iBinder);
    }

    public abstract void a(int i, nmq nmqVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean c(int i, Parcel parcel) {
        try {
            return this.b.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
