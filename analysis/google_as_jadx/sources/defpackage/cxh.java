package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: cxh  reason: default package */
/* loaded from: classes.dex */
public abstract class cxh extends bjp implements cxi {
    public cxh() {
        super("com.google.android.apps.miphone.aiai.captions.sessionservice.ISessionService");
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        cxf cxdVar;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    h();
                } else {
                    f();
                }
            } else {
                e();
            }
        } else {
            cxl cxlVar = (cxl) bjq.a(parcel, cxl.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                cxdVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.captions.sessionservice.ISessionCallback");
                if (queryLocalInterface instanceof cxf) {
                    cxdVar = (cxf) queryLocalInterface;
                } else {
                    cxdVar = new cxd(readStrongBinder);
                }
            }
            bjq.b(parcel);
            g(cxlVar, cxdVar);
        }
        return true;
    }
}
