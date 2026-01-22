package e3;

import android.os.Parcel;
import android.os.Parcelable;
import b3.r;
/* loaded from: classes.dex */
public class h extends c3.a {
    public static final Parcelable.Creator<h> CREATOR = new m();

    /* renamed from: e  reason: collision with root package name */
    private final int f8370e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8371f;

    /* renamed from: g  reason: collision with root package name */
    private final Long f8372g;

    /* renamed from: h  reason: collision with root package name */
    private final Long f8373h;

    /* renamed from: i  reason: collision with root package name */
    private final int f8374i;

    /* renamed from: j  reason: collision with root package name */
    private final a f8375j;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final long f8376a;

        /* renamed from: b  reason: collision with root package name */
        private final long f8377b;

        a(long j10, long j11) {
            r.m(j11);
            this.f8376a = j10;
            this.f8377b = j11;
        }
    }

    public h(int i10, int i11, Long l10, Long l11, int i12) {
        this.f8370e = i10;
        this.f8371f = i11;
        this.f8372g = l10;
        this.f8373h = l11;
        this.f8374i = i12;
        this.f8375j = (l10 == null || l11 == null || l11.longValue() == 0) ? null : new a(l10.longValue(), l11.longValue());
    }

    public int b() {
        return this.f8374i;
    }

    public int c() {
        return this.f8371f;
    }

    public int d() {
        return this.f8370e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, d());
        c3.c.i(parcel, 2, c());
        c3.c.l(parcel, 3, this.f8372g, false);
        c3.c.l(parcel, 4, this.f8373h, false);
        c3.c.i(parcel, 5, b());
        c3.c.b(parcel, a10);
    }
}
