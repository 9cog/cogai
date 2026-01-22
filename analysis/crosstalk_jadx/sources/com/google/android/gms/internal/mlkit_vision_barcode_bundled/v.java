package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class v extends c3.a {
    public static final Parcelable.Creator<v> CREATOR = new l0();

    /* renamed from: e  reason: collision with root package name */
    private final double f6698e;

    /* renamed from: f  reason: collision with root package name */
    private final double f6699f;

    public v(double d10, double d11) {
        this.f6698e = d10;
        this.f6699f = d11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.f(parcel, 1, this.f6698e);
        c3.c.f(parcel, 2, this.f6699f);
        c3.c.b(parcel, a10);
    }
}
