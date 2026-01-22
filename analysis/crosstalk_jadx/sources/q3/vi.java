package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class vi extends c3.a {
    public static final Parcelable.Creator<vi> CREATOR = new pj();

    /* renamed from: e  reason: collision with root package name */
    private final String f13792e;

    /* renamed from: f  reason: collision with root package name */
    private final String f13793f;

    /* renamed from: g  reason: collision with root package name */
    private final int f13794g;

    public vi(String str, String str2, int i10) {
        this.f13792e = str;
        this.f13793f = str2;
        this.f13794g = i10;
    }

    public final int b() {
        return this.f13794g;
    }

    public final String c() {
        return this.f13793f;
    }

    public final String d() {
        return this.f13792e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, this.f13792e, false);
        c3.c.n(parcel, 2, this.f13793f, false);
        c3.c.i(parcel, 3, this.f13794g);
        c3.c.b(parcel, a10);
    }
}
