package q3;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class wi extends c3.a {
    public static final Parcelable.Creator<wi> CREATOR = new xi();

    /* renamed from: e  reason: collision with root package name */
    private final int f13890e;

    /* renamed from: f  reason: collision with root package name */
    private final String f13891f;

    /* renamed from: g  reason: collision with root package name */
    private final String f13892g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f13893h;

    /* renamed from: i  reason: collision with root package name */
    private final Point[] f13894i;

    /* renamed from: j  reason: collision with root package name */
    private final int f13895j;

    /* renamed from: k  reason: collision with root package name */
    private final pi f13896k;

    /* renamed from: l  reason: collision with root package name */
    private final si f13897l;

    /* renamed from: m  reason: collision with root package name */
    private final ti f13898m;

    /* renamed from: n  reason: collision with root package name */
    private final vi f13899n;

    /* renamed from: o  reason: collision with root package name */
    private final ui f13900o;

    /* renamed from: p  reason: collision with root package name */
    private final qi f13901p;

    /* renamed from: q  reason: collision with root package name */
    private final li f13902q;

    /* renamed from: r  reason: collision with root package name */
    private final ni f13903r;

    /* renamed from: s  reason: collision with root package name */
    private final oi f13904s;

    public wi(int i10, String str, String str2, byte[] bArr, Point[] pointArr, int i11, pi piVar, si siVar, ti tiVar, vi viVar, ui uiVar, qi qiVar, li liVar, ni niVar, oi oiVar) {
        this.f13890e = i10;
        this.f13891f = str;
        this.f13892g = str2;
        this.f13893h = bArr;
        this.f13894i = pointArr;
        this.f13895j = i11;
        this.f13896k = piVar;
        this.f13897l = siVar;
        this.f13898m = tiVar;
        this.f13899n = viVar;
        this.f13900o = uiVar;
        this.f13901p = qiVar;
        this.f13902q = liVar;
        this.f13903r = niVar;
        this.f13904s = oiVar;
    }

    public final int b() {
        return this.f13890e;
    }

    public final int c() {
        return this.f13895j;
    }

    public final li d() {
        return this.f13902q;
    }

    public final ni e() {
        return this.f13903r;
    }

    public final oi f() {
        return this.f13904s;
    }

    public final pi h() {
        return this.f13896k;
    }

    public final qi j() {
        return this.f13901p;
    }

    public final si l() {
        return this.f13897l;
    }

    public final ti s() {
        return this.f13898m;
    }

    public final ui t() {
        return this.f13900o;
    }

    public final vi v() {
        return this.f13899n;
    }

    public final String w() {
        return this.f13891f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f13890e);
        c3.c.n(parcel, 2, this.f13891f, false);
        c3.c.n(parcel, 3, this.f13892g, false);
        c3.c.e(parcel, 4, this.f13893h, false);
        c3.c.q(parcel, 5, this.f13894i, i10, false);
        c3.c.i(parcel, 6, this.f13895j);
        c3.c.m(parcel, 7, this.f13896k, i10, false);
        c3.c.m(parcel, 8, this.f13897l, i10, false);
        c3.c.m(parcel, 9, this.f13898m, i10, false);
        c3.c.m(parcel, 10, this.f13899n, i10, false);
        c3.c.m(parcel, 11, this.f13900o, i10, false);
        c3.c.m(parcel, 12, this.f13901p, i10, false);
        c3.c.m(parcel, 13, this.f13902q, i10, false);
        c3.c.m(parcel, 14, this.f13903r, i10, false);
        c3.c.m(parcel, 15, this.f13904s, i10, false);
        c3.c.b(parcel, a10);
    }

    public final String x() {
        return this.f13892g;
    }

    public final byte[] y() {
        return this.f13893h;
    }

    public final Point[] z() {
        return this.f13894i;
    }
}
