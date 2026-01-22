package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class tg extends c3.a {
    public static final Parcelable.Creator<tg> CREATOR = new h();

    /* renamed from: e  reason: collision with root package name */
    public String f13685e;

    /* renamed from: f  reason: collision with root package name */
    public String f13686f;

    /* renamed from: g  reason: collision with root package name */
    public int f13687g;

    public tg() {
    }

    public tg(String str, String str2, int i10) {
        this.f13685e = str;
        this.f13686f = str2;
        this.f13687g = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.n(parcel, 2, this.f13685e, false);
        c3.c.n(parcel, 3, this.f13686f, false);
        c3.c.i(parcel, 4, this.f13687g);
        c3.c.b(parcel, a10);
    }
}
