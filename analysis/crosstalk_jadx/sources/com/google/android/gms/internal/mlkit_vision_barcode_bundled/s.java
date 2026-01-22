package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class s extends c3.a {
    public static final Parcelable.Creator<s> CREATOR = new i0();

    /* renamed from: e  reason: collision with root package name */
    private final w f6658e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6659f;

    /* renamed from: g  reason: collision with root package name */
    private final String f6660g;

    /* renamed from: h  reason: collision with root package name */
    private final x[] f6661h;

    /* renamed from: i  reason: collision with root package name */
    private final u[] f6662i;

    /* renamed from: j  reason: collision with root package name */
    private final String[] f6663j;

    /* renamed from: k  reason: collision with root package name */
    private final p[] f6664k;

    public s(w wVar, String str, String str2, x[] xVarArr, u[] uVarArr, String[] strArr, p[] pVarArr) {
        this.f6658e = wVar;
        this.f6659f = str;
        this.f6660g = str2;
        this.f6661h = xVarArr;
        this.f6662i = uVarArr;
        this.f6663j = strArr;
        this.f6664k = pVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.m(parcel, 1, this.f6658e, i10, false);
        c3.c.n(parcel, 2, this.f6659f, false);
        c3.c.n(parcel, 3, this.f6660g, false);
        c3.c.q(parcel, 4, this.f6661h, i10, false);
        c3.c.q(parcel, 5, this.f6662i, i10, false);
        c3.c.o(parcel, 6, this.f6663j, false);
        c3.c.q(parcel, 7, this.f6664k, i10, false);
        c3.c.b(parcel, a10);
    }
}
