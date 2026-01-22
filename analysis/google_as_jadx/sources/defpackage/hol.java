package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hol  reason: default package */
/* loaded from: classes.dex */
public final class hol extends hmw implements hjy {
    public static final Parcelable.Creator CREATOR = new hom();
    final int a;
    public int b;
    public Intent c;

    public hol(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.h(parcel, 1, this.a);
        hnd.h(parcel, 2, this.b);
        hnd.o(parcel, 3, this.c, i);
        hnd.e(parcel, c);
    }

    public hol() {
        this(2, 0, null);
    }

    @Override // defpackage.hjy
    public final void a() {
    }
}
