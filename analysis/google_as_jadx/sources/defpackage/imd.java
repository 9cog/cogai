package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: imd  reason: default package */
/* loaded from: classes.dex */
public abstract class imd implements Parcelable {
    public static final Parcelable.Creator CREATOR = new imb();

    public static imc j() {
        imc imcVar = new imc();
        imcVar.b = null;
        imcVar.d(0);
        imcVar.c(0);
        imcVar.f(0);
        imcVar.b(0);
        imcVar.g(0);
        imcVar.e(ilx.a);
        return imcVar;
    }

    public abstract int a();

    public abstract int b();

    public abstract int c();

    public abstract int d();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public abstract int e();

    public abstract ilx f();

    public abstract lgq g();

    public abstract String h();

    public abstract String i();

    public String toString() {
        kzh kzhVar = new kzh("");
        kzhVar.d();
        kzhVar.b("url", i());
        kzhVar.b("const", ina.b(c(), b(), d(), a()));
        kzhVar.b("flags", ina.m(e()));
        kzhVar.b("scheme", h());
        kzhVar.b("val", g());
        kzhVar.e("extras", f().c().size());
        return kzhVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(i());
        parcel.writeString(h());
        parcel.writeInt(c());
        parcel.writeInt(b());
        parcel.writeInt(d());
        parcel.writeInt(a());
        parcel.writeInt(e());
        parcel.writeStringList(g());
    }
}
