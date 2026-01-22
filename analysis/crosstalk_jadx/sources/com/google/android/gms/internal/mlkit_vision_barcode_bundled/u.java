package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class u extends c3.a {
    public static final Parcelable.Creator<u> CREATOR = new k0();

    /* renamed from: e  reason: collision with root package name */
    private final int f6687e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6688f;

    /* renamed from: g  reason: collision with root package name */
    private final String f6689g;

    /* renamed from: h  reason: collision with root package name */
    private final String f6690h;

    public u(int i10, String str, String str2, String str3) {
        this.f6687e = i10;
        this.f6688f = str;
        this.f6689g = str2;
        this.f6690h = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f6687e);
        c3.c.n(parcel, 2, this.f6688f, false);
        c3.c.n(parcel, 3, this.f6689g, false);
        c3.c.n(parcel, 4, this.f6690h, false);
        c3.c.b(parcel, a10);
    }
}
