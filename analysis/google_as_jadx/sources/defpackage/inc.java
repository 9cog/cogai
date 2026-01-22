package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: inc  reason: default package */
/* loaded from: classes.dex */
public abstract class inc implements Comparable, Parcelable {
    public static final Parcelable.Creator CREATOR = new inb();

    public static inc c(String str, int i) {
        ina.s("version", i);
        return new ikw(str, i);
    }

    public abstract int a();

    public abstract String b();

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        inc incVar = (inc) obj;
        if (!b().equals(incVar.b())) {
            return b().compareTo(incVar.b());
        }
        return Integer.compare(a(), incVar.a());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String toString() {
        String b = b();
        int a = a();
        return b + "." + a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(b());
        parcel.writeInt(a());
    }
}
