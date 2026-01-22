package b3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public class f extends c3.a {
    public static final Parcelable.Creator<f> CREATOR = new e1();

    /* renamed from: e  reason: collision with root package name */
    private final t f5591e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f5592f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f5593g;

    /* renamed from: h  reason: collision with root package name */
    private final int[] f5594h;

    /* renamed from: i  reason: collision with root package name */
    private final int f5595i;

    /* renamed from: j  reason: collision with root package name */
    private final int[] f5596j;

    public f(t tVar, boolean z9, boolean z10, int[] iArr, int i10, int[] iArr2) {
        this.f5591e = tVar;
        this.f5592f = z9;
        this.f5593g = z10;
        this.f5594h = iArr;
        this.f5595i = i10;
        this.f5596j = iArr2;
    }

    public int b() {
        return this.f5595i;
    }

    public int[] c() {
        return this.f5594h;
    }

    public int[] d() {
        return this.f5596j;
    }

    public boolean e() {
        return this.f5592f;
    }

    public boolean f() {
        return this.f5593g;
    }

    public final t h() {
        return this.f5591e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.m(parcel, 1, this.f5591e, i10, false);
        c3.c.c(parcel, 2, e());
        c3.c.c(parcel, 3, f());
        c3.c.j(parcel, 4, c(), false);
        c3.c.i(parcel, 5, b());
        c3.c.j(parcel, 6, d(), false);
        c3.c.b(parcel, a10);
    }
}
