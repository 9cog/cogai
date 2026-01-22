package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
/* compiled from: PG */
/* renamed from: iwf  reason: default package */
/* loaded from: classes.dex */
public final class iwf extends bjp implements iwg {
    final /* synthetic */ ofx a;

    public iwf() {
        super("com.google.android.libraries.micore.superpacks.service.ISyncCallback");
    }

    @Override // defpackage.iwg
    public final void e(String str) {
        ogo.e(str, "errorMessage");
        this.a.a(null, new RemoteException(str));
    }

    @Override // defpackage.iwg
    public final void f(ikn iknVar) {
        ogo.e(iknVar, "syncResult");
        this.a.a(iknVar, null);
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            String readString = parcel.readString();
            bjq.b(parcel);
            e(readString);
        } else {
            bjq.b(parcel);
            f((ikn) bjq.a(parcel, ikn.CREATOR));
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwf(ofx ofxVar) {
        super("com.google.android.libraries.micore.superpacks.service.ISyncCallback");
        this.a = ofxVar;
    }
}
