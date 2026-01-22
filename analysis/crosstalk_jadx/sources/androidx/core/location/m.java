package androidx.core.location;

import android.annotation.SuppressLint;
import android.location.GnssMeasurementsEvent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.core.location.m;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    static final WeakHashMap<c, WeakReference<d>> f3427a = new WeakHashMap<>();

    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static Class<?> f3428a;

        /* renamed from: b  reason: collision with root package name */
        private static Method f3429b;

        @SuppressLint({"BanUncheckedReflection"})
        static boolean a(LocationManager locationManager, String str, w wVar, l lVar, Looper looper) {
            try {
                if (f3428a == null) {
                    f3428a = Class.forName("android.location.LocationRequest");
                }
                if (f3429b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f3428a, LocationListener.class, Looper.class);
                    f3429b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest i10 = wVar.i(str);
                if (i10 != null) {
                    f3429b.invoke(locationManager, i10, lVar, looper);
                    return true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            }
            return false;
        }

        @SuppressLint({"BanUncheckedReflection"})
        static boolean b(LocationManager locationManager, String str, w wVar, d dVar) {
            try {
                if (f3428a == null) {
                    f3428a = Class.forName("android.location.LocationRequest");
                }
                if (f3429b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f3428a, LocationListener.class, Looper.class);
                    f3429b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest i10 = wVar.i(str);
                if (i10 != null) {
                    synchronized (m.f3427a) {
                        f3429b.invoke(locationManager, i10, dVar, Looper.getMainLooper());
                        m.a(locationManager, dVar);
                    }
                    return true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    private static class b {
        static boolean a(LocationManager locationManager, String str) {
            boolean hasProvider;
            hasProvider = locationManager.hasProvider(str);
            return hasProvider;
        }

        static boolean b(LocationManager locationManager, Executor executor, GnssMeasurementsEvent.Callback callback) {
            boolean registerGnssMeasurementsCallback;
            registerGnssMeasurementsCallback = locationManager.registerGnssMeasurementsCallback(executor, callback);
            return registerGnssMeasurementsCallback;
        }

        static void c(LocationManager locationManager, String str, LocationRequest locationRequest, Executor executor, LocationListener locationListener) {
            locationManager.requestLocationUpdates(str, locationRequest, executor, locationListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final String f3430a;

        /* renamed from: b  reason: collision with root package name */
        final l f3431b;

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                return this.f3430a.equals(cVar.f3430a) && this.f3431b.equals(cVar.f3431b);
            }
            return false;
        }

        public int hashCode() {
            return w0.c.b(this.f3430a, this.f3431b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d implements LocationListener {

        /* renamed from: a  reason: collision with root package name */
        volatile c f3432a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f3433b;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(int i10) {
            c cVar = this.f3432a;
            if (cVar == null) {
                return;
            }
            cVar.f3431b.onFlushComplete(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(Location location) {
            c cVar = this.f3432a;
            if (cVar == null) {
                return;
            }
            cVar.f3431b.onLocationChanged(location);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(List list) {
            c cVar = this.f3432a;
            if (cVar == null) {
                return;
            }
            cVar.f3431b.onLocationChanged(list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(String str) {
            c cVar = this.f3432a;
            if (cVar == null) {
                return;
            }
            cVar.f3431b.onProviderDisabled(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(String str) {
            c cVar = this.f3432a;
            if (cVar == null) {
                return;
            }
            cVar.f3431b.onProviderEnabled(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(String str, int i10, Bundle bundle) {
            c cVar = this.f3432a;
            if (cVar == null) {
                return;
            }
            cVar.f3431b.onStatusChanged(str, i10, bundle);
        }

        public c g() {
            return (c) w0.c.c(this.f3432a);
        }

        public void n() {
            this.f3432a = null;
        }

        @Override // android.location.LocationListener
        public void onFlushComplete(final int i10) {
            if (this.f3432a == null) {
                return;
            }
            this.f3433b.execute(new Runnable() { // from class: androidx.core.location.r
                @Override // java.lang.Runnable
                public final void run() {
                    m.d.this.h(i10);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(final Location location) {
            if (this.f3432a == null) {
                return;
            }
            this.f3433b.execute(new Runnable() { // from class: androidx.core.location.u
                @Override // java.lang.Runnable
                public final void run() {
                    m.d.this.i(location);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(final List<Location> list) {
            if (this.f3432a == null) {
                return;
            }
            this.f3433b.execute(new Runnable() { // from class: androidx.core.location.s
                @Override // java.lang.Runnable
                public final void run() {
                    m.d.this.j(list);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(final String str) {
            if (this.f3432a == null) {
                return;
            }
            this.f3433b.execute(new Runnable() { // from class: androidx.core.location.t
                @Override // java.lang.Runnable
                public final void run() {
                    m.d.this.k(str);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(final String str) {
            if (this.f3432a == null) {
                return;
            }
            this.f3433b.execute(new Runnable() { // from class: androidx.core.location.q
                @Override // java.lang.Runnable
                public final void run() {
                    m.d.this.l(str);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(final String str, final int i10, final Bundle bundle) {
            if (this.f3432a == null) {
                return;
            }
            this.f3433b.execute(new Runnable() { // from class: androidx.core.location.v
                @Override // java.lang.Runnable
                public final void run() {
                    m.d.this.m(str, i10, bundle);
                }
            });
        }
    }

    static void a(LocationManager locationManager, d dVar) {
        WeakReference<d> put = f3427a.put(dVar.g(), new WeakReference<>(dVar));
        d dVar2 = put != null ? put.get() : null;
        if (dVar2 != null) {
            dVar2.n();
            locationManager.removeUpdates(dVar2);
        }
    }

    public static void b(LocationManager locationManager, String str, w wVar, l lVar, Looper looper) {
        if (Build.VERSION.SDK_INT >= 31) {
            b.c(locationManager, str, wVar.h(), androidx.core.os.g.a(new Handler(looper)), lVar);
        } else if (a.a(locationManager, str, wVar, lVar, looper)) {
        } else {
            locationManager.requestLocationUpdates(str, wVar.b(), wVar.e(), lVar, looper);
        }
    }
}
