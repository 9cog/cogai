package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: hnv  reason: default package */
/* loaded from: classes.dex */
public final class hnv implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        ArrayList arrayList = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            if (hnd.s(readInt) != 2) {
                hnd.E(parcel, readInt);
            } else {
                arrayList = hnd.B(parcel, readInt, hns.CREATOR);
            }
        }
        hnd.C(parcel, v);
        return new hnu(arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hnu[i];
    }
}
