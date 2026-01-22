package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.google.android.apps.miphone.aiai.common.location.impl.AndroidLocationTracker;
/* compiled from: PG */
/* renamed from: egh  reason: default package */
/* loaded from: classes.dex */
public final class egh implements LocationListener {
    final /* synthetic */ AndroidLocationTracker a;

    public egh(AndroidLocationTracker androidLocationTracker) {
        this.a = androidLocationTracker;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        ogo.e(location, "location");
        ((lpe) AndroidLocationTracker.a.f()).s("Location change notification received from provider");
        this.a.h(location);
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        ogo.e(str, "provider");
        AndroidLocationTracker.a.l().v("Location provider %s disabled", str);
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        ogo.e(str, "provider");
        AndroidLocationTracker.a.l().v("Location provider %s enabled", str);
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
        ogo.e(str, "provider");
        ogo.e(bundle, "extras");
    }
}
