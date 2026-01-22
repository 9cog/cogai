package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class r extends c3.a {
    public static final Parcelable.Creator<r> CREATOR = new h0();

    /* renamed from: e  reason: collision with root package name */
    private final String f6645e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6646f;

    /* renamed from: g  reason: collision with root package name */
    private final String f6647g;

    /* renamed from: h  reason: collision with root package name */
    private final String f6648h;

    /* renamed from: i  reason: collision with root package name */
    private final String f6649i;

    /* renamed from: j  reason: collision with root package name */
    private final q f6650j;

    /* renamed from: k  reason: collision with root package name */
    private final q f6651k;

    public r(String str, String str2, String str3, String str4, String str5, q qVar, q qVar2) {
        this.f6645e = str;
        this.f6646f = str2;
        this.f6647g = str3;
        this.f6648h = str4;
        this.f6649i = str5;
        this.f6650j = qVar;
        this.f6651k = qVar2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, this.f6645e, false);
        c3.c.n(parcel, 2, this.f6646f, false);
        c3.c.n(parcel, 3, this.f6647g, false);
        c3.c.n(parcel, 4, this.f6648h, false);
        c3.c.n(parcel, 5, this.f6649i, false);
        c3.c.m(parcel, 6, this.f6650j, i10, false);
        c3.c.m(parcel, 7, this.f6651k, i10, false);
        c3.c.b(parcel, a10);
    }
}
