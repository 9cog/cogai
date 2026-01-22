package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
/* compiled from: PG */
/* renamed from: hmk  reason: default package */
/* loaded from: classes.dex */
public final class hmk extends bjp implements IInterface {
    private hlo a;
    private final int b;

    public hmk(hlo hloVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
        this.a = hloVar;
        this.b = i;
    }

    public final void b(int i, IBinder iBinder, Bundle bundle) {
        a.x(this.a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.a.u(i, iBinder, bundle, this.b);
        this.a = null;
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                int readInt = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                hls hlsVar = (hls) bjq.a(parcel, hls.CREATOR);
                bjq.b(parcel);
                hlo hloVar = this.a;
                a.x(hloVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
                grx.n(hlsVar);
                hloVar.l = hlsVar;
                b(readInt, readStrongBinder, hlsVar.a);
            } else {
                parcel.readInt();
                Bundle bundle = (Bundle) bjq.a(parcel, Bundle.CREATOR);
                bjq.b(parcel);
                Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
            }
        } else {
            bjq.b(parcel);
            b(parcel.readInt(), parcel.readStrongBinder(), (Bundle) bjq.a(parcel, Bundle.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }

    public hmk() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }
}
