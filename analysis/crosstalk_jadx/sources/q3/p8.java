package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class p8 extends c3.a {
    public static final Parcelable.Creator<p8> CREATOR = new tj();

    /* renamed from: e  reason: collision with root package name */
    public tc f13454e;

    /* renamed from: f  reason: collision with root package name */
    public String f13455f;

    /* renamed from: g  reason: collision with root package name */
    public String f13456g;

    /* renamed from: h  reason: collision with root package name */
    public ud[] f13457h;

    /* renamed from: i  reason: collision with root package name */
    public ra[] f13458i;

    /* renamed from: j  reason: collision with root package name */
    public String[] f13459j;

    /* renamed from: k  reason: collision with root package name */
    public m5[] f13460k;

    public p8() {
    }

    public p8(tc tcVar, String str, String str2, ud[] udVarArr, ra[] raVarArr, String[] strArr, m5[] m5VarArr) {
        this.f13454e = tcVar;
        this.f13455f = str;
        this.f13456g = str2;
        this.f13457h = udVarArr;
        this.f13458i = raVarArr;
        this.f13459j = strArr;
        this.f13460k = m5VarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.m(parcel, 2, this.f13454e, i10, false);
        c3.c.n(parcel, 3, this.f13455f, false);
        c3.c.n(parcel, 4, this.f13456g, false);
        c3.c.q(parcel, 5, this.f13457h, i10, false);
        c3.c.q(parcel, 6, this.f13458i, i10, false);
        c3.c.o(parcel, 7, this.f13459j, false);
        c3.c.q(parcel, 8, this.f13460k, i10, false);
        c3.c.b(parcel, a10);
    }
}
