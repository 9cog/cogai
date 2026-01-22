package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: cxl  reason: default package */
/* loaded from: classes.dex */
public final class cxl implements Parcelable {
    public static final Parcelable.Creator CREATOR = new cxj();
    private static final AtomicLong m = new AtomicLong(0);
    public final int a;
    public final chv b;
    public final Optional c;
    public final int d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final Optional k;
    public final Optional l;

    public cxl(cxk cxkVar) {
        this.a = cxkVar.a;
        this.b = cxkVar.b;
        this.c = cxkVar.c;
        this.d = cxkVar.d;
        this.e = ((Long) cxkVar.e.orElse(Long.valueOf(m.incrementAndGet()))).longValue();
        this.f = cxkVar.f;
        this.g = cxkVar.g;
        this.h = cxkVar.h;
        this.i = cxkVar.i;
        this.j = cxkVar.j;
        this.k = cxkVar.k;
        this.l = cxkVar.l;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b.ordinal());
        parcel.writeString((String) this.c.orElse(null));
        parcel.writeInt(this.d);
        parcel.writeLong(this.e);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeString(this.j);
        parcel.writeString((String) this.k.orElse(null));
        parcel.writeString((String) this.l.orElse(null));
    }
}
