package defpackage;

import android.content.Context;
import android.location.LocationManager;
import com.google.android.apps.miphone.aiai.common.location.impl.AndroidLocationTracker;
import j$.util.Optional;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: egn  reason: default package */
/* loaded from: classes.dex */
public final class egn implements ned {
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, hdy] */
    public static AndroidLocationTracker b(Context context, Optional optional, Optional optional2, Executor executor) {
        ogo.e(context, "context");
        ogo.e(optional, "configReader");
        ogo.e(optional2, "clock");
        lph lphVar = AndroidLocationTracker.a;
        Object systemService = context.getSystemService("location");
        ogo.c(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager locationManager = (LocationManager) systemService;
        optional.isPresent();
        ?? r4 = optional.get();
        optional2.isPresent();
        optional2.get();
        ogo.e(context, "context");
        ogo.e(locationManager, "locationManager");
        final AndroidLocationTracker androidLocationTracker = new AndroidLocationTracker(context, locationManager, r4, executor);
        r4.g(new hel() { // from class: egg
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                egc egcVar = (egc) obj;
                egc egcVar2 = (egc) obj2;
                lhx lhxVar = new lhx();
                if (egcVar.a != egcVar2.a) {
                    lhxVar.c("minTravelDistanceMeters");
                }
                if (egcVar.b != egcVar2.b) {
                    lhxVar.c("minTravelDistanceMeters");
                }
                AndroidLocationTracker androidLocationTracker2 = AndroidLocationTracker.this;
                lhz f = lhxVar.f();
                ogo.d(f, "build(...)");
                ((lpe) AndroidLocationTracker.a.f()).v("Location config changed: %s", egcVar);
                AndroidLocationTracker.a.l().v("Location config changed properties: %s", f);
                androidLocationTracker2.e();
            }
        });
        return androidLocationTracker;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
