package defpackage;

import android.content.Context;
import com.google.android.libraries.assistant.soda.Soda;
import j$.util.Map;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hpp  reason: default package */
/* loaded from: classes.dex */
public final class hpp {
    public static final lob a = lob.m("com/google/android/libraries/assistant/soda/ConcurrentSodaManager");
    public final Context b;
    public final maq c;
    public final mar d;
    public final Optional e;
    public final Optional f;
    public final int g;
    long l;
    map m;
    hpw o;
    final Optional p;
    private final Optional q;
    public final Object h = new Object();
    final Map i = new HashMap();
    public final Map j = new ConcurrentHashMap();
    public final Map k = new ConcurrentHashMap();
    String n = "";

    public hpp(Context context, maq maqVar, mar marVar, Optional optional, Optional optional2, Optional optional3, Optional optional4) {
        hqj.a(context);
        this.b = context;
        this.c = maqVar;
        this.d = marVar;
        this.q = optional;
        this.e = optional2;
        this.f = optional3;
        this.m = null;
        optional.isPresent();
        this.g = ((ggp) optional.get()).a();
        this.p = optional4;
    }

    public static boolean f(mza mzaVar) {
        mxy mxyVar = mzaVar.j;
        if (mxyVar == null) {
            mxyVar = mxy.a;
        }
        int B = a.B(mxyVar.d);
        if (B != 0 && B == 6) {
            return true;
        }
        return false;
    }

    public final long a() {
        map mapVar = this.m;
        if (mapVar != null) {
            return 3600000 - mapVar.getDelay(TimeUnit.MILLISECONDS);
        }
        return -1L;
    }

    public final hqi b(String str, hpw hpwVar) {
        if (this.i.containsKey(str)) {
            Map map = (Map) this.i.get(str);
            if (map.containsKey(hpwVar)) {
                return (hqi) map.get(hpwVar);
            }
            return null;
        }
        return null;
    }

    public final void c() {
        map mapVar = this.m;
        if (mapVar != null) {
            mapVar.cancel(false);
            this.m = null;
        }
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [hpq, java.lang.Object] */
    public final void d(hqi hqiVar, boolean z) {
        hqiVar.k();
        long a2 = hqiVar.a();
        if (a2 != 0) {
            this.l = a2;
            mns createBuilder = mnj.a.createBuilder();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            ((mnj) createBuilder.b).b = 3600L;
            final mnj mnjVar = (mnj) createBuilder.m();
            final long j = this.l;
            if (j != 0) {
                map mapVar = this.m;
                if (mapVar != null) {
                    mapVar.cancel(false);
                }
                this.m = this.d.d(new Runnable() { // from class: hpl
                    /* JADX WARN: Type inference failed for: r0v7, types: [hpq, java.lang.Object] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "scheduleSharedResourcesTimeout", 280, "ConcurrentSodaManager.java")).u("TTL (%d seconds) reached - delete shared resources", mnjVar.b);
                        hpp hppVar = hpp.this;
                        long j2 = hppVar.l;
                        long j3 = j;
                        if (j2 == j3) {
                            nav navVar = nav.STOP_TYPE_TIMEOUT;
                            ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "clearDiarizationCache", 653, "ConcurrentSodaManager.java")).v("#clearDiarizationCache: %s", navVar);
                            if (hppVar.l == 0) {
                                hpw hpwVar = hppVar.o;
                                if (!hppVar.n.isEmpty() && hpwVar != null) {
                                    hppVar.e(hppVar.n, hpwVar);
                                } else {
                                    ((lnz) ((lnz) hpp.a.h()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "clearDiarizationCache", 663, "ConcurrentSodaManager.java")).s("No cache available to delete.");
                                    return;
                                }
                            }
                            long a3 = hppVar.a();
                            hppVar.c();
                            boolean nativeDeleteSharedResources = Soda.nativeDeleteSharedResources(hppVar, hppVar.l);
                            hppVar.l = 0L;
                            hppVar.n = "";
                            hppVar.o = null;
                            ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "clearDiarizationCache", 675, "ConcurrentSodaManager.java")).v("Shared resources deleted. DiarizationProcessor present: %b", Boolean.valueOf(nativeDeleteSharedResources));
                            hppVar.e.isPresent();
                            if (nativeDeleteSharedResources) {
                                hppVar.e.get().a(navVar, a3);
                                return;
                            }
                            return;
                        }
                        ((lnz) ((lnz) hpp.a.h()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "scheduleSharedResourcesTimeout", 285, "ConcurrentSodaManager.java")).C("Attempted to delete shared resources %d but was %d.", j3, hppVar.l);
                    }
                }, mnjVar.b, TimeUnit.SECONDS);
            }
            if (z) {
                this.e.isPresent();
                this.e.get().b();
            }
        }
    }

    public final void e(String str, hpw hpwVar) {
        lob lobVar = a;
        ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "disconnect", 204, "ConcurrentSodaManager.java")).s("#disconnect");
        synchronized (this.h) {
            hqi b = b(str, hpwVar);
            if (b != null && b.q()) {
                ((lnz) ((lnz) lobVar.h()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "disconnect", 209, "ConcurrentSodaManager.java")).s("Deleting SODA");
                d(b, true);
            }
            if (this.i.containsKey(str)) {
                Map map = (Map) this.i.get(str);
                map.remove(hpwVar);
                if (map.isEmpty()) {
                    this.i.remove(str);
                }
            } else {
                ((lnz) ((lnz) lobVar.h()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "disconnect", 221, "ConcurrentSodaManager.java")).s("SODA not found");
            }
            if (hpwVar == this.o) {
                this.o = null;
                this.n = "";
            }
        }
    }

    public final boolean g(boolean z, String str) {
        if (!z || this.q.isEmpty()) {
            return false;
        }
        this.q.get();
        boolean contains = new moh(((jtb) Map.EL.getOrDefault(lmh.a, str, jtb.b)).c, jtb.a).contains(jtc.PRIVILEGED_FEATURE_PER_APP_CONCURRENCY);
        if (!contains) {
            ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "isPerAppConcurrencyEnabled", 773, "ConcurrentSodaManager.java")).v("Per app concurrency is not enabled for %s", str);
        }
        return contains;
    }
}
