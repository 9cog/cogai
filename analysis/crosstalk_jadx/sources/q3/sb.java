package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class sb extends c3.a {
    public static final Parcelable.Creator<sb> CREATOR = new c();

    /* renamed from: e  reason: collision with root package name */
    public double f13622e;

    /* renamed from: f  reason: collision with root package name */
    public double f13623f;

    public sb() {
    }

    public sb(double d10, double d11) {
        this.f13622e = d10;
        this.f13623f = d11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.f(parcel, 2, this.f13622e);
        c3.c.f(parcel, 3, this.f13623f);
        c3.c.b(parcel, a10);
    }
}
