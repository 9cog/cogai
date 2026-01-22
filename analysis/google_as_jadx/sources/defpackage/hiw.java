package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hiw  reason: default package */
/* loaded from: classes.dex */
public final class hiw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        long j = -1;
        int i = 0;
        String str = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        hnd.E(parcel, readInt);
                    } else {
                        j = hnd.w(parcel, readInt);
                    }
                } else {
                    i = hnd.t(parcel, readInt);
                }
            } else {
                str = hnd.A(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new hiv(str, i, j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hiv[i];
    }
}
