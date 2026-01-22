package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hnm  reason: default package */
/* loaded from: classes.dex */
public final class hnm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        byte[] bArr = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            if (hnd.s(readInt) != 2) {
                hnd.E(parcel, readInt);
            } else {
                bArr = hnd.G(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new hnl(bArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hnl[i];
    }
}
