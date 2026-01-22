package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class pi extends c3.a {
    public static final Parcelable.Creator<pi> CREATOR = new ej();

    /* renamed from: e  reason: collision with root package name */
    private final int f13474e;

    /* renamed from: f  reason: collision with root package name */
    private final String f13475f;

    /* renamed from: g  reason: collision with root package name */
    private final String f13476g;

    /* renamed from: h  reason: collision with root package name */
    private final String f13477h;

    public pi(int i10, String str, String str2, String str3) {
        this.f13474e = i10;
        this.f13475f = str;
        this.f13476g = str2;
        this.f13477h = str3;
    }

    public final int b() {
        return this.f13474e;
    }

    public final String c() {
        return this.f13475f;
    }

    public final String d() {
        return this.f13477h;
    }

    public final String e() {
        return this.f13476g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f13474e);
        c3.c.n(parcel, 2, this.f13475f, false);
        c3.c.n(parcel, 3, this.f13476g, false);
        c3.c.n(parcel, 4, this.f13477h, false);
        c3.c.b(parcel, a10);
    }
}
