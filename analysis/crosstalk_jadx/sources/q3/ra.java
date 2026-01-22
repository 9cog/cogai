package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class ra extends c3.a {
    public static final Parcelable.Creator<ra> CREATOR = new b();

    /* renamed from: e  reason: collision with root package name */
    public int f13555e;

    /* renamed from: f  reason: collision with root package name */
    public String f13556f;

    /* renamed from: g  reason: collision with root package name */
    public String f13557g;

    /* renamed from: h  reason: collision with root package name */
    public String f13558h;

    public ra() {
    }

    public ra(int i10, String str, String str2, String str3) {
        this.f13555e = i10;
        this.f13556f = str;
        this.f13557g = str2;
        this.f13558h = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 2, this.f13555e);
        c3.c.n(parcel, 3, this.f13556f, false);
        c3.c.n(parcel, 4, this.f13557g, false);
        c3.c.n(parcel, 5, this.f13558h, false);
        c3.c.b(parcel, a10);
    }
}
