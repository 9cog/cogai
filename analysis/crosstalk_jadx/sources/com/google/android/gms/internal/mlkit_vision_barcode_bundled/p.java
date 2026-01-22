package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class p extends c3.a {
    public static final Parcelable.Creator<p> CREATOR = new o();

    /* renamed from: e  reason: collision with root package name */
    private final int f6609e;

    /* renamed from: f  reason: collision with root package name */
    private final String[] f6610f;

    public p(int i10, String[] strArr) {
        this.f6609e = i10;
        this.f6610f = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f6609e);
        c3.c.o(parcel, 2, this.f6610f, false);
        c3.c.b(parcel, a10);
    }
}
