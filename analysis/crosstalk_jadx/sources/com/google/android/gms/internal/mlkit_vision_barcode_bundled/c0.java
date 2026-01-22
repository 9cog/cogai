package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class c0 extends c3.a {
    public static final Parcelable.Creator<c0> CREATOR = new d0();

    /* renamed from: e  reason: collision with root package name */
    private final int f6503e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6504f;

    /* renamed from: g  reason: collision with root package name */
    private final String f6505g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f6506h;

    /* renamed from: i  reason: collision with root package name */
    private final Point[] f6507i;

    /* renamed from: j  reason: collision with root package name */
    private final int f6508j;

    /* renamed from: k  reason: collision with root package name */
    private final u f6509k;

    /* renamed from: l  reason: collision with root package name */
    private final x f6510l;

    /* renamed from: m  reason: collision with root package name */
    private final y f6511m;

    /* renamed from: n  reason: collision with root package name */
    private final a0 f6512n;

    /* renamed from: o  reason: collision with root package name */
    private final z f6513o;

    /* renamed from: p  reason: collision with root package name */
    private final v f6514p;

    /* renamed from: q  reason: collision with root package name */
    private final r f6515q;

    /* renamed from: r  reason: collision with root package name */
    private final s f6516r;

    /* renamed from: s  reason: collision with root package name */
    private final t f6517s;

    public c0(int i10, String str, String str2, byte[] bArr, Point[] pointArr, int i11, u uVar, x xVar, y yVar, a0 a0Var, z zVar, v vVar, r rVar, s sVar, t tVar) {
        this.f6503e = i10;
        this.f6504f = str;
        this.f6505g = str2;
        this.f6506h = bArr;
        this.f6507i = pointArr;
        this.f6508j = i11;
        this.f6509k = uVar;
        this.f6510l = xVar;
        this.f6511m = yVar;
        this.f6512n = a0Var;
        this.f6513o = zVar;
        this.f6514p = vVar;
        this.f6515q = rVar;
        this.f6516r = sVar;
        this.f6517s = tVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f6503e);
        c3.c.n(parcel, 2, this.f6504f, false);
        c3.c.n(parcel, 3, this.f6505g, false);
        c3.c.e(parcel, 4, this.f6506h, false);
        c3.c.q(parcel, 5, this.f6507i, i10, false);
        c3.c.i(parcel, 6, this.f6508j);
        c3.c.m(parcel, 7, this.f6509k, i10, false);
        c3.c.m(parcel, 8, this.f6510l, i10, false);
        c3.c.m(parcel, 9, this.f6511m, i10, false);
        c3.c.m(parcel, 10, this.f6512n, i10, false);
        c3.c.m(parcel, 11, this.f6513o, i10, false);
        c3.c.m(parcel, 12, this.f6514p, i10, false);
        c3.c.m(parcel, 13, this.f6515q, i10, false);
        c3.c.m(parcel, 14, this.f6516r, i10, false);
        c3.c.m(parcel, 15, this.f6517s, i10, false);
        c3.c.b(parcel, a10);
    }
}
