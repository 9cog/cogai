package b3;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class c1 extends c3.a {
    public static final Parcelable.Creator<c1> CREATOR = new d1();

    /* renamed from: e  reason: collision with root package name */
    Bundle f5565e;

    /* renamed from: f  reason: collision with root package name */
    y2.c[] f5566f;

    /* renamed from: g  reason: collision with root package name */
    int f5567g;

    /* renamed from: h  reason: collision with root package name */
    f f5568h;

    public c1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c1(Bundle bundle, y2.c[] cVarArr, int i10, f fVar) {
        this.f5565e = bundle;
        this.f5566f = cVarArr;
        this.f5567g = i10;
        this.f5568h = fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.d(parcel, 1, this.f5565e, false);
        c3.c.q(parcel, 2, this.f5566f, i10, false);
        c3.c.i(parcel, 3, this.f5567g);
        c3.c.m(parcel, 4, this.f5568h, i10, false);
        c3.c.b(parcel, a10);
    }
}
