package defpackage;

import android.os.Parcel;
/* compiled from: PG */
/* renamed from: iwc  reason: default package */
/* loaded from: classes.dex */
public class iwc extends bjp implements iwd {
    public iwc() {
        super("com.google.android.libraries.micore.superpacks.service.ISuperpacksServiceListener");
    }

    public void b(String str) {
        throw null;
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            String readString = parcel.readString();
            bjq.b(parcel);
            b(readString);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }
}
