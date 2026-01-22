package b3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public class p extends c3.a {
    public static final Parcelable.Creator<p> CREATOR = new k0();

    /* renamed from: e  reason: collision with root package name */
    private final int f5663e;

    /* renamed from: f  reason: collision with root package name */
    private final int f5664f;

    /* renamed from: g  reason: collision with root package name */
    private final int f5665g;

    /* renamed from: h  reason: collision with root package name */
    private final long f5666h;

    /* renamed from: i  reason: collision with root package name */
    private final long f5667i;

    /* renamed from: j  reason: collision with root package name */
    private final String f5668j;

    /* renamed from: k  reason: collision with root package name */
    private final String f5669k;

    /* renamed from: l  reason: collision with root package name */
    private final int f5670l;

    /* renamed from: m  reason: collision with root package name */
    private final int f5671m;

    @Deprecated
    public p(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13) {
        this(i10, i11, i12, j10, j11, str, str2, i13, -1);
    }

    public p(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f5663e = i10;
        this.f5664f = i11;
        this.f5665g = i12;
        this.f5666h = j10;
        this.f5667i = j11;
        this.f5668j = str;
        this.f5669k = str2;
        this.f5670l = i13;
        this.f5671m = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f5663e;
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, i11);
        c3.c.i(parcel, 2, this.f5664f);
        c3.c.i(parcel, 3, this.f5665g);
        c3.c.k(parcel, 4, this.f5666h);
        c3.c.k(parcel, 5, this.f5667i);
        c3.c.n(parcel, 6, this.f5668j, false);
        c3.c.n(parcel, 7, this.f5669k, false);
        c3.c.i(parcel, 8, this.f5670l);
        c3.c.i(parcel, 9, this.f5671m);
        c3.c.b(parcel, a10);
    }
}
