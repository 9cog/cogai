package com.google.android.apps.miphone.aiai.common.location.impl;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import j$.util.Optional;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class AndroidLocationTracker implements ege, bnt {
    public static final lph a = fln.a;
    public final hdy b;
    public final dyj c;
    public final dyj d;
    public boolean e;
    private final Context f;
    private final LocationManager g;
    private final ilk h;
    private Optional i;
    private final LocationListener j;

    public AndroidLocationTracker(Context context, LocationManager locationManager, hdy hdyVar, Executor executor) {
        this.f = context;
        this.g = locationManager;
        this.b = hdyVar;
        this.h = new ilm(executor);
        Optional empty = Optional.empty();
        ogo.d(empty, "empty(...)");
        this.i = empty;
        this.j = new egh(this);
        this.c = new dyj();
        this.d = new dyj();
        ((lpe) a.f()).v("Creating location tracker with config: %s", hdyVar.f());
    }

    private final boolean i() {
        if (!doz.b(this.f, "android.permission.ACCESS_COARSE_LOCATION")) {
            ((lpe) a.h()).s("Permission to get location is not granted");
            return false;
        } else if (!doz.b(this.f, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            ((lpe) a.h()).s("Permission to get location in background is not granted");
            return false;
        } else {
            return true;
        }
    }

    @Override // defpackage.ege
    public final synchronized Optional b() {
        return this.i;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.Iterable] */
    @Override // defpackage.ege
    public final synchronized void c(PrintWriter printWriter, boolean z) {
        ogo.e(printWriter, "writer");
        egk egkVar = new egk(this);
        ogo.e(printWriter, "<this>");
        ogo.e(printWriter, "writer");
        ftc ftcVar = new ftc();
        egkVar.a(ftcVar);
        ?? r0 = ftcVar.a;
        ArrayList<String> arrayList = new ArrayList(obr.aC(r0));
        for (efm efmVar : r0) {
            arrayList.add(efmVar.a(z));
        }
        for (String str : arrayList) {
            printWriter.write(String.valueOf(str).concat("\n"));
        }
    }

    public final synchronized ilk d() {
        return this.h;
    }

    public final synchronized void e() {
        ((lpe) a.f()).v("Maybe restart isTracking: %b", Boolean.valueOf(this.e));
        if (this.e) {
            g();
            f();
        }
    }

    public final synchronized void f() {
        if (!this.e && i()) {
            if (!doz.b(this.f, "android.permission.ACCESS_COARSE_LOCATION")) {
                ((lpe) a.h()).s("Permission to get coarse location is not granted, will not request location updates");
                return;
            }
            try {
                egc egcVar = (egc) this.b.f();
                ((lpe) a.f()).v("Requesting location updates with %s", egcVar);
                this.d.a(new egi());
                this.g.requestLocationUpdates("network", TimeUnit.SECONDS.toMillis(egcVar.a), egcVar.b, this.j, Looper.getMainLooper());
                this.e = true;
            } catch (IllegalArgumentException e) {
                ((lpe) ((lpe) a.g()).i(e)).s("Failed to request location updates");
            } catch (SecurityException e2) {
                ((lpe) ((lpe) a.g()).i(e2)).s("Failed to request location updates");
            }
        }
    }

    public final synchronized void g() {
        if (this.e && i()) {
            a.l().s("Stopped tracking location changes");
            this.g.removeUpdates(this.j);
            this.e = false;
        }
    }

    public final synchronized void h(Location location) {
        lsf lsfVar = new lsf(lsc.a(location.getLatitude()), lsc.a(location.getLongitude()));
        lph lphVar = a;
        lphVar.l().G("Location received from provider: %s (%s)", lsfVar, dph.e(lsfVar));
        if (this.i.isPresent()) {
            Object obj = this.i.get();
            lphVar.l().G("Current location: %s (%s)", obj, dph.e((lsf) obj));
            double d = ((lsf) obj).a;
            double d2 = lsfVar.a;
            double d3 = ((lsf) obj).b;
            double d4 = lsfVar.b;
            double sin = Math.sin((d2 - d) * 0.5d);
            double sin2 = Math.sin((d4 - d3) * 0.5d);
            double asin = Math.asin(Math.sqrt(Math.min(1.0d, (sin * sin) + (sin2 * sin2 * Math.cos(d) * Math.cos(d2)))));
            double d5 = new lsc(asin + asin).a;
            egc egcVar = (egc) this.b.f();
            long j = (long) (d5 * 6371010.0d);
            if (j > 0) {
                lphVar.l().B("Location changed by %d m (travel threshold: %d m)", j, egcVar.b);
            }
            if (j < egcVar.b) {
                ((lpe) lphVar.f()).s("Location did not change past travel threshold");
                return;
            }
        }
        ((lpe) lphVar.f()).s("Location changed past travel threshold, updating current location");
        this.i = Optional.of(lsfVar);
        this.c.a(location);
        lphVar.l().G("New current location: %s (%s)", lsfVar, dph.e(lsfVar));
        ((ilm) d()).c(new ihn() { // from class: egf
            @Override // defpackage.ihn
            public final void a(Object obj2) {
                ((egd) obj2).a();
            }
        });
    }

    @Override // defpackage.bnt
    public final void k() {
        lph lphVar = a;
        ((lpe) lphVar.f()).s("Initializing Android location tracker");
        if (i()) {
            Location location = null;
            try {
                ((lpe) lphVar.f()).s("Fetching last known location");
                location = this.g.getLastKnownLocation("network");
            } catch (IllegalArgumentException e) {
                ((lpe) ((lpe) a.g()).i(e)).s("Failed to initialize location tracker");
            } catch (SecurityException e2) {
                ((lpe) ((lpe) a.g()).i(e2)).s("Failed to initialize location tracker");
            }
            if (location != null) {
                ((lpe) a.f()).s("Last known location returned by provider");
                h(location);
            } else {
                ((lpe) a.f()).s("No last known location returned by provider");
            }
            f();
        }
    }
}
