package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: ijf  reason: default package */
/* loaded from: classes.dex */
public abstract class ijf implements Parcelable {
    public static final Parcelable.Creator CREATOR;

    static {
        ije e = e();
        e.c(true);
        e.c = null;
        e.a();
        CREATOR = new ijd();
    }

    public static ije e() {
        ije ijeVar = new ije();
        ijeVar.c(true);
        return ijeVar;
    }

    public abstract lgq a();

    public abstract boolean b();

    public abstract byte[] c();

    public lgq d() {
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String toString() {
        boolean z;
        kzh kzhVar = new kzh("");
        kzhVar.b("slices", a());
        kzhVar.g("last batch", b());
        if (c() != null) {
            z = true;
        } else {
            z = false;
        }
        kzhVar.g("sync metadata", z);
        return kzhVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelableArray((iny[]) a().toArray(new iny[0]), i);
        parcel.writeInt(b() ? 1 : 0);
        parcel.writeByteArray(c());
    }
}
