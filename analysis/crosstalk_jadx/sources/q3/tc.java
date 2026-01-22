package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class tc extends c3.a {
    public static final Parcelable.Creator<tc> CREATOR = new d();

    /* renamed from: e  reason: collision with root package name */
    public String f13673e;

    /* renamed from: f  reason: collision with root package name */
    public String f13674f;

    /* renamed from: g  reason: collision with root package name */
    public String f13675g;

    /* renamed from: h  reason: collision with root package name */
    public String f13676h;

    /* renamed from: i  reason: collision with root package name */
    public String f13677i;

    /* renamed from: j  reason: collision with root package name */
    public String f13678j;

    /* renamed from: k  reason: collision with root package name */
    public String f13679k;

    public tc() {
    }

    public tc(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f13673e = str;
        this.f13674f = str2;
        this.f13675g = str3;
        this.f13676h = str4;
        this.f13677i = str5;
        this.f13678j = str6;
        this.f13679k = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 2, this.f13673e, false);
        c3.c.n(parcel, 3, this.f13674f, false);
        c3.c.n(parcel, 4, this.f13675g, false);
        c3.c.n(parcel, 5, this.f13676h, false);
        c3.c.n(parcel, 6, this.f13677i, false);
        c3.c.n(parcel, 7, this.f13678j, false);
        c3.c.n(parcel, 8, this.f13679k, false);
        c3.c.b(parcel, a10);
    }
}
