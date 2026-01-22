package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class ve extends c3.a {
    public static final Parcelable.Creator<ve> CREATOR = new f();

    /* renamed from: e  reason: collision with root package name */
    public String f13787e;

    /* renamed from: f  reason: collision with root package name */
    public String f13788f;

    public ve() {
    }

    public ve(String str, String str2) {
        this.f13787e = str;
        this.f13788f = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 2, this.f13787e, false);
        c3.c.n(parcel, 3, this.f13788f, false);
        c3.c.b(parcel, a10);
    }
}
