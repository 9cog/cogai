package o3;

import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.location.LocationRequest;
/* loaded from: classes.dex */
public final class f1 extends a implements g1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public f1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // o3.g1
    public final void C(t3.d dVar, i1 i1Var) {
        Parcel g10 = g();
        n.b(g10, dVar);
        n.c(g10, i1Var);
        l(82, g10);
    }

    @Override // o3.g1
    public final void M0(t3.d dVar, g0 g0Var) {
        Parcel g10 = g();
        n.b(g10, dVar);
        n.b(g10, g0Var);
        l(90, g10);
    }

    @Override // o3.g1
    public final void V(k0 k0Var) {
        Parcel g10 = g();
        n.b(g10, k0Var);
        l(59, g10);
    }

    @Override // o3.g1
    public final void W0(g0 g0Var, LocationRequest locationRequest, a3.d dVar) {
        Parcel g10 = g();
        n.b(g10, g0Var);
        n.b(g10, locationRequest);
        n.c(g10, dVar);
        l(88, g10);
    }

    @Override // o3.g1
    public final void h1(t3.g gVar, c cVar, String str) {
        Parcel g10 = g();
        n.b(g10, gVar);
        n.c(g10, cVar);
        g10.writeString(null);
        l(63, g10);
    }

    @Override // o3.g1
    public final void o0(g0 g0Var, a3.d dVar) {
        Parcel g10 = g();
        n.b(g10, g0Var);
        n.c(g10, dVar);
        l(89, g10);
    }

    @Override // o3.g1
    public final Location p1() {
        Parcel j10 = j(7, g());
        Location location = (Location) n.a(j10, Location.CREATOR);
        j10.recycle();
        return location;
    }
}
