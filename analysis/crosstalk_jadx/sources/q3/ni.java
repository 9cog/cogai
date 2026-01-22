package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class ni extends c3.a {
    public static final Parcelable.Creator<ni> CREATOR = new cj();

    /* renamed from: e  reason: collision with root package name */
    private final ri f13376e;

    /* renamed from: f  reason: collision with root package name */
    private final String f13377f;

    /* renamed from: g  reason: collision with root package name */
    private final String f13378g;

    /* renamed from: h  reason: collision with root package name */
    private final si[] f13379h;

    /* renamed from: i  reason: collision with root package name */
    private final pi[] f13380i;

    /* renamed from: j  reason: collision with root package name */
    private final String[] f13381j;

    /* renamed from: k  reason: collision with root package name */
    private final ji[] f13382k;

    public ni(ri riVar, String str, String str2, si[] siVarArr, pi[] piVarArr, String[] strArr, ji[] jiVarArr) {
        this.f13376e = riVar;
        this.f13377f = str;
        this.f13378g = str2;
        this.f13379h = siVarArr;
        this.f13380i = piVarArr;
        this.f13381j = strArr;
        this.f13382k = jiVarArr;
    }

    public final ri b() {
        return this.f13376e;
    }

    public final String c() {
        return this.f13377f;
    }

    public final String d() {
        return this.f13378g;
    }

    public final ji[] e() {
        return this.f13382k;
    }

    public final pi[] f() {
        return this.f13380i;
    }

    public final si[] h() {
        return this.f13379h;
    }

    public final String[] j() {
        return this.f13381j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.m(parcel, 1, this.f13376e, i10, false);
        c3.c.n(parcel, 2, this.f13377f, false);
        c3.c.n(parcel, 3, this.f13378g, false);
        c3.c.q(parcel, 4, this.f13379h, i10, false);
        c3.c.q(parcel, 5, this.f13380i, i10, false);
        c3.c.o(parcel, 6, this.f13381j, false);
        c3.c.q(parcel, 7, this.f13382k, i10, false);
        c3.c.b(parcel, a10);
    }
}
