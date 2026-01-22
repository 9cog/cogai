package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: ijh  reason: default package */
/* loaded from: classes.dex */
final class ijh implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        String ax = hgz.ax(parcel.readString());
        int readInt = parcel.readInt();
        Parcelable[] readParcelableArray = parcel.readParcelableArray(ino.class.getClassLoader());
        iji f = ijj.f();
        f.d(ax);
        f.e(readInt);
        if (readParcelableArray != null) {
            for (Parcelable parcelable : readParcelableArray) {
                f.b((ino) parcelable);
            }
        }
        return f.a();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ijj[i];
    }
}
