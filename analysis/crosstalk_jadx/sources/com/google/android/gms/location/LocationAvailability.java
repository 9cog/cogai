package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import b3.q;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import t3.r;
/* loaded from: classes.dex */
public final class LocationAvailability extends c3.a implements ReflectedParcelable {

    /* renamed from: e  reason: collision with root package name */
    private final int f6987e;

    /* renamed from: f  reason: collision with root package name */
    private final int f6988f;

    /* renamed from: g  reason: collision with root package name */
    private final long f6989g;

    /* renamed from: h  reason: collision with root package name */
    final int f6990h;

    /* renamed from: i  reason: collision with root package name */
    private final r[] f6991i;

    /* renamed from: j  reason: collision with root package name */
    public static final LocationAvailability f6985j = new LocationAvailability(0, 1, 1, 0, null, true);

    /* renamed from: k  reason: collision with root package name */
    public static final LocationAvailability f6986k = new LocationAvailability(1000, 1, 1, 0, null, false);
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocationAvailability(int i10, int i11, int i12, long j10, r[] rVarArr, boolean z9) {
        this.f6990h = i10 < 1000 ? 0 : 1000;
        this.f6987e = i11;
        this.f6988f = i12;
        this.f6989g = j10;
        this.f6991i = rVarArr;
    }

    public boolean b() {
        return this.f6990h < 1000;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f6987e == locationAvailability.f6987e && this.f6988f == locationAvailability.f6988f && this.f6989g == locationAvailability.f6989g && this.f6990h == locationAvailability.f6990h && Arrays.equals(this.f6991i, locationAvailability.f6991i)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return q.b(Integer.valueOf(this.f6990h));
    }

    public String toString() {
        boolean b10 = b();
        StringBuilder sb = new StringBuilder(String.valueOf(b10).length() + 22);
        sb.append("LocationAvailability[");
        sb.append(b10);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f6987e;
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, i11);
        c3.c.i(parcel, 2, this.f6988f);
        c3.c.k(parcel, 3, this.f6989g);
        c3.c.i(parcel, 4, this.f6990h);
        c3.c.q(parcel, 5, this.f6991i, i10, false);
        c3.c.c(parcel, 6, b());
        c3.c.b(parcel, a10);
    }
}
