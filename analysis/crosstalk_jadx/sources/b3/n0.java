package b3;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import b3.k;
/* loaded from: classes.dex */
public final class n0 extends c3.a {
    public static final Parcelable.Creator<n0> CREATOR = new o0();

    /* renamed from: e  reason: collision with root package name */
    final int f5652e;

    /* renamed from: f  reason: collision with root package name */
    final IBinder f5653f;

    /* renamed from: g  reason: collision with root package name */
    private final y2.a f5654g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f5655h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f5656i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n0(int i10, IBinder iBinder, y2.a aVar, boolean z9, boolean z10) {
        this.f5652e = i10;
        this.f5653f = iBinder;
        this.f5654g = aVar;
        this.f5655h = z9;
        this.f5656i = z10;
    }

    public final y2.a b() {
        return this.f5654g;
    }

    public final k c() {
        IBinder iBinder = this.f5653f;
        if (iBinder == null) {
            return null;
        }
        return k.a.j(iBinder);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            return this.f5654g.equals(n0Var.f5654g) && q.a(c(), n0Var.c());
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f5652e);
        c3.c.h(parcel, 2, this.f5653f, false);
        c3.c.m(parcel, 3, this.f5654g, i10, false);
        c3.c.c(parcel, 4, this.f5655h);
        c3.c.c(parcel, 5, this.f5656i);
        c3.c.b(parcel, a10);
    }
}
