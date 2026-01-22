package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hni  reason: default package */
/* loaded from: classes.dex */
public final class hni implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        int i = 0;
        hnq[] hnqVarArr = null;
        String[] strArr = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 2) {
                if (s != 3) {
                    if (s != 4) {
                        hnd.E(parcel, readInt);
                    } else {
                        int u = hnd.u(parcel, readInt);
                        int dataPosition = parcel.dataPosition();
                        if (u == 0) {
                            strArr = null;
                        } else {
                            String[] createStringArray = parcel.createStringArray();
                            parcel.setDataPosition(dataPosition + u);
                            strArr = createStringArray;
                        }
                    }
                } else {
                    hnqVarArr = (hnq[]) hnd.I(parcel, readInt, hnq.CREATOR);
                }
            } else {
                i = hnd.t(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new hnh(i, hnqVarArr, strArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hnh[i];
    }
}
