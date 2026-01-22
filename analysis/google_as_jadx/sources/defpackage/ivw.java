package defpackage;

import android.os.Parcel;
/* compiled from: PG */
/* renamed from: ivw  reason: default package */
/* loaded from: classes.dex */
public abstract class ivw extends bjp implements ivx {
    public ivw() {
        super("com.google.android.libraries.micore.superpacks.service.IReleaseCallback");
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            String readString = parcel.readString();
            bjq.b(parcel);
            b(readString);
        } else {
            c();
        }
        return true;
    }
}
