package o3;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
@Deprecated
/* loaded from: classes.dex */
public final class k0 extends c3.a {
    public static final Parcelable.Creator<k0> CREATOR = new l0();

    /* renamed from: e  reason: collision with root package name */
    private final int f12301e;

    /* renamed from: f  reason: collision with root package name */
    private final i0 f12302f;

    /* renamed from: g  reason: collision with root package name */
    private final t3.c0 f12303g;

    /* renamed from: h  reason: collision with root package name */
    private final t3.z f12304h;

    /* renamed from: i  reason: collision with root package name */
    private final PendingIntent f12305i;

    /* renamed from: j  reason: collision with root package name */
    private final e1 f12306j;

    /* renamed from: k  reason: collision with root package name */
    private final String f12307k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k0(int i10, i0 i0Var, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        this.f12301e = i10;
        this.f12302f = i0Var;
        e1 e1Var = null;
        this.f12303g = iBinder != null ? t3.b0.j(iBinder) : null;
        this.f12305i = pendingIntent;
        this.f12304h = iBinder2 != null ? t3.y.j(iBinder2) : null;
        if (iBinder3 != null) {
            IInterface queryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            e1Var = queryLocalInterface instanceof e1 ? (e1) queryLocalInterface : new c1(iBinder3);
        }
        this.f12306j = e1Var;
        this.f12307k = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f12301e;
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, i11);
        c3.c.m(parcel, 2, this.f12302f, i10, false);
        t3.c0 c0Var = this.f12303g;
        c3.c.h(parcel, 3, c0Var == null ? null : c0Var.asBinder(), false);
        c3.c.m(parcel, 4, this.f12305i, i10, false);
        t3.z zVar = this.f12304h;
        c3.c.h(parcel, 5, zVar == null ? null : zVar.asBinder(), false);
        e1 e1Var = this.f12306j;
        c3.c.h(parcel, 6, e1Var != null ? e1Var.asBinder() : null, false);
        c3.c.n(parcel, 8, this.f12307k, false);
        c3.c.b(parcel, a10);
    }
}
