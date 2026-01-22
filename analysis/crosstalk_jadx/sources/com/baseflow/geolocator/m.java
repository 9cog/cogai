package com.baseflow.geolocator;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.util.Log;
import f2.c0;
import f2.p;
import f2.s;
import f2.t;
import f7.d;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m implements d.InterfaceC0126d {

    /* renamed from: e  reason: collision with root package name */
    private final g2.b f6267e;

    /* renamed from: f  reason: collision with root package name */
    private f7.d f6268f;

    /* renamed from: g  reason: collision with root package name */
    private Context f6269g;

    /* renamed from: h  reason: collision with root package name */
    private Activity f6270h;

    /* renamed from: i  reason: collision with root package name */
    private GeolocatorLocationService f6271i;

    /* renamed from: j  reason: collision with root package name */
    private f2.k f6272j;

    /* renamed from: k  reason: collision with root package name */
    private p f6273k;

    public m(g2.b bVar, f2.k kVar) {
        this.f6267e = bVar;
        this.f6272j = kVar;
    }

    private void e(boolean z9) {
        f2.k kVar;
        Log.e("FlutterGeolocator", "Geolocator position updates stopped");
        GeolocatorLocationService geolocatorLocationService = this.f6271i;
        if (geolocatorLocationService == null || !geolocatorLocationService.c(z9)) {
            Log.e("FlutterGeolocator", "There is still another flutter engine connected, not stopping location service");
        } else {
            this.f6271i.q();
            this.f6271i.e();
        }
        p pVar = this.f6273k;
        if (pVar == null || (kVar = this.f6272j) == null) {
            return;
        }
        kVar.g(pVar);
        this.f6273k = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(d.b bVar, Location location) {
        bVar.success(s.b(location));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(d.b bVar, e2.b bVar2) {
        bVar.error(bVar2.toString(), bVar2.i(), null);
    }

    @Override // f7.d.InterfaceC0126d
    public void a(Object obj) {
        e(true);
    }

    @Override // f7.d.InterfaceC0126d
    public void b(Object obj, final d.b bVar) {
        try {
            if (!this.f6267e.e(this.f6269g)) {
                e2.b bVar2 = e2.b.permissionDenied;
                bVar.error(bVar2.toString(), bVar2.i(), null);
            } else if (this.f6271i == null) {
                Log.e("FlutterGeolocator", "Location background service has not started correctly");
            } else {
                Map map = (Map) obj;
                boolean z9 = false;
                if (map != null && map.get("forceLocationManager") != null) {
                    z9 = ((Boolean) map.get("forceLocationManager")).booleanValue();
                }
                t e10 = t.e(map);
                f2.d i10 = map != null ? f2.d.i((Map) map.get("foregroundNotificationConfig")) : null;
                if (i10 != null) {
                    Log.e("FlutterGeolocator", "Geolocator position updates started using Android foreground service");
                    this.f6271i.p(z9, e10, bVar);
                    this.f6271i.f(i10);
                    return;
                }
                Log.e("FlutterGeolocator", "Geolocator position updates started");
                p a10 = this.f6272j.a(this.f6269g, Boolean.TRUE.equals(Boolean.valueOf(z9)), e10);
                this.f6273k = a10;
                this.f6272j.f(a10, this.f6270h, new c0() { // from class: com.baseflow.geolocator.k
                    @Override // f2.c0
                    public final void a(Location location) {
                        m.f(d.b.this, location);
                    }
                }, new e2.a() { // from class: com.baseflow.geolocator.l
                    @Override // e2.a
                    public final void a(e2.b bVar3) {
                        m.g(d.b.this, bVar3);
                    }
                });
            }
        } catch (e2.c unused) {
            e2.b bVar3 = e2.b.permissionDefinitionsNotFound;
            bVar.error(bVar3.toString(), bVar3.i(), null);
        }
    }

    public void h(Activity activity) {
        if (activity == null && this.f6273k != null && this.f6268f != null) {
            k();
        }
        this.f6270h = activity;
    }

    public void i(GeolocatorLocationService geolocatorLocationService) {
        this.f6271i = geolocatorLocationService;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(Context context, f7.c cVar) {
        if (this.f6268f != null) {
            Log.w("FlutterGeolocator", "Setting a event call handler before the last was disposed.");
            k();
        }
        f7.d dVar = new f7.d(cVar, "flutter.baseflow.com/geolocator_updates_android");
        this.f6268f = dVar;
        dVar.d(this);
        this.f6269g = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        if (this.f6268f == null) {
            Log.d("FlutterGeolocator", "Tried to stop listening when no MethodChannel had been initialized.");
            return;
        }
        e(false);
        this.f6268f.d(null);
        this.f6268f = null;
    }
}
