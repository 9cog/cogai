package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class x extends c3.a {
    public static final Parcelable.Creator<x> CREATOR = new s0();

    /* renamed from: e  reason: collision with root package name */
    private final int f6742e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6743f;

    public x(int i10, String str) {
        this.f6742e = i10;
        this.f6743f = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f6742e);
        c3.c.n(parcel, 2, this.f6743f, false);
        c3.c.b(parcel, a10);
    }
}
