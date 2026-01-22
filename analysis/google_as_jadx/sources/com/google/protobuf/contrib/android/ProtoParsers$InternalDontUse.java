package com.google.protobuf.contrib.android;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ProtoParsers$InternalDontUse implements Parcelable {
    public static final Parcelable.Creator CREATOR = new mqu();
    public volatile byte[] a;
    public volatile mpk b;

    public ProtoParsers$InternalDontUse(byte[] bArr, mpk mpkVar) {
        boolean z = true;
        if (bArr == null && mpkVar == null) {
            z = false;
        }
        hgz.ab(z, "Must have a message or bytes");
        this.a = bArr;
        this.b = mpkVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            byte[] bArr = new byte[this.b.getSerializedSize()];
            try {
                this.b.writeTo(mnh.af(bArr));
                this.a = bArr;
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
        parcel.writeInt(this.a.length);
        parcel.writeByteArray(this.a);
    }
}
