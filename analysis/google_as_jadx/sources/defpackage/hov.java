package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hov  reason: default package */
/* loaded from: classes.dex */
public final class hov implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        his hisVar = null;
        int i = 0;
        hms hmsVar = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        hnd.E(parcel, readInt);
                    } else {
                        hmsVar = (hms) hnd.z(parcel, readInt, hms.CREATOR);
                    }
                } else {
                    hisVar = (his) hnd.z(parcel, readInt, his.CREATOR);
                }
            } else {
                i = hnd.t(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new hou(i, hisVar, hmsVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hou[i];
    }
}
