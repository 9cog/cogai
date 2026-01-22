package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: ijd  reason: default package */
/* loaded from: classes.dex */
final class ijd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable.Creator creator = ijf.CREATOR;
        Parcelable[] readParcelableArray = parcel.readParcelableArray(iny.class.getClassLoader());
        int readInt = parcel.readInt();
        byte[] createByteArray = parcel.createByteArray();
        ije e = ijf.e();
        boolean z = false;
        if (readParcelableArray != null) {
            for (Parcelable parcelable : readParcelableArray) {
                e.b((iny) parcelable);
            }
        }
        if (readInt == 1) {
            z = true;
        }
        e.c(z);
        e.c = createByteArray;
        return e.a();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ijf[i];
    }
}
