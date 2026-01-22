package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: inw  reason: default package */
/* loaded from: classes.dex */
final class inw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int readInt = parcel.readInt();
        int readInt2 = parcel.readInt();
        int readInt3 = parcel.readInt();
        int readInt4 = parcel.readInt();
        int readInt5 = parcel.readInt();
        inx g = iny.g();
        g.f((ino) parcel.readParcelable(ino.class.getClassLoader()));
        g.d(readInt);
        g.c(readInt2);
        g.e(readInt3);
        g.b(readInt4);
        g.g(readInt5);
        return g.a();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new iny[i];
    }
}
