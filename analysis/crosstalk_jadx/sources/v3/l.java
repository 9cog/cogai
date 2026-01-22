package v3;

import android.os.Parcel;
import android.os.Parcelable;
import b3.n0;
/* loaded from: classes.dex */
public final class l extends c3.a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* renamed from: e  reason: collision with root package name */
    final int f15748e;

    /* renamed from: f  reason: collision with root package name */
    private final y2.a f15749f;

    /* renamed from: g  reason: collision with root package name */
    private final n0 f15750g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(int i10, y2.a aVar, n0 n0Var) {
        this.f15748e = i10;
        this.f15749f = aVar;
        this.f15750g = n0Var;
    }

    public final y2.a b() {
        return this.f15749f;
    }

    public final n0 c() {
        return this.f15750g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f15748e);
        c3.c.m(parcel, 2, this.f15749f, i10, false);
        c3.c.m(parcel, 3, this.f15750g, i10, false);
        c3.c.b(parcel, a10);
    }
}
