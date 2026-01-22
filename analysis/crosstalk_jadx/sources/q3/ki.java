package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class ki extends c3.a {
    public static final Parcelable.Creator<ki> CREATOR = new aj();

    /* renamed from: e  reason: collision with root package name */
    private final int f13244e;

    /* renamed from: f  reason: collision with root package name */
    private final int f13245f;

    /* renamed from: g  reason: collision with root package name */
    private final int f13246g;

    /* renamed from: h  reason: collision with root package name */
    private final int f13247h;

    /* renamed from: i  reason: collision with root package name */
    private final int f13248i;

    /* renamed from: j  reason: collision with root package name */
    private final int f13249j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f13250k;

    /* renamed from: l  reason: collision with root package name */
    private final String f13251l;

    public ki(int i10, int i11, int i12, int i13, int i14, int i15, boolean z9, String str) {
        this.f13244e = i10;
        this.f13245f = i11;
        this.f13246g = i12;
        this.f13247h = i13;
        this.f13248i = i14;
        this.f13249j = i15;
        this.f13250k = z9;
        this.f13251l = str;
    }

    public final int b() {
        return this.f13246g;
    }

    public final int c() {
        return this.f13247h;
    }

    public final int d() {
        return this.f13248i;
    }

    public final int e() {
        return this.f13245f;
    }

    public final int f() {
        return this.f13249j;
    }

    public final int h() {
        return this.f13244e;
    }

    public final String j() {
        return this.f13251l;
    }

    public final boolean l() {
        return this.f13250k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f13244e);
        c3.c.i(parcel, 2, this.f13245f);
        c3.c.i(parcel, 3, this.f13246g);
        c3.c.i(parcel, 4, this.f13247h);
        c3.c.i(parcel, 5, this.f13248i);
        c3.c.i(parcel, 6, this.f13249j);
        c3.c.c(parcel, 7, this.f13250k);
        c3.c.n(parcel, 8, this.f13251l, false);
        c3.c.b(parcel, a10);
    }
}
