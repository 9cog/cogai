package o3;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class g0 extends c3.a {
    public static final Parcelable.Creator<g0> CREATOR = new h0();

    /* renamed from: e  reason: collision with root package name */
    private final int f12285e;

    /* renamed from: f  reason: collision with root package name */
    private final IBinder f12286f;

    /* renamed from: g  reason: collision with root package name */
    private final IBinder f12287g;

    /* renamed from: h  reason: collision with root package name */
    private final PendingIntent f12288h;

    /* renamed from: i  reason: collision with root package name */
    private final String f12289i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g0(int i10, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.f12285e = i10;
        this.f12286f = iBinder;
        this.f12287g = iBinder2;
        this.f12288h = pendingIntent;
        this.f12289i = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [t3.z, android.os.IBinder] */
    public static g0 b(IInterface iInterface, t3.z zVar, String str) {
        if (iInterface == null) {
            iInterface = null;
        }
        return new g0(2, iInterface, zVar, null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static g0 c(i1 i1Var) {
        return new g0(4, null, i1Var, null, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f12285e;
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, i11);
        c3.c.h(parcel, 2, this.f12286f, false);
        c3.c.h(parcel, 3, this.f12287g, false);
        c3.c.m(parcel, 4, this.f12288h, i10, false);
        c3.c.n(parcel, 6, this.f12289i, false);
        c3.c.b(parcel, a10);
    }
}
