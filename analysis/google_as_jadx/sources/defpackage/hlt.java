package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hlt  reason: default package */
/* loaded from: classes.dex */
public final class hlt implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        Bundle bundle = null;
        hlu hluVar = null;
        int i = 0;
        hiv[] hivVarArr = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            hnd.E(parcel, readInt);
                        } else {
                            hluVar = (hlu) hnd.z(parcel, readInt, hlu.CREATOR);
                        }
                    } else {
                        i = hnd.t(parcel, readInt);
                    }
                } else {
                    hivVarArr = (hiv[]) hnd.I(parcel, readInt, hiv.CREATOR);
                }
            } else {
                bundle = hnd.x(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new hls(bundle, hivVarArr, i, hluVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hls[i];
    }
}
