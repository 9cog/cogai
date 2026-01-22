package t3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public final class i extends c3.a implements z2.l {
    public static final Parcelable.Creator<i> CREATOR = new o();

    /* renamed from: e  reason: collision with root package name */
    private final Status f15500e;

    /* renamed from: f  reason: collision with root package name */
    private final j f15501f;

    public i(Status status, j jVar) {
        this.f15500e = status;
        this.f15501f = jVar;
    }

    @Override // z2.l
    public Status a() {
        return this.f15500e;
    }

    public j b() {
        return this.f15501f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.m(parcel, 1, a(), i10, false);
        c3.c.m(parcel, 2, b(), i10, false);
        c3.c.b(parcel, a10);
    }
}
