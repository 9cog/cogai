package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class a0 extends c3.a {
    public static final Parcelable.Creator<a0> CREATOR = new v0();

    /* renamed from: e  reason: collision with root package name */
    private final String f6486e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6487f;

    /* renamed from: g  reason: collision with root package name */
    private final int f6488g;

    public a0(String str, String str2, int i10) {
        this.f6486e = str;
        this.f6487f = str2;
        this.f6488g = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, this.f6486e, false);
        c3.c.n(parcel, 2, this.f6487f, false);
        c3.c.i(parcel, 3, this.f6488g);
        c3.c.b(parcel, a10);
    }
}
