package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hnt  reason: default package */
/* loaded from: classes.dex */
public final class hnt implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        boolean z = false;
        String str = null;
        String str2 = null;
        hnq hnqVar = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 2) {
                if (s != 3) {
                    if (s != 4) {
                        if (s != 5) {
                            hnd.E(parcel, readInt);
                        } else {
                            z = hnd.F(parcel, readInt);
                        }
                    } else {
                        hnqVar = (hnq) hnd.z(parcel, readInt, hnq.CREATOR);
                    }
                } else {
                    str2 = hnd.A(parcel, readInt);
                }
            } else {
                str = hnd.A(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new hns(str, str2, hnqVar, z);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hns[i];
    }
}
