package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class qj extends c3.a {
    public static final Parcelable.Creator<qj> CREATOR = new rj();

    /* renamed from: e  reason: collision with root package name */
    private final int f13528e;

    /* renamed from: f  reason: collision with root package name */
    private final int f13529f;

    /* renamed from: g  reason: collision with root package name */
    private final int f13530g;

    /* renamed from: h  reason: collision with root package name */
    private final int f13531h;

    /* renamed from: i  reason: collision with root package name */
    private final long f13532i;

    public qj(int i10, int i11, int i12, int i13, long j10) {
        this.f13528e = i10;
        this.f13529f = i11;
        this.f13530g = i12;
        this.f13531h = i13;
        this.f13532i = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f13528e);
        c3.c.i(parcel, 2, this.f13529f);
        c3.c.i(parcel, 3, this.f13530g);
        c3.c.i(parcel, 4, this.f13531h);
        c3.c.k(parcel, 5, this.f13532i);
        c3.c.b(parcel, a10);
    }
}
