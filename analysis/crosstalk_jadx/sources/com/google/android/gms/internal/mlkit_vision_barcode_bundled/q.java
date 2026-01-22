package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class q extends c3.a {
    public static final Parcelable.Creator<q> CREATOR = new g0();

    /* renamed from: e  reason: collision with root package name */
    private final int f6629e;

    /* renamed from: f  reason: collision with root package name */
    private final int f6630f;

    /* renamed from: g  reason: collision with root package name */
    private final int f6631g;

    /* renamed from: h  reason: collision with root package name */
    private final int f6632h;

    /* renamed from: i  reason: collision with root package name */
    private final int f6633i;

    /* renamed from: j  reason: collision with root package name */
    private final int f6634j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f6635k;

    /* renamed from: l  reason: collision with root package name */
    private final String f6636l;

    public q(int i10, int i11, int i12, int i13, int i14, int i15, boolean z9, String str) {
        this.f6629e = i10;
        this.f6630f = i11;
        this.f6631g = i12;
        this.f6632h = i13;
        this.f6633i = i14;
        this.f6634j = i15;
        this.f6635k = z9;
        this.f6636l = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f6629e);
        c3.c.i(parcel, 2, this.f6630f);
        c3.c.i(parcel, 3, this.f6631g);
        c3.c.i(parcel, 4, this.f6632h);
        c3.c.i(parcel, 5, this.f6633i);
        c3.c.i(parcel, 6, this.f6634j);
        c3.c.c(parcel, 7, this.f6635k);
        c3.c.n(parcel, 8, this.f6636l, false);
        c3.c.b(parcel, a10);
    }
}
