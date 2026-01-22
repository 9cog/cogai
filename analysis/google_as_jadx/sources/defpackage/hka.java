package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
/* compiled from: PG */
/* renamed from: hka  reason: default package */
/* loaded from: classes.dex */
public final class hka implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        String str = null;
        int i = 0;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 1) {
                if (s != 2) {
                    hnd.E(parcel, readInt);
                } else {
                    str = hnd.A(parcel, readInt);
                }
            } else {
                i = hnd.t(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new Scope(i, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new Scope[i];
    }
}
