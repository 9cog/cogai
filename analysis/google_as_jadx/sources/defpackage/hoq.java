package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: hoq  reason: default package */
/* loaded from: classes.dex */
public final class hoq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        ArrayList<String> arrayList = null;
        String str = null;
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
                int u = hnd.u(parcel, readInt);
                int dataPosition = parcel.dataPosition();
                if (u == 0) {
                    arrayList = null;
                } else {
                    ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                    parcel.setDataPosition(dataPosition + u);
                    arrayList = createStringArrayList;
                }
            }
        }
        hnd.C(parcel, v);
        return new hop(arrayList, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hop[i];
    }
}
