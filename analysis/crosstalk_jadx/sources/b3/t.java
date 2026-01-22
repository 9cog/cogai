package b3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public class t extends c3.a {
    public static final Parcelable.Creator<t> CREATOR = new v0();

    /* renamed from: e  reason: collision with root package name */
    private final int f5681e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f5682f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f5683g;

    /* renamed from: h  reason: collision with root package name */
    private final int f5684h;

    /* renamed from: i  reason: collision with root package name */
    private final int f5685i;

    public t(int i10, boolean z9, boolean z10, int i11, int i12) {
        this.f5681e = i10;
        this.f5682f = z9;
        this.f5683g = z10;
        this.f5684h = i11;
        this.f5685i = i12;
    }

    public int b() {
        return this.f5684h;
    }

    public int c() {
        return this.f5685i;
    }

    public boolean d() {
        return this.f5682f;
    }

    public boolean e() {
        return this.f5683g;
    }

    public int f() {
        return this.f5681e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, f());
        c3.c.c(parcel, 2, d());
        c3.c.c(parcel, 3, e());
        c3.c.i(parcel, 4, b());
        c3.c.i(parcel, 5, c());
        c3.c.b(parcel, a10);
    }
}
