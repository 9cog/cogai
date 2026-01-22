package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hot  reason: default package */
/* loaded from: classes.dex */
public final class hot implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        hmq hmqVar = null;
        int i = 0;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 1) {
                if (s != 2) {
                    hnd.E(parcel, readInt);
                } else {
                    hmqVar = (hmq) hnd.z(parcel, readInt, hmq.CREATOR);
                }
            } else {
                i = hnd.t(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new hos(i, hmqVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hos[i];
    }
}
