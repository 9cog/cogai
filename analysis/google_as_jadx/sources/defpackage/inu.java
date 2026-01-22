package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: inu  reason: default package */
/* loaded from: classes.dex */
final class inu implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        inc incVar = (inc) parcel.readParcelable(inc.class.getClassLoader());
        byte[] createByteArray = parcel.createByteArray();
        ArrayList arrayList = new ArrayList();
        Parcelable[] readParcelableArray = parcel.readParcelableArray(ins.class.getClassLoader());
        if (readParcelableArray != null) {
            for (Parcelable parcelable : readParcelableArray) {
                arrayList.add((ins) parcelable);
            }
        }
        return inv.c(incVar, createByteArray, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new inv[i];
    }
}
