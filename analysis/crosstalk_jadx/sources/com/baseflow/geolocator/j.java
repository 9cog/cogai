package com.baseflow.geolocator;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.util.Log;
import f2.c0;
import f2.n;
import f2.p;
import f2.s;
import f2.t;
import f7.k;
import java.util.HashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j implements k.c {

    /* renamed from: e  reason: collision with root package name */
    private final g2.b f6258e;

    /* renamed from: f  reason: collision with root package name */
    private final f2.k f6259f;

    /* renamed from: g  reason: collision with root package name */
    private final f2.m f6260g;

    /* renamed from: h  reason: collision with root package name */
    final Map<String, p> f6261h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    private Context f6262i;

    /* renamed from: j  reason: collision with root package name */
    private Activity f6263j;

    /* renamed from: k  reason: collision with root package name */
    private f7.k f6264k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(g2.b bVar, f2.k kVar, f2.m mVar) {
        this.f6258e = bVar;
        this.f6259f = kVar;
        this.f6260g = mVar;
    }

    private void h(final k.d dVar, Context context) {
        n b10 = this.f6260g.b(context, new e2.a() { // from class: com.baseflow.geolocator.e
            @Override // e2.a
            public final void a(e2.b bVar) {
                j.i(k.d.this, bVar);
            }
        });
        if (b10 != null) {
            dVar.success(Integer.valueOf(b10.ordinal()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(k.d dVar, e2.b bVar) {
        dVar.error(bVar.toString(), bVar.i(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(boolean[] zArr, p pVar, String str, k.d dVar, Location location) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.f6259f.g(pVar);
        this.f6261h.remove(str);
        dVar.success(s.b(location));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(boolean[] zArr, p pVar, String str, k.d dVar, e2.b bVar) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.f6259f.g(pVar);
        this.f6261h.remove(str);
        dVar.error(bVar.toString(), bVar.i(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(k.d dVar, Location location) {
        dVar.success(s.b(location));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(k.d dVar, e2.b bVar) {
        dVar.error(bVar.toString(), bVar.i(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(k.d dVar, g2.a aVar) {
        dVar.success(Integer.valueOf(aVar.i()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(k.d dVar, e2.b bVar) {
        dVar.error(bVar.toString(), bVar.i(), null);
    }

    private void p(f7.j jVar, k.d dVar) {
        String str = (String) ((Map) jVar.f8864b).get("requestId");
        p pVar = this.f6261h.get(str);
        if (pVar != null) {
            pVar.e();
        }
        this.f6261h.remove(str);
        dVar.success(null);
    }

    private void q(k.d dVar) {
        try {
            dVar.success(Integer.valueOf(this.f6258e.a(this.f6262i).i()));
        } catch (e2.c unused) {
            e2.b bVar = e2.b.permissionDefinitionsNotFound;
            dVar.error(bVar.toString(), bVar.i(), null);
        }
    }

    private void r(f7.j jVar, final k.d dVar) {
        try {
            if (!this.f6258e.e(this.f6262i)) {
                e2.b bVar = e2.b.permissionDenied;
                dVar.error(bVar.toString(), bVar.i(), null);
                return;
            }
            Map map = (Map) jVar.f8864b;
            boolean booleanValue = map.get("forceLocationManager") != null ? ((Boolean) map.get("forceLocationManager")).booleanValue() : false;
            t e10 = t.e(map);
            final String str = (String) map.get("requestId");
            final boolean[] zArr = {false};
            final p a10 = this.f6259f.a(this.f6262i, booleanValue, e10);
            this.f6261h.put(str, a10);
            this.f6259f.f(a10, this.f6263j, new c0() { // from class: com.baseflow.geolocator.h
                @Override // f2.c0
                public final void a(Location location) {
                    j.this.j(zArr, a10, str, dVar, location);
                }
            }, new e2.a() { // from class: com.baseflow.geolocator.i
                @Override // e2.a
                public final void a(e2.b bVar2) {
                    j.this.k(zArr, a10, str, dVar, bVar2);
                }
            });
        } catch (e2.c unused) {
            e2.b bVar2 = e2.b.permissionDefinitionsNotFound;
            dVar.error(bVar2.toString(), bVar2.i(), null);
        }
    }

    private void s(f7.j jVar, final k.d dVar) {
        try {
            if (this.f6258e.e(this.f6262i)) {
                Boolean bool = (Boolean) jVar.a("forceLocationManager");
                this.f6259f.c(this.f6262i, bool != null && bool.booleanValue(), new c0() { // from class: com.baseflow.geolocator.c
                    @Override // f2.c0
                    public final void a(Location location) {
                        j.l(k.d.this, location);
                    }
                }, new e2.a() { // from class: com.baseflow.geolocator.d
                    @Override // e2.a
                    public final void a(e2.b bVar) {
                        j.m(k.d.this, bVar);
                    }
                });
                return;
            }
            e2.b bVar = e2.b.permissionDenied;
            dVar.error(bVar.toString(), bVar.i(), null);
        } catch (e2.c unused) {
            e2.b bVar2 = e2.b.permissionDefinitionsNotFound;
            dVar.error(bVar2.toString(), bVar2.i(), null);
        }
    }

    private void t(k.d dVar) {
        this.f6259f.e(this.f6262i, new f2.c(dVar));
    }

    private void u(final k.d dVar) {
        try {
            this.f6258e.g(this.f6263j, new g2.c() { // from class: com.baseflow.geolocator.f
                @Override // g2.c
                public final void a(g2.a aVar) {
                    j.n(k.d.this, aVar);
                }
            }, new e2.a() { // from class: com.baseflow.geolocator.g
                @Override // e2.a
                public final void a(e2.b bVar) {
                    j.o(k.d.this, bVar);
                }
            });
        } catch (e2.c unused) {
            e2.b bVar = e2.b.permissionDefinitionsNotFound;
            dVar.error(bVar.toString(), bVar.i(), null);
        }
    }

    @Override // f7.k.c
    public void onMethodCall(f7.j jVar, k.d dVar) {
        boolean b10;
        String str = jVar.f8863a;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1757019252:
                if (str.equals("getCurrentPosition")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1156770336:
                if (str.equals("getLastKnownPosition")) {
                    c10 = 1;
                    break;
                }
                break;
            case -821636766:
                if (str.equals("openLocationSettings")) {
                    c10 = 2;
                    break;
                }
                break;
            case 347240634:
                if (str.equals("openAppSettings")) {
                    c10 = 3;
                    break;
                }
                break;
            case 356040619:
                if (str.equals("isLocationServiceEnabled")) {
                    c10 = 4;
                    break;
                }
                break;
            case 686218487:
                if (str.equals("checkPermission")) {
                    c10 = 5;
                    break;
                }
                break;
            case 746581438:
                if (str.equals("requestPermission")) {
                    c10 = 6;
                    break;
                }
                break;
            case 877043524:
                if (str.equals("getLocationAccuracy")) {
                    c10 = 7;
                    break;
                }
                break;
            case 1774650278:
                if (str.equals("cancelGetCurrentPosition")) {
                    c10 = '\b';
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                r(jVar, dVar);
                return;
            case 1:
                s(jVar, dVar);
                return;
            case 2:
                b10 = h2.a.b(this.f6262i);
                break;
            case 3:
                b10 = h2.a.a(this.f6262i);
                break;
            case 4:
                t(dVar);
                return;
            case 5:
                q(dVar);
                return;
            case 6:
                u(dVar);
                return;
            case 7:
                h(dVar, this.f6262i);
                return;
            case '\b':
                p(jVar, dVar);
                return;
            default:
                dVar.notImplemented();
                return;
        }
        dVar.success(Boolean.valueOf(b10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(Activity activity) {
        this.f6263j = activity;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(Context context, f7.c cVar) {
        if (this.f6264k != null) {
            Log.w("MethodCallHandlerImpl", "Setting a method call handler before the last was disposed.");
            x();
        }
        f7.k kVar = new f7.k(cVar, "flutter.baseflow.com/geolocator_android");
        this.f6264k = kVar;
        kVar.e(this);
        this.f6262i = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x() {
        f7.k kVar = this.f6264k;
        if (kVar == null) {
            Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            return;
        }
        kVar.e(null);
        this.f6264k = null;
    }
}
