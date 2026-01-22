package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;
/* loaded from: classes.dex */
class w {

    /* renamed from: d  reason: collision with root package name */
    private static w f537d;

    /* renamed from: a  reason: collision with root package name */
    private final Context f538a;

    /* renamed from: b  reason: collision with root package name */
    private final LocationManager f539b;

    /* renamed from: c  reason: collision with root package name */
    private final a f540c = new a();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f541a;

        /* renamed from: b  reason: collision with root package name */
        long f542b;

        a() {
        }
    }

    w(Context context, LocationManager locationManager) {
        this.f538a = context;
        this.f539b = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w a(Context context) {
        if (f537d == null) {
            Context applicationContext = context.getApplicationContext();
            f537d = new w(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f537d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location c10 = androidx.core.content.j.b(this.f538a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location c11 = androidx.core.content.j.b(this.f538a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (c11 == null || c10 == null) ? c11 != null ? c11 : c10 : c11.getTime() > c10.getTime() ? c11 : c10;
    }

    private Location c(String str) {
        try {
            if (this.f539b.isProviderEnabled(str)) {
                return this.f539b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d("TwilightManager", "Failed to get last known location", e10);
            return null;
        }
    }

    private boolean e() {
        return this.f540c.f542b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j10;
        a aVar = this.f540c;
        long currentTimeMillis = System.currentTimeMillis();
        v b10 = v.b();
        b10.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        b10.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z9 = b10.f536c == 1;
        long j11 = b10.f535b;
        long j12 = b10.f534a;
        b10.a(currentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = b10.f535b;
        if (j11 == -1 || j12 == -1) {
            j10 = 43200000 + currentTimeMillis;
        } else {
            j10 = (currentTimeMillis > j12 ? j13 + 0 : currentTimeMillis > j11 ? j12 + 0 : j11 + 0) + 60000;
        }
        aVar.f541a = z9;
        aVar.f542b = j10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        a aVar = this.f540c;
        if (e()) {
            return aVar.f541a;
        }
        Location b10 = b();
        if (b10 != null) {
            f(b10);
            return aVar.f541a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}
