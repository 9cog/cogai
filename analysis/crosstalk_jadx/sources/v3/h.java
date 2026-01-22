package v3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.List;
/* loaded from: classes.dex */
public final class h extends c3.a implements z2.l {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* renamed from: e  reason: collision with root package name */
    private final List f15744e;

    /* renamed from: f  reason: collision with root package name */
    private final String f15745f;

    public h(List list, String str) {
        this.f15744e = list;
        this.f15745f = str;
    }

    @Override // z2.l
    public final Status a() {
        return this.f15745f != null ? Status.f6315j : Status.f6319n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.f15744e;
        int a10 = c3.c.a(parcel);
        c3.c.p(parcel, 1, list, false);
        c3.c.n(parcel, 2, this.f15745f, false);
        c3.c.b(parcel, a10);
    }
}
