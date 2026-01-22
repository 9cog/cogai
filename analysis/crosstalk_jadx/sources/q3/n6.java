package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class n6 extends c3.a {
    public static final Parcelable.Creator<n6> CREATOR = new nj();

    /* renamed from: e  reason: collision with root package name */
    public int f13341e;

    /* renamed from: f  reason: collision with root package name */
    public int f13342f;

    /* renamed from: g  reason: collision with root package name */
    public int f13343g;

    /* renamed from: h  reason: collision with root package name */
    public int f13344h;

    /* renamed from: i  reason: collision with root package name */
    public int f13345i;

    /* renamed from: j  reason: collision with root package name */
    public int f13346j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f13347k;

    /* renamed from: l  reason: collision with root package name */
    public String f13348l;

    public n6() {
    }

    public n6(int i10, int i11, int i12, int i13, int i14, int i15, boolean z9, String str) {
        this.f13341e = i10;
        this.f13342f = i11;
        this.f13343g = i12;
        this.f13344h = i13;
        this.f13345i = i14;
        this.f13346j = i15;
        this.f13347k = z9;
        this.f13348l = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 2, this.f13341e);
        c3.c.i(parcel, 3, this.f13342f);
        c3.c.i(parcel, 4, this.f13343g);
        c3.c.i(parcel, 5, this.f13344h);
        c3.c.i(parcel, 6, this.f13345i);
        c3.c.i(parcel, 7, this.f13346j);
        c3.c.c(parcel, 8, this.f13347k);
        c3.c.n(parcel, 9, this.f13348l, false);
        c3.c.b(parcel, a10);
    }
}
