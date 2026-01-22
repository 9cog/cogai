package com.baseflow.geolocator;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.baseflow.geolocator.GeolocatorLocationService;
import x6.a;
/* loaded from: classes.dex */
public class a implements x6.a, y6.a {

    /* renamed from: h  reason: collision with root package name */
    private GeolocatorLocationService f6233h;

    /* renamed from: i  reason: collision with root package name */
    private j f6234i;

    /* renamed from: j  reason: collision with root package name */
    private m f6235j;

    /* renamed from: l  reason: collision with root package name */
    private b f6237l;

    /* renamed from: m  reason: collision with root package name */
    private y6.c f6238m;

    /* renamed from: k  reason: collision with root package name */
    private final ServiceConnection f6236k = new ServiceConnectionC0084a();

    /* renamed from: e  reason: collision with root package name */
    private final g2.b f6230e = g2.b.b();

    /* renamed from: f  reason: collision with root package name */
    private final f2.k f6231f = f2.k.b();

    /* renamed from: g  reason: collision with root package name */
    private final f2.m f6232g = f2.m.a();

    /* renamed from: com.baseflow.geolocator.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class ServiceConnectionC0084a implements ServiceConnection {
        ServiceConnectionC0084a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            r6.b.a("FlutterGeolocator", "Geolocator foreground service connected");
            if (iBinder instanceof GeolocatorLocationService.a) {
                a.this.g(((GeolocatorLocationService.a) iBinder).a());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            r6.b.a("FlutterGeolocator", "Geolocator foreground service disconnected");
            if (a.this.f6233h != null) {
                a.this.f6233h.n(null);
                a.this.f6233h = null;
            }
        }
    }

    private void d(Context context) {
        context.bindService(new Intent(context, GeolocatorLocationService.class), this.f6236k, 1);
    }

    private void e() {
        y6.c cVar = this.f6238m;
        if (cVar != null) {
            cVar.b(this.f6231f);
            this.f6238m.c(this.f6230e);
        }
    }

    private void f() {
        r6.b.a("FlutterGeolocator", "Disposing Geolocator services");
        j jVar = this.f6234i;
        if (jVar != null) {
            jVar.x();
            this.f6234i.v(null);
            this.f6234i = null;
        }
        m mVar = this.f6235j;
        if (mVar != null) {
            mVar.k();
            this.f6235j.i(null);
            this.f6235j = null;
        }
        b bVar = this.f6237l;
        if (bVar != null) {
            bVar.d(null);
            this.f6237l.f();
            this.f6237l = null;
        }
        GeolocatorLocationService geolocatorLocationService = this.f6233h;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.n(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(GeolocatorLocationService geolocatorLocationService) {
        r6.b.a("FlutterGeolocator", "Initializing Geolocator services");
        this.f6233h = geolocatorLocationService;
        geolocatorLocationService.o(this.f6231f);
        this.f6233h.g();
        m mVar = this.f6235j;
        if (mVar != null) {
            mVar.i(geolocatorLocationService);
        }
    }

    private void h() {
        y6.c cVar = this.f6238m;
        if (cVar != null) {
            cVar.a(this.f6231f);
            this.f6238m.e(this.f6230e);
        }
    }

    private void i(Context context) {
        GeolocatorLocationService geolocatorLocationService = this.f6233h;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.h();
        }
        context.unbindService(this.f6236k);
    }

    @Override // y6.a
    public void onAttachedToActivity(y6.c cVar) {
        r6.b.a("FlutterGeolocator", "Attaching Geolocator to activity");
        this.f6238m = cVar;
        h();
        j jVar = this.f6234i;
        if (jVar != null) {
            jVar.v(cVar.getActivity());
        }
        m mVar = this.f6235j;
        if (mVar != null) {
            mVar.h(cVar.getActivity());
        }
        GeolocatorLocationService geolocatorLocationService = this.f6233h;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.n(this.f6238m.getActivity());
        }
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b bVar) {
        j jVar = new j(this.f6230e, this.f6231f, this.f6232g);
        this.f6234i = jVar;
        jVar.w(bVar.a(), bVar.b());
        m mVar = new m(this.f6230e, this.f6231f);
        this.f6235j = mVar;
        mVar.j(bVar.a(), bVar.b());
        b bVar2 = new b();
        this.f6237l = bVar2;
        bVar2.d(bVar.a());
        this.f6237l.e(bVar.a(), bVar.b());
        d(bVar.a());
    }

    @Override // y6.a
    public void onDetachedFromActivity() {
        r6.b.a("FlutterGeolocator", "Detaching Geolocator from activity");
        e();
        j jVar = this.f6234i;
        if (jVar != null) {
            jVar.v(null);
        }
        m mVar = this.f6235j;
        if (mVar != null) {
            mVar.h(null);
        }
        GeolocatorLocationService geolocatorLocationService = this.f6233h;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.n(null);
        }
        if (this.f6238m != null) {
            this.f6238m = null;
        }
    }

    @Override // y6.a
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b bVar) {
        i(bVar.a());
        f();
    }

    @Override // y6.a
    public void onReattachedToActivityForConfigChanges(y6.c cVar) {
        onAttachedToActivity(cVar);
    }
}
