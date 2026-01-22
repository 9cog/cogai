package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class si extends c3.a {
    public static final Parcelable.Creator<si> CREATOR = new lj();

    /* renamed from: e  reason: collision with root package name */
    private final int f13626e;

    /* renamed from: f  reason: collision with root package name */
    private final String f13627f;

    public si(int i10, String str) {
        this.f13626e = i10;
        this.f13627f = str;
    }

    public final int b() {
        return this.f13626e;
    }

    public final String c() {
        return this.f13627f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f13626e);
        c3.c.n(parcel, 2, this.f13627f, false);
        c3.c.b(parcel, a10);
    }
}
