package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class ti extends c3.a {
    public static final Parcelable.Creator<ti> CREATOR = new mj();

    /* renamed from: e  reason: collision with root package name */
    private final String f13690e;

    /* renamed from: f  reason: collision with root package name */
    private final String f13691f;

    public ti(String str, String str2) {
        this.f13690e = str;
        this.f13691f = str2;
    }

    public final String b() {
        return this.f13690e;
    }

    public final String c() {
        return this.f13691f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 1, this.f13690e, false);
        c3.c.n(parcel, 2, this.f13691f, false);
        c3.c.b(parcel, a10);
    }
}
