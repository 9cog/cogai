package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class qi extends c3.a {
    public static final Parcelable.Creator<qi> CREATOR = new fj();

    /* renamed from: e  reason: collision with root package name */
    private final double f13526e;

    /* renamed from: f  reason: collision with root package name */
    private final double f13527f;

    public qi(double d10, double d11) {
        this.f13526e = d10;
        this.f13527f = d11;
    }

    public final double b() {
        return this.f13526e;
    }

    public final double c() {
        return this.f13527f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.f(parcel, 1, this.f13526e);
        c3.c.f(parcel, 2, this.f13527f);
        c3.c.b(parcel, a10);
    }
}
