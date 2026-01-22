package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hnx  reason: default package */
/* loaded from: classes.dex */
public final class hnx implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 1) {
                if (s != 2) {
                    hnd.E(parcel, readInt);
                } else {
                    i2 = hnd.t(parcel, readInt);
                }
            } else {
                i = hnd.t(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new hnw(i, i2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hnw[i];
    }
}
