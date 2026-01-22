package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class wf extends c3.a {
    public static final Parcelable.Creator<wf> CREATOR = new g();

    /* renamed from: e  reason: collision with root package name */
    public String f13887e;

    /* renamed from: f  reason: collision with root package name */
    public String f13888f;

    public wf() {
    }

    public wf(String str, String str2) {
        this.f13887e = str;
        this.f13888f = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 2, this.f13887e, false);
        c3.c.n(parcel, 3, this.f13888f, false);
        c3.c.b(parcel, a10);
    }
}
