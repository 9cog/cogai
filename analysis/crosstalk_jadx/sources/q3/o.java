package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class o extends c3.a {
    public static final Parcelable.Creator<o> CREATOR = new p();

    /* renamed from: e  reason: collision with root package name */
    public int f13383e;

    /* renamed from: f  reason: collision with root package name */
    public int f13384f;

    /* renamed from: g  reason: collision with root package name */
    public int f13385g;

    /* renamed from: h  reason: collision with root package name */
    public long f13386h;

    /* renamed from: i  reason: collision with root package name */
    public int f13387i;

    public o(int i10, int i11, int i12, long j10, int i13) {
        this.f13383e = i10;
        this.f13384f = i11;
        this.f13385g = i12;
        this.f13386h = j10;
        this.f13387i = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 2, this.f13383e);
        c3.c.i(parcel, 3, this.f13384f);
        c3.c.i(parcel, 4, this.f13385g);
        c3.c.k(parcel, 5, this.f13386h);
        c3.c.i(parcel, 6, this.f13387i);
        c3.c.b(parcel, a10);
    }
}
