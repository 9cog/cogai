package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
/* compiled from: PG */
/* renamed from: ivt  reason: default package */
/* loaded from: classes.dex */
public final class ivt extends bjp implements ivu {
    final /* synthetic */ ofx a;

    public ivt() {
        super("com.google.android.libraries.micore.superpacks.service.IRegisterManifestCallback");
    }

    @Override // defpackage.ivu
    public final void e(String str) {
        ogo.e(str, "errorMessage");
        this.a.a(null, new RemoteException(str));
    }

    @Override // defpackage.ivu
    public final void f(ijj ijjVar) {
        ogo.e(ijjVar, "superMan");
        this.a.a(ijjVar, null);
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
            f((ijj) bjq.a(parcel, ijj.CREATOR));
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ivt(ofx ofxVar) {
        super("com.google.android.libraries.micore.superpacks.service.IRegisterManifestCallback");
        this.a = ofxVar;
    }
}
