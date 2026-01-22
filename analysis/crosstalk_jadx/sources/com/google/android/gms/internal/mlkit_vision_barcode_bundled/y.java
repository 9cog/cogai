package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class y extends c3.a {
    public static final Parcelable.Creator<y> CREATOR = new t0();

    /* renamed from: e  reason: collision with root package name */
    private final String f6753e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6754f;

    public y(String str, String str2) {
        this.f6753e = str;
        this.f6754f = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, this.f6753e, false);
        c3.c.n(parcel, 2, this.f6754f, false);
        c3.c.b(parcel, a10);
    }
}
