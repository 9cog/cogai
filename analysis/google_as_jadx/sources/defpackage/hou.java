package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hou  reason: default package */
/* loaded from: classes.dex */
public final class hou extends hmw {
    public static final Parcelable.Creator CREATOR = new hov();
    final int a;
    public final his b;
    public final hms c;

    public hou(int i, his hisVar, hms hmsVar) {
        this.a = i;
        this.b = hisVar;
        this.c = hmsVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.h(parcel, 1, this.a);
        hnd.o(parcel, 2, this.b, i);
        hnd.o(parcel, 3, this.c, i);
        hnd.e(parcel, c);
    }
}
