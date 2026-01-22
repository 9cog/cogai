package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cxj  reason: default package */
/* loaded from: classes.dex */
final class cxj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Parcelable.Creator creator = cxl.CREATOR;
        cxk cxkVar = new cxk();
        cxkVar.a = parcel.readInt();
        int readInt = parcel.readInt();
        boolean z5 = false;
        if (readInt >= 0 && readInt < chv.values().length) {
            z = true;
        } else {
            z = false;
        }
        hgz.ad(z, "Wrong audio source ordinal value: '%s'!", readInt);
        cxkVar.b = chv.values()[readInt];
        cxkVar.b(parcel.readString());
        cxkVar.d = parcel.readInt();
        cxkVar.e = Optional.of(Long.valueOf(parcel.readLong()));
        if (parcel.readByte() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        cxkVar.f = z2;
        if (parcel.readByte() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        cxkVar.g = z3;
        if (parcel.readByte() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        cxkVar.h = z4;
        if (parcel.readByte() == 1) {
            z5 = true;
        }
        cxkVar.i = z5;
        cxkVar.j = parcel.readString();
        cxkVar.c(parcel.readString());
        cxkVar.a(parcel.readString());
        return new cxl(cxkVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new cxl[i];
    }
}
