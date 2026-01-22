package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: ikm  reason: default package */
/* loaded from: classes.dex */
final class ikm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        boolean z;
        lgq h = ikn.h(parcel.readParcelableArray(ino.class.getClassLoader()));
        lgq h2 = ikn.h(parcel.readParcelableArray(ino.class.getClassLoader()));
        lgq h3 = ikn.h(parcel.readParcelableArray(ino.class.getClassLoader()));
        lgq h4 = ikn.h(parcel.readParcelableArray(ino.class.getClassLoader()));
        int readInt = parcel.readInt();
        int readInt2 = parcel.readInt();
        boolean z2 = true;
        if (readInt == 1) {
            z = true;
        } else {
            z = false;
        }
        if (readInt2 != 1) {
            z2 = false;
        }
        return new ihx(h, h2, h3, h4, z, z2, parcel.createByteArray());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ikn[i];
    }
}
