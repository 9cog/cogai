package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class ui extends c3.a {
    public static final Parcelable.Creator<ui> CREATOR = new oj();

    /* renamed from: e  reason: collision with root package name */
    private final String f13745e;

    /* renamed from: f  reason: collision with root package name */
    private final String f13746f;

    public ui(String str, String str2) {
        this.f13745e = str;
        this.f13746f = str2;
    }

    public final String b() {
        return this.f13745e;
    }

    public final String c() {
        return this.f13746f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, this.f13745e, false);
        c3.c.n(parcel, 2, this.f13746f, false);
        c3.c.b(parcel, a10);
    }
}
