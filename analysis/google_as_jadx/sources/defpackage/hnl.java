package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hnl  reason: default package */
/* loaded from: classes.dex */
public final class hnl extends hmw {
    public static final Parcelable.Creator CREATOR = new hnm();
    public final byte[] a;

    public hnl(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.k(parcel, 2, this.a);
        hnd.e(parcel, c);
    }
}
