package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class ji extends c3.a {
    public static final Parcelable.Creator<ji> CREATOR = new ii();

    /* renamed from: e  reason: collision with root package name */
    private final int f13208e;

    /* renamed from: f  reason: collision with root package name */
    private final String[] f13209f;

    public ji(int i10, String[] strArr) {
        this.f13208e = i10;
        this.f13209f = strArr;
    }

    public final int b() {
        return this.f13208e;
    }

    public final String[] c() {
        return this.f13209f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f13208e);
        c3.c.o(parcel, 2, this.f13209f, false);
        c3.c.b(parcel, a10);
    }
}
