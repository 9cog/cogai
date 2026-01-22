package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class w extends c3.a {
    public static final Parcelable.Creator<w> CREATOR = new r0();

    /* renamed from: e  reason: collision with root package name */
    private final String f6707e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6708f;

    /* renamed from: g  reason: collision with root package name */
    private final String f6709g;

    /* renamed from: h  reason: collision with root package name */
    private final String f6710h;

    /* renamed from: i  reason: collision with root package name */
    private final String f6711i;

    /* renamed from: j  reason: collision with root package name */
    private final String f6712j;

    /* renamed from: k  reason: collision with root package name */
    private final String f6713k;

    public w(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f6707e = str;
        this.f6708f = str2;
        this.f6709g = str3;
        this.f6710h = str4;
        this.f6711i = str5;
        this.f6712j = str6;
        this.f6713k = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, this.f6707e, false);
        c3.c.n(parcel, 2, this.f6708f, false);
        c3.c.n(parcel, 3, this.f6709g, false);
        c3.c.n(parcel, 4, this.f6710h, false);
        c3.c.n(parcel, 5, this.f6711i, false);
        c3.c.n(parcel, 6, this.f6712j, false);
        c3.c.n(parcel, 7, this.f6713k, false);
        c3.c.b(parcel, a10);
    }
}
