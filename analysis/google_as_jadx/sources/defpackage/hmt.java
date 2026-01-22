package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hmt  reason: default package */
/* loaded from: classes.dex */
public final class hmt implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        IBinder iBinder = null;
        his hisVar = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            if (s != 5) {
                                hnd.E(parcel, readInt);
                            } else {
                                z2 = hnd.F(parcel, readInt);
                            }
                        } else {
                            z = hnd.F(parcel, readInt);
                        }
                    } else {
                        hisVar = (his) hnd.z(parcel, readInt, his.CREATOR);
                    }
                } else {
                    iBinder = hnd.y(parcel, readInt);
                }
            } else {
                i = hnd.t(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new hms(i, iBinder, hisVar, z, z2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hms[i];
    }
}
