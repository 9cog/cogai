package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class yi extends c3.a {
    public static final Parcelable.Creator<yi> CREATOR = new zi();

    /* renamed from: e  reason: collision with root package name */
    private final int f13990e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f13991f;

    public yi(int i10, boolean z9) {
        this.f13990e = i10;
        this.f13991f = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, this.f13990e);
        c3.c.c(parcel, 2, this.f13991f);
        c3.c.b(parcel, a10);
    }
}
