package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class oi extends c3.a {
    public static final Parcelable.Creator<oi> CREATOR = new dj();

    /* renamed from: e  reason: collision with root package name */
    private final String f13424e;

    /* renamed from: f  reason: collision with root package name */
    private final String f13425f;

    /* renamed from: g  reason: collision with root package name */
    private final String f13426g;

    /* renamed from: h  reason: collision with root package name */
    private final String f13427h;

    /* renamed from: i  reason: collision with root package name */
    private final String f13428i;

    /* renamed from: j  reason: collision with root package name */
    private final String f13429j;

    /* renamed from: k  reason: collision with root package name */
    private final String f13430k;

    /* renamed from: l  reason: collision with root package name */
    private final String f13431l;

    /* renamed from: m  reason: collision with root package name */
    private final String f13432m;

    /* renamed from: n  reason: collision with root package name */
    private final String f13433n;

    /* renamed from: o  reason: collision with root package name */
    private final String f13434o;

    /* renamed from: p  reason: collision with root package name */
    private final String f13435p;

    /* renamed from: q  reason: collision with root package name */
    private final String f13436q;

    /* renamed from: r  reason: collision with root package name */
    private final String f13437r;

    public oi(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f13424e = str;
        this.f13425f = str2;
        this.f13426g = str3;
        this.f13427h = str4;
        this.f13428i = str5;
        this.f13429j = str6;
        this.f13430k = str7;
        this.f13431l = str8;
        this.f13432m = str9;
        this.f13433n = str10;
        this.f13434o = str11;
        this.f13435p = str12;
        this.f13436q = str13;
        this.f13437r = str14;
    }

    public final String b() {
        return this.f13430k;
    }

    public final String c() {
        return this.f13431l;
    }

    public final String d() {
        return this.f13429j;
    }

    public final String e() {
        return this.f13432m;
    }

    public final String f() {
        return this.f13436q;
    }

    public final String h() {
        return this.f13424e;
    }

    public final String j() {
        return this.f13435p;
    }

    public final String l() {
        return this.f13425f;
    }

    public final String s() {
        return this.f13428i;
    }

    public final String t() {
        return this.f13434o;
    }

    public final String v() {
        return this.f13437r;
    }

    public final String w() {
        return this.f13427h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, this.f13424e, false);
        c3.c.n(parcel, 2, this.f13425f, false);
        c3.c.n(parcel, 3, this.f13426g, false);
        c3.c.n(parcel, 4, this.f13427h, false);
        c3.c.n(parcel, 5, this.f13428i, false);
        c3.c.n(parcel, 6, this.f13429j, false);
        c3.c.n(parcel, 7, this.f13430k, false);
        c3.c.n(parcel, 8, this.f13431l, false);
        c3.c.n(parcel, 9, this.f13432m, false);
        c3.c.n(parcel, 10, this.f13433n, false);
        c3.c.n(parcel, 11, this.f13434o, false);
        c3.c.n(parcel, 12, this.f13435p, false);
        c3.c.n(parcel, 13, this.f13436q, false);
        c3.c.n(parcel, 14, this.f13437r, false);
        c3.c.b(parcel, a10);
    }

    public final String x() {
        return this.f13433n;
    }

    public final String y() {
        return this.f13426g;
    }
}
