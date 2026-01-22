package q3;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class uh extends c3.a {
    public static final Parcelable.Creator<uh> CREATOR = new mi();

    /* renamed from: e  reason: collision with root package name */
    public int f13728e;

    /* renamed from: f  reason: collision with root package name */
    public String f13729f;

    /* renamed from: g  reason: collision with root package name */
    public String f13730g;

    /* renamed from: h  reason: collision with root package name */
    public int f13731h;

    /* renamed from: i  reason: collision with root package name */
    public Point[] f13732i;

    /* renamed from: j  reason: collision with root package name */
    public ra f13733j;

    /* renamed from: k  reason: collision with root package name */
    public ud f13734k;

    /* renamed from: l  reason: collision with root package name */
    public ve f13735l;

    /* renamed from: m  reason: collision with root package name */
    public tg f13736m;

    /* renamed from: n  reason: collision with root package name */
    public wf f13737n;

    /* renamed from: o  reason: collision with root package name */
    public sb f13738o;

    /* renamed from: p  reason: collision with root package name */
    public o7 f13739p;

    /* renamed from: q  reason: collision with root package name */
    public p8 f13740q;

    /* renamed from: r  reason: collision with root package name */
    public q9 f13741r;

    /* renamed from: s  reason: collision with root package name */
    public byte[] f13742s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f13743t;

    /* renamed from: u  reason: collision with root package name */
    public double f13744u;

    public uh() {
    }

    public uh(int i10, String str, String str2, int i11, Point[] pointArr, ra raVar, ud udVar, ve veVar, tg tgVar, wf wfVar, sb sbVar, o7 o7Var, p8 p8Var, q9 q9Var, byte[] bArr, boolean z9, double d10) {
        this.f13728e = i10;
        this.f13729f = str;
        this.f13742s = bArr;
        this.f13730g = str2;
        this.f13731h = i11;
        this.f13732i = pointArr;
        this.f13743t = z9;
        this.f13744u = d10;
        this.f13733j = raVar;
        this.f13734k = udVar;
        this.f13735l = veVar;
        this.f13736m = tgVar;
        this.f13737n = wfVar;
        this.f13738o = sbVar;
        this.f13739p = o7Var;
        this.f13740q = p8Var;
        this.f13741r = q9Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 2, this.f13728e);
        c3.c.n(parcel, 3, this.f13729f, false);
        c3.c.n(parcel, 4, this.f13730g, false);
        c3.c.i(parcel, 5, this.f13731h);
        c3.c.q(parcel, 6, this.f13732i, i10, false);
        c3.c.m(parcel, 7, this.f13733j, i10, false);
        c3.c.m(parcel, 8, this.f13734k, i10, false);
        c3.c.m(parcel, 9, this.f13735l, i10, false);
        c3.c.m(parcel, 10, this.f13736m, i10, false);
        c3.c.m(parcel, 11, this.f13737n, i10, false);
        c3.c.m(parcel, 12, this.f13738o, i10, false);
        c3.c.m(parcel, 13, this.f13739p, i10, false);
        c3.c.m(parcel, 14, this.f13740q, i10, false);
        c3.c.m(parcel, 15, this.f13741r, i10, false);
        c3.c.e(parcel, 16, this.f13742s, false);
        c3.c.c(parcel, 17, this.f13743t);
        c3.c.f(parcel, 18, this.f13744u);
        c3.c.b(parcel, a10);
    }
}
