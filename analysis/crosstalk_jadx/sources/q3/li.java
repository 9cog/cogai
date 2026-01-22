package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class li extends c3.a {
    public static final Parcelable.Creator<li> CREATOR = new bj();

    /* renamed from: e  reason: collision with root package name */
    private final String f13283e;

    /* renamed from: f  reason: collision with root package name */
    private final String f13284f;

    /* renamed from: g  reason: collision with root package name */
    private final String f13285g;

    /* renamed from: h  reason: collision with root package name */
    private final String f13286h;

    /* renamed from: i  reason: collision with root package name */
    private final String f13287i;

    /* renamed from: j  reason: collision with root package name */
    private final ki f13288j;

    /* renamed from: k  reason: collision with root package name */
    private final ki f13289k;

    public li(String str, String str2, String str3, String str4, String str5, ki kiVar, ki kiVar2) {
        this.f13283e = str;
        this.f13284f = str2;
        this.f13285g = str3;
        this.f13286h = str4;
        this.f13287i = str5;
        this.f13288j = kiVar;
        this.f13289k = kiVar2;
    }

    public final ki b() {
        return this.f13289k;
    }

    public final ki c() {
        return this.f13288j;
    }

    public final String d() {
        return this.f13284f;
    }

    public final String e() {
        return this.f13285g;
    }

    public final String f() {
        return this.f13286h;
    }

    public final String h() {
        return this.f13287i;
    }

    public final String j() {
        return this.f13283e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, this.f13283e, false);
        c3.c.n(parcel, 2, this.f13284f, false);
        c3.c.n(parcel, 3, this.f13285g, false);
        c3.c.n(parcel, 4, this.f13286h, false);
        c3.c.n(parcel, 5, this.f13287i, false);
        c3.c.m(parcel, 6, this.f13288j, i10, false);
        c3.c.m(parcel, 7, this.f13289k, i10, false);
        c3.c.b(parcel, a10);
    }
}
