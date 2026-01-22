package v3;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public final class b extends c3.a implements z2.l {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* renamed from: e  reason: collision with root package name */
    final int f15741e;

    /* renamed from: f  reason: collision with root package name */
    private int f15742f;

    /* renamed from: g  reason: collision with root package name */
    private Intent f15743g;

    public b() {
        this(2, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(int i10, int i11, Intent intent) {
        this.f15741e = i10;
        this.f15742f = i11;
        this.f15743g = intent;
    }

    @Override // z2.l
    public final Status a() {
        return this.f15742f == 0 ? Status.f6315j : Status.f6319n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f15741e;
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, i11);
        c3.c.i(parcel, 2, this.f15742f);
        c3.c.m(parcel, 3, this.f15743g, i10, false);
        c3.c.b(parcel, a10);
    }
}
