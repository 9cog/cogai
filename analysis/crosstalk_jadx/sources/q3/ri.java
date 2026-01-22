package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class ri extends c3.a {
    public static final Parcelable.Creator<ri> CREATOR = new kj();

    /* renamed from: e  reason: collision with root package name */
    private final String f13581e;

    /* renamed from: f  reason: collision with root package name */
    private final String f13582f;

    /* renamed from: g  reason: collision with root package name */
    private final String f13583g;

    /* renamed from: h  reason: collision with root package name */
    private final String f13584h;

    /* renamed from: i  reason: collision with root package name */
    private final String f13585i;

    /* renamed from: j  reason: collision with root package name */
    private final String f13586j;

    /* renamed from: k  reason: collision with root package name */
    private final String f13587k;

    public ri(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f13581e = str;
        this.f13582f = str2;
        this.f13583g = str3;
        this.f13584h = str4;
        this.f13585i = str5;
        this.f13586j = str6;
        this.f13587k = str7;
    }

    public final String b() {
        return this.f13584h;
    }

    public final String c() {
        return this.f13581e;
    }

    public final String d() {
        return this.f13586j;
    }

    public final String e() {
        return this.f13585i;
    }

    public final String f() {
        return this.f13583g;
    }

    public final String h() {
        return this.f13582f;
    }

    public final String j() {
        return this.f13587k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, this.f13581e, false);
        c3.c.n(parcel, 2, this.f13582f, false);
        c3.c.n(parcel, 3, this.f13583g, false);
        c3.c.n(parcel, 4, this.f13584h, false);
        c3.c.n(parcel, 5, this.f13585i, false);
        c3.c.n(parcel, 6, this.f13586j, false);
        c3.c.n(parcel, 7, this.f13587k, false);
        c3.c.b(parcel, a10);
    }
}
