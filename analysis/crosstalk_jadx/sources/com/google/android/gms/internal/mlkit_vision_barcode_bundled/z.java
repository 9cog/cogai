package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class z extends c3.a {
    public static final Parcelable.Creator<z> CREATOR = new u0();

    /* renamed from: e  reason: collision with root package name */
    private final String f6761e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6762f;

    public z(String str, String str2) {
        this.f6761e = str;
        this.f6762f = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, this.f6761e, false);
        c3.c.n(parcel, 2, this.f6762f, false);
        c3.c.b(parcel, a10);
    }
}
