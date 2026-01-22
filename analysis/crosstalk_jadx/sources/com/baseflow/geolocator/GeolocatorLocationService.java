package com.baseflow.geolocator;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Service;
import android.content.Intent;
import android.location.Location;
import android.net.wifi.WifiManager;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import com.baseflow.geolocator.GeolocatorLocationService;
import f2.c0;
import f2.p;
import f2.s;
import f2.t;
import f7.d;
/* loaded from: classes.dex */
public class GeolocatorLocationService extends Service {

    /* renamed from: m  reason: collision with root package name */
    private p f6224m;

    /* renamed from: e  reason: collision with root package name */
    private final String f6216e = "GeolocatorLocationService:Wakelock";

    /* renamed from: f  reason: collision with root package name */
    private final String f6217f = "GeolocatorLocationService:WifiLock";

    /* renamed from: g  reason: collision with root package name */
    private final a f6218g = new a(this);

    /* renamed from: h  reason: collision with root package name */
    private boolean f6219h = false;

    /* renamed from: i  reason: collision with root package name */
    private int f6220i = 0;

    /* renamed from: j  reason: collision with root package name */
    private int f6221j = 0;

    /* renamed from: k  reason: collision with root package name */
    private Activity f6222k = null;

    /* renamed from: l  reason: collision with root package name */
    private f2.k f6223l = null;

    /* renamed from: n  reason: collision with root package name */
    private PowerManager.WakeLock f6225n = null;

    /* renamed from: o  reason: collision with root package name */
    private WifiManager.WifiLock f6226o = null;

    /* renamed from: p  reason: collision with root package name */
    private f2.b f6227p = null;

    /* loaded from: classes.dex */
    class a extends Binder {

        /* renamed from: f  reason: collision with root package name */
        private final GeolocatorLocationService f6228f;

        a(GeolocatorLocationService geolocatorLocationService) {
            this.f6228f = geolocatorLocationService;
        }

        public GeolocatorLocationService a() {
            return this.f6228f;
        }
    }

    private int i() {
        return Build.VERSION.SDK_INT < 29 ? 3 : 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(d.b bVar, Location location) {
        bVar.success(s.b(location));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(d.b bVar, e2.b bVar2) {
        bVar.error(bVar2.toString(), bVar2.i(), null);
    }

    @SuppressLint({"WakelockTimeout"})
    private void l(f2.d dVar) {
        WifiManager wifiManager;
        PowerManager powerManager;
        m();
        if (dVar.f() && (powerManager = (PowerManager) getApplicationContext().getSystemService("power")) != null) {
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "GeolocatorLocationService:Wakelock");
            this.f6225n = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            this.f6225n.acquire();
        }
        if (!dVar.g() || (wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi")) == null) {
            return;
        }
        WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(i(), "GeolocatorLocationService:WifiLock");
        this.f6226o = createWifiLock;
        createWifiLock.setReferenceCounted(false);
        this.f6226o.acquire();
    }

    private void m() {
        PowerManager.WakeLock wakeLock = this.f6225n;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.f6225n.release();
            this.f6225n = null;
        }
        WifiManager.WifiLock wifiLock = this.f6226o;
        if (wifiLock == null || !wifiLock.isHeld()) {
            return;
        }
        this.f6226o.release();
        this.f6226o = null;
    }

    public boolean c(boolean z9) {
        return z9 ? this.f6221j == 1 : this.f6220i == 0;
    }

    public void d(f2.d dVar) {
        f2.b bVar = this.f6227p;
        if (bVar != null) {
            bVar.f(dVar, this.f6219h);
            l(dVar);
        }
    }

    public void e() {
        if (this.f6219h) {
            Log.d("FlutterGeolocator", "Stop service in foreground.");
            if (Build.VERSION.SDK_INT >= 24) {
                stopForeground(1);
            } else {
                stopForeground(true);
            }
            m();
            this.f6219h = false;
            this.f6227p = null;
        }
    }

    public void f(f2.d dVar) {
        if (this.f6227p != null) {
            Log.d("FlutterGeolocator", "Service already in foreground mode.");
            d(dVar);
        } else {
            Log.d("FlutterGeolocator", "Start service in foreground mode.");
            f2.b bVar = new f2.b(getApplicationContext(), "geolocator_channel_01", 75415, dVar);
            this.f6227p = bVar;
            bVar.d(dVar.b());
            startForeground(75415, this.f6227p.a());
            this.f6219h = true;
        }
        l(dVar);
    }

    public void g() {
        this.f6220i++;
        Log.d("FlutterGeolocator", "Flutter engine connected. Connected engine count " + this.f6220i);
    }

    public void h() {
        this.f6220i--;
        Log.d("FlutterGeolocator", "Flutter engine disconnected. Connected engine count " + this.f6220i);
    }

    public void n(Activity activity) {
        this.f6222k = activity;
    }

    public void o(f2.k kVar) {
        this.f6223l = kVar;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Log.d("FlutterGeolocator", "Binding to location service.");
        return this.f6218g;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d("FlutterGeolocator", "Creating service.");
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.d("FlutterGeolocator", "Destroying location service.");
        q();
        e();
        this.f6223l = null;
        this.f6227p = null;
        Log.d("FlutterGeolocator", "Destroyed location service.");
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        return 1;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Log.d("FlutterGeolocator", "Unbinding from location service.");
        return super.onUnbind(intent);
    }

    public void p(boolean z9, t tVar, final d.b bVar) {
        this.f6221j++;
        f2.k kVar = this.f6223l;
        if (kVar != null) {
            p a10 = kVar.a(getApplicationContext(), Boolean.TRUE.equals(Boolean.valueOf(z9)), tVar);
            this.f6224m = a10;
            this.f6223l.f(a10, this.f6222k, new c0() { // from class: d2.a
                @Override // f2.c0
                public final void a(Location location) {
                    GeolocatorLocationService.j(d.b.this, location);
                }
            }, new e2.a() { // from class: d2.b
                @Override // e2.a
                public final void a(e2.b bVar2) {
                    GeolocatorLocationService.k(d.b.this, bVar2);
                }
            });
        }
    }

    public void q() {
        f2.k kVar;
        this.f6221j--;
        Log.d("FlutterGeolocator", "Stopping location service.");
        p pVar = this.f6224m;
        if (pVar == null || (kVar = this.f6223l) == null) {
            return;
        }
        kVar.g(pVar);
    }
}
