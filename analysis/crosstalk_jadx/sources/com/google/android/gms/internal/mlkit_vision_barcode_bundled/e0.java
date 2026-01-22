package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class e0 extends c3.a {
    public static final Parcelable.Creator<e0> CREATOR = new f0();

    /* renamed from: e  reason: collision with root package name */
    private final int f6529e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f6530f;

    public e0(int i10, boolean z9) {
        this.f6529e = i10;
        this.f6530f = z9;
    }

    public final int b() {
        return this.f6529e;
    }

    public final boolean c() {
        return this.f6530f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f6529e);
        c3.c.c(parcel, 2, this.f6530f);
        c3.c.b(parcel, a10);
    }
}
