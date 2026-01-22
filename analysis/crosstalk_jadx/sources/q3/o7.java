package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class o7 extends c3.a {
    public static final Parcelable.Creator<o7> CREATOR = new sj();

    /* renamed from: e  reason: collision with root package name */
    public String f13405e;

    /* renamed from: f  reason: collision with root package name */
    public String f13406f;

    /* renamed from: g  reason: collision with root package name */
    public String f13407g;

    /* renamed from: h  reason: collision with root package name */
    public String f13408h;

    /* renamed from: i  reason: collision with root package name */
    public String f13409i;

    /* renamed from: j  reason: collision with root package name */
    public n6 f13410j;

    /* renamed from: k  reason: collision with root package name */
    public n6 f13411k;

    public o7() {
    }

    public o7(String str, String str2, String str3, String str4, String str5, n6 n6Var, n6 n6Var2) {
        this.f13405e = str;
        this.f13406f = str2;
        this.f13407g = str3;
        this.f13408h = str4;
        this.f13409i = str5;
        this.f13410j = n6Var;
        this.f13411k = n6Var2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 2, this.f13405e, false);
        c3.c.n(parcel, 3, this.f13406f, false);
        c3.c.n(parcel, 4, this.f13407g, false);
        c3.c.n(parcel, 5, this.f13408h, false);
        c3.c.n(parcel, 6, this.f13409i, false);
        c3.c.m(parcel, 7, this.f13410j, i10, false);
        c3.c.m(parcel, 8, this.f13411k, i10, false);
        c3.c.b(parcel, a10);
    }
}
