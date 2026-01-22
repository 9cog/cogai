package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class ud extends c3.a {
    public static final Parcelable.Creator<ud> CREATOR = new e();

    /* renamed from: e  reason: collision with root package name */
    public int f13726e;

    /* renamed from: f  reason: collision with root package name */
    public String f13727f;

    public ud() {
    }

    public ud(int i10, String str) {
        this.f13726e = i10;
        this.f13727f = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 2, this.f13726e);
        c3.c.n(parcel, 3, this.f13727f, false);
        c3.c.b(parcel, a10);
    }
}
