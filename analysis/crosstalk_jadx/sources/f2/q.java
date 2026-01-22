package f2;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import androidx.core.location.w;
import java.util.List;
/* loaded from: classes.dex */
class q implements p, androidx.core.location.l {

    /* renamed from: a  reason: collision with root package name */
    private final LocationManager f8785a;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f8786b;

    /* renamed from: c  reason: collision with root package name */
    private final t f8787c;

    /* renamed from: d  reason: collision with root package name */
    public Context f8788d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f8789e = false;

    /* renamed from: f  reason: collision with root package name */
    private Location f8790f;

    /* renamed from: g  reason: collision with root package name */
    private String f8791g;

    /* renamed from: h  reason: collision with root package name */
    private c0 f8792h;

    /* renamed from: i  reason: collision with root package name */
    private e2.a f8793i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8794a;

        static {
            int[] iArr = new int[l.values().length];
            f8794a = iArr;
            try {
                iArr[l.lowest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8794a[l.low.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8794a[l.high.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8794a[l.best.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8794a[l.bestForNavigation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8794a[l.medium.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public q(Context context, t tVar) {
        this.f8785a = (LocationManager) context.getSystemService("location");
        this.f8787c = tVar;
        this.f8788d = context;
        this.f8786b = new b0(context, tVar);
    }

    private static int f(l lVar) {
        int i10 = a.f8794a[lVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return 104;
        }
        return (i10 == 3 || i10 == 4 || i10 == 5) ? 100 : 102;
    }

    private static String h(LocationManager locationManager, l lVar) {
        List<String> providers = locationManager.getProviders(true);
        if (lVar == l.lowest) {
            return "passive";
        }
        if (!providers.contains("fused") || Build.VERSION.SDK_INT < 31) {
            if (providers.contains("gps")) {
                return "gps";
            }
            if (providers.contains("network")) {
                return "network";
            }
            if (providers.isEmpty()) {
                return null;
            }
            return providers.get(0);
        }
        return "fused";
    }

    static boolean i(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z9 = time > 120000;
        boolean z10 = time < -120000;
        boolean z11 = time > 0;
        if (z9) {
            return true;
        }
        if (z10) {
            return false;
        }
        float accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z12 = accuracy > 0.0f;
        boolean z13 = accuracy < 0.0f;
        boolean z14 = accuracy > 200.0f;
        boolean equals = location.getProvider() != null ? location.getProvider().equals(location2.getProvider()) : false;
        if (z13) {
            return true;
        }
        if (!z11 || z12) {
            return z11 && !z14 && equals;
        }
        return true;
    }

    @Override // f2.p
    @SuppressLint({"MissingPermission"})
    public void a(Activity activity, c0 c0Var, e2.a aVar) {
        if (!g(this.f8788d)) {
            aVar.a(e2.b.locationServicesDisabled);
            return;
        }
        this.f8792h = c0Var;
        this.f8793i = aVar;
        l lVar = l.best;
        long j10 = 0;
        float f10 = 0.0f;
        int i10 = 102;
        t tVar = this.f8787c;
        if (tVar != null) {
            f10 = (float) tVar.b();
            lVar = this.f8787c.a();
            j10 = lVar == l.lowest ? Long.MAX_VALUE : this.f8787c.c();
            i10 = f(lVar);
        }
        String h10 = h(this.f8785a, lVar);
        this.f8791g = h10;
        if (h10 == null) {
            aVar.a(e2.b.locationServicesDisabled);
            return;
        }
        androidx.core.location.w a10 = new w.c(j10).c(f10).d(j10).e(i10).a();
        this.f8789e = true;
        this.f8786b.h();
        androidx.core.location.m.b(this.f8785a, this.f8791g, a10, this, Looper.getMainLooper());
    }

    @Override // f2.p
    public boolean b(int i10, int i11) {
        return false;
    }

    @Override // f2.p
    public void c(u uVar) {
        uVar.b(this.f8785a == null ? false : g(this.f8788d));
    }

    @Override // f2.p
    public void d(c0 c0Var, e2.a aVar) {
        Location location = null;
        for (String str : this.f8785a.getProviders(true)) {
            Location lastKnownLocation = this.f8785a.getLastKnownLocation(str);
            if (lastKnownLocation != null && i(lastKnownLocation, location)) {
                location = lastKnownLocation;
            }
        }
        c0Var.a(location);
    }

    @Override // f2.p
    @SuppressLint({"MissingPermission"})
    public void e() {
        this.f8789e = false;
        this.f8786b.i();
        this.f8785a.removeUpdates(this);
    }

    public /* synthetic */ boolean g(Context context) {
        return o.a(this, context);
    }

    @Override // androidx.core.location.l, android.location.LocationListener
    public /* synthetic */ void onFlushComplete(int i10) {
        androidx.core.location.k.a(this, i10);
    }

    @Override // android.location.LocationListener
    public synchronized void onLocationChanged(Location location) {
        if (i(location, this.f8790f)) {
            this.f8790f = location;
            if (this.f8792h != null) {
                this.f8786b.f(location);
                this.f8792h.a(this.f8790f);
            }
        }
    }

    @Override // androidx.core.location.l, android.location.LocationListener
    public /* synthetic */ void onLocationChanged(List list) {
        androidx.core.location.k.b(this, list);
    }

    @Override // androidx.core.location.l, android.location.LocationListener
    @SuppressLint({"MissingPermission"})
    public void onProviderDisabled(String str) {
        if (str.equals(this.f8791g)) {
            if (this.f8789e) {
                this.f8785a.removeUpdates(this);
            }
            e2.a aVar = this.f8793i;
            if (aVar != null) {
                aVar.a(e2.b.locationServicesDisabled);
            }
            this.f8791g = null;
        }
    }

    @Override // androidx.core.location.l, android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // androidx.core.location.l, android.location.LocationListener
    @TargetApi(28)
    public void onStatusChanged(String str, int i10, Bundle bundle) {
        if (i10 == 2) {
            onProviderEnabled(str);
        } else if (i10 == 0) {
            onProviderDisabled(str);
        }
    }
}
