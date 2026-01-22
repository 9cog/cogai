package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: kbs  reason: default package */
/* loaded from: classes.dex */
public final class kbs implements Parcelable {
    public static final Parcelable.Creator CREATOR = new kbr();
    public final String a;
    public final mwn b;
    public final mxc c;
    public final String d;
    public final long e;
    public final lgq f;
    private final String g;

    public kbs(String str, String str2, long j, mxc mxcVar, mwn mwnVar, String str3, lgq lgqVar) {
        this.a = str;
        this.g = str2;
        this.e = j;
        this.d = str3;
        this.f = lgqVar;
        this.b = mwnVar;
        this.c = mxcVar;
    }

    public final String a() {
        mxc mxcVar = this.c;
        if (mxcVar != null) {
            return mxcVar.b;
        }
        return null;
    }

    public final void b() {
        kcu.l(this.b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.g);
        parcel.writeString(this.d);
        parcel.writeLong(this.e);
        parcel.writeStringList(this.f);
        mic.R(parcel, this.b);
        mic.R(parcel, this.c);
    }

    public kbs(Parcel parcel) {
        this.a = parcel.readString();
        this.g = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readLong();
        int i = lgq.d;
        lgq lgqVar = lmc.a;
        this.f = lgqVar;
        parcel.readStringList(lgqVar);
        mwn mwnVar = mwn.a;
        mnl mnlVar = mnl.a;
        mpt mptVar = mpt.a;
        this.b = (mwn) mic.Q(parcel, mwnVar, mnl.a);
        this.c = (mxc) mic.Q(parcel, mxc.a, mnl.a);
    }
}
