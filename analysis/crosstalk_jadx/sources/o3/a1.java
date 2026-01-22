package o3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public final class a1 extends c3.a implements z2.l {

    /* renamed from: e  reason: collision with root package name */
    private final Status f12274e;

    /* renamed from: f  reason: collision with root package name */
    public static final a1 f12273f = new a1(Status.f6315j);
    public static final Parcelable.Creator<a1> CREATOR = new b1();

    public a1(Status status) {
        this.f12274e = status;
    }

    @Override // z2.l
    public final Status a() {
        return this.f12274e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.m(parcel, 1, this.f12274e, i10, false);
        c3.c.b(parcel, a10);
    }
}
