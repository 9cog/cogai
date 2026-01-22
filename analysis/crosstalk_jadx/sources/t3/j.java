package t3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class j extends c3.a {
    public static final Parcelable.Creator<j> CREATOR = new p();

    /* renamed from: e  reason: collision with root package name */
    private final boolean f15502e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f15503f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f15504g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f15505h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f15506i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f15507j;

    public j(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f15502e = z9;
        this.f15503f = z10;
        this.f15504g = z11;
        this.f15505h = z12;
        this.f15506i = z13;
        this.f15507j = z14;
    }

    public boolean b() {
        return this.f15507j;
    }

    public boolean c() {
        return this.f15504g;
    }

    public boolean d() {
        return this.f15505h;
    }

    public boolean e() {
        return this.f15502e;
    }

    public boolean f() {
        return this.f15506i;
    }

    public boolean h() {
        return this.f15503f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.c(parcel, 1, e());
        c3.c.c(parcel, 2, h());
        c3.c.c(parcel, 3, c());
        c3.c.c(parcel, 4, d());
        c3.c.c(parcel, 5, f());
        c3.c.c(parcel, 6, b());
        c3.c.b(parcel, a10);
    }
}
