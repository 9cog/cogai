package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class w0 extends c3.a {
    public static final Parcelable.Creator<w0> CREATOR = new x0();

    /* renamed from: e  reason: collision with root package name */
    private final int f6714e;

    /* renamed from: f  reason: collision with root package name */
    private final int f6715f;

    /* renamed from: g  reason: collision with root package name */
    private final int f6716g;

    /* renamed from: h  reason: collision with root package name */
    private final int f6717h;

    /* renamed from: i  reason: collision with root package name */
    private final long f6718i;

    public w0(int i10, int i11, int i12, int i13, long j10) {
        this.f6714e = i10;
        this.f6715f = i11;
        this.f6716g = i12;
        this.f6717h = i13;
        this.f6718i = j10;
    }

    public final int b() {
        return this.f6716g;
    }

    public final int c() {
        return this.f6714e;
    }

    public final int d() {
        return this.f6717h;
    }

    public final int e() {
        return this.f6715f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f6714e);
        c3.c.i(parcel, 2, this.f6715f);
        c3.c.i(parcel, 3, this.f6716g);
        c3.c.i(parcel, 4, this.f6717h);
        c3.c.k(parcel, 5, this.f6718i);
        c3.c.b(parcel, a10);
    }
}
