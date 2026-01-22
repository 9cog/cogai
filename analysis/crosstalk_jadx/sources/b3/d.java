package b3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public class d extends c3.a {
    public static final Parcelable.Creator<d> CREATOR = new y();

    /* renamed from: e  reason: collision with root package name */
    public final int f5569e;

    /* renamed from: f  reason: collision with root package name */
    public final String f5570f;

    public d(int i10, String str) {
        this.f5569e = i10;
        this.f5570f = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return dVar.f5569e == this.f5569e && q.a(dVar.f5570f, this.f5570f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5569e;
    }

    public final String toString() {
        return this.f5569e + ":" + this.f5570f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f5569e;
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, i11);
        c3.c.n(parcel, 2, this.f5570f, false);
        c3.c.b(parcel, a10);
    }
}
