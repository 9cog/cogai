package defpackage;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.RemoteException;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* compiled from: PG */
/* renamed from: gdt  reason: default package */
/* loaded from: classes.dex */
public final class gdt implements gdd {
    public static final lph a = flw.a;
    public final egv b;
    public final egz c;
    public final Optional d;
    public final hdy e;
    public final gdf f;
    public final lgy g;
    public final ConcurrentHashMap h = new ConcurrentHashMap();
    public long i;
    public fph j;
    public final hmg k;
    public final hnd l;
    public final nzn m;
    private final ScheduledExecutorService n;
    private final mar o;
    private final lgy p;
    private final bko q;

    public gdt(SortedSet sortedSet, ScheduledExecutorService scheduledExecutorService, hnd hndVar, egv egvVar, mar marVar, nzn nznVar, egz egzVar, Optional optional, hdy hdyVar, bko bkoVar) {
        gdc[] values;
        int i;
        this.o = marVar;
        Objects.requireNonNull(bkoVar);
        marVar.execute(new gdj(bkoVar));
        EnumMap enumMap = new EnumMap(gdc.class);
        EnumMap enumMap2 = new EnumMap(gdc.class);
        for (gdc gdcVar : gdc.values()) {
            if (gdcVar != gdc.UNKNOWN) {
                ArrayList arrayList = new ArrayList();
                Iterator it = sortedSet.iterator();
                while (it.hasNext()) {
                    gcd gcdVar = (gcd) it.next();
                    if (gcdVar.b() == gdcVar) {
                        if (enumMap.containsKey(gdcVar)) {
                            ((Set) enumMap.get(gdcVar)).addAll(gcdVar.d());
                        } else {
                            enumMap.put((EnumMap) gdcVar, (gdc) new HashSet(gcdVar.d()));
                        }
                        arrayList.add(gcdVar);
                    }
                }
                enumMap2.put((EnumMap) gdcVar, (gdc) lgq.j(arrayList));
            }
        }
        this.g = lgy.h(enumMap2);
        EnumMap enumMap3 = new EnumMap(gdc.class);
        for (Map.Entry entry : enumMap.entrySet()) {
            enumMap3.put((EnumMap) ((gdc) entry.getKey()), (gdc) lhz.G((Collection) entry.getValue()));
        }
        lgy h = lgy.h(enumMap3);
        this.p = h;
        lgy lgyVar = this.g;
        lph lphVar = gdw.a;
        lnq it2 = lgyVar.keySet().iterator();
        while (it2.hasNext()) {
            gdc gdcVar2 = (gdc) it2.next();
            ((lpe) gdw.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerUtils", "logScreenProcessorProviders", 95, "ScreenProcessorManagerUtils.java")).s("------------------------------");
            ((lpe) gdw.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerUtils", "logScreenProcessorProviders", 96, "ScreenProcessorManagerUtils.java")).z("Found %d %s ScreenProcessorProviders:", ((lgq) lgyVar.get(gdcVar2)).size(), gdcVar2);
            lgq lgqVar = (lgq) lgyVar.get(gdcVar2);
            int size = lgqVar.size();
            int i2 = 0;
            while (i2 < size) {
                lgy lgyVar2 = lgyVar;
                ((lpe) gdw.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerUtils", "logScreenProcessorProviders", 100, "ScreenProcessorManagerUtils.java")).r((gcd) lgqVar.get(i2));
                ((lpe) gdw.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerUtils", "logScreenProcessorProviders", 101, "ScreenProcessorManagerUtils.java")).t("Found %d input sources:", ((lhz) h.get(gdcVar2)).size());
                lnq it3 = ((lhz) h.get(gdcVar2)).iterator();
                while (true) {
                    i = i2 + 1;
                    if (it3.hasNext()) {
                        ((lpe) gdw.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerUtils", "logScreenProcessorProviders", 103, "ScreenProcessorManagerUtils.java")).r((gdb) it3.next());
                        h = h;
                    }
                }
                i2 = i;
                lgyVar = lgyVar2;
            }
            ((lpe) gdw.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerUtils", "logScreenProcessorProviders", 106, "ScreenProcessorManagerUtils.java")).s("------------------------------");
            h = h;
            lgyVar = lgyVar;
        }
        this.n = scheduledExecutorService;
        this.l = hndVar;
        this.b = egvVar;
        this.f = new gdf(scheduledExecutorService);
        this.k = new hmg((byte[]) null);
        this.m = nznVar;
        this.c = egzVar;
        this.d = optional;
        this.e = hdyVar;
        this.q = bkoVar;
    }

    public static gdc g(foo fooVar) {
        fon fonVar = new fon(fooVar);
        if (!fonVar.a()) {
            int ac = dor.ac(fonVar.a.n);
            if (ac != 0 && ac == 7) {
                return gdc.SELECT_MODE;
            }
            int i = fooVar.n;
            int ac2 = dor.ac(i);
            if (ac2 != 0 && ac2 == 2) {
                return gdc.LONG_PRESS;
            }
            int ac3 = dor.ac(i);
            if (ac3 != 0 && ac3 == 6) {
                return gdc.SCREENSHOT_NOTIFICATION;
            }
            int ac4 = dor.ac(i);
            if (ac4 != 0 && ac4 == 10) {
                return gdc.OCR_SMART_REPLY;
            }
            int ac5 = dor.ac(i);
            if (ac5 != 0 && ac5 == 8) {
                return gdc.SETUP;
            }
            if (fonVar.b()) {
                return gdc.COMPOSE;
            }
            if (!fonVar.c()) {
                int ac6 = dor.ac(fonVar.a.n);
                if (ac6 != 0 && ac6 == 12) {
                    return gdc.OVERVIEW_SHARING;
                }
                int ac7 = dor.ac(fooVar.n);
                if (ac7 != 0 && ac7 == 13) {
                    return gdc.QUICK_SHARE;
                }
                return gdc.UNKNOWN;
            }
            return gdc.PIXEL_SEARCH;
        }
        return gdc.CHIPS;
    }

    private final synchronized maf j(final gca gcaVar) {
        man manVar;
        maf mafVar;
        if (this.f.f(gcaVar.e.longValue(), gcaVar.k)) {
            manVar = mgb.I(null);
        } else {
            gdf gdfVar = this.f;
            if (gdfVar.e.isCancelled()) {
                gdfVar.e = new mbc();
            }
            manVar = gdfVar.e;
        }
        man g = lys.g(maf.q(manVar), new kza() { // from class: gdq
            @Override // defpackage.kza
            public final Object a(Object obj) {
                gca gcaVar2;
                Void r7 = (Void) obj;
                gdt gdtVar = gdt.this;
                gca gcaVar3 = gcaVar;
                synchronized (gdtVar) {
                    gcaVar2 = null;
                    if (!gdtVar.f.f(gcaVar3.e.longValue(), gcaVar3.k)) {
                        ((lpe) ((lpe) gdt.a.f()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "getBitmapFuture", 804, "ScreenProcessorManagerImpl.java")).s("Bitmap not received");
                    } else {
                        Bitmap a2 = gdtVar.f.a();
                        Uri uri = gdtVar.f.d;
                        if (a2 == null) {
                            ((lpe) ((lpe) gdt.a.f()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "getBitmapFuture", 810, "ScreenProcessorManagerImpl.java")).t("No bitmap found for taskId = %d", gcaVar3.k);
                        } else {
                            if (a2.getConfig() != Bitmap.Config.ARGB_8888) {
                                a2 = a2.copy(Bitmap.Config.ARGB_8888, false);
                                gdtVar.f.e(a2);
                            }
                            gbz gbzVar = new gbz(gcaVar3);
                            gbzVar.a = a2;
                            gbzVar.f = uri;
                            gcaVar2 = gbzVar.a();
                        }
                    }
                }
                return gcaVar2;
            }
        }, this.n);
        mafVar = (maf) g;
        return (maf) lxz.g(lxz.g(mafVar.r(150L, TimeUnit.MILLISECONDS, this.n), TimeoutException.class, new gdl(2), this.n), CancellationException.class, new gdl(1), this.n);
    }

    private final maf k(gdc gdcVar, final gca gcaVar) {
        final ArrayList arrayList = new ArrayList();
        this.i = hnd.K().toEpochMilli();
        if (!this.p.containsKey(gdcVar)) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "populateInputSourcesFutures", 844, "ScreenProcessorManagerImpl.java")).v("Scenario %s is currently not available.", gdcVar);
        } else {
            lnq it = ((lhz) this.p.get(gdcVar)).iterator();
            while (it.hasNext()) {
                int ordinal = ((gdb) it.next()).ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "populateInputSourcesFutures", 856, "ScreenProcessorManagerImpl.java")).s("Unhandled InputSource. Returning null future.");
                        arrayList.add(maf.q(mgb.I(null)));
                    } else {
                        bqu.a(new ComponentName(gcaVar.i, gcaVar.j), gcaVar.k);
                        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "getScreenContentFuture", 766, "ScreenProcessorManagerImpl.java")).s("-- Cache has no contents.");
                        arrayList.add(lys.g(lxz.g(maf.q(mgb.I(eka.a)).r(150L, TimeUnit.MILLISECONDS, this.n), TimeoutException.class, new gdl(0), this.n), new kza() { // from class: gdm
                            @Override // defpackage.kza
                            public final Object a(Object obj) {
                                lph lphVar = gdt.a;
                                gbz gbzVar = new gbz(gca.this);
                                gbzVar.b = (eka) obj;
                                return gbzVar.a();
                            }
                        }, this.n));
                    }
                } else {
                    arrayList.add(j(gcaVar));
                }
            }
        }
        return (maf) lxz.h(maf.q(mgb.S(arrayList).a(new Callable() { // from class: gdn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                gbz gbzVar = new gbz(gcaVar);
                for (maf mafVar : arrayList) {
                    gca gcaVar2 = (gca) mgb.P(mafVar);
                    if (gcaVar2 == null) {
                        ((lpe) ((lpe) gdt.a.g()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "tryGetAllInputSources", 599, "ScreenProcessorManagerImpl.java")).s("Can't run parseContents because there are InputSources that are missing.");
                        return null;
                    }
                    eka ekaVar = gcaVar2.b;
                    if (ekaVar != null) {
                        gbzVar.b = ekaVar;
                        ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "tryGetAllInputSources", 606, "ScreenProcessorManagerImpl.java")).s("Adding screen content");
                    }
                    Bitmap bitmap = gcaVar2.a;
                    if (bitmap != null) {
                        gbzVar.a = bitmap;
                    }
                    Uri uri = gcaVar2.f;
                    if (uri != null) {
                        gbzVar.f = uri;
                    }
                    ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "tryGetAllInputSources", 614, "ScreenProcessorManagerImpl.java")).u("Fetching input sources took %d ms", hnd.K().toEpochMilli() - gdt.this.i);
                }
                return gbzVar.a();
            }
        }, this.n)).r(350L, TimeUnit.MILLISECONDS, this.n), TimeoutException.class, new gdo(0), this.n);
    }

    private final synchronized boolean l(int i, String str, String str2, frc frcVar, long j, gdc gdcVar) {
        gcq gcqVar = (gcq) this.h.get(gdcVar);
        if (gcqVar != null && gcqVar.c()) {
            if (gcqVar.g(i, str, str2, frcVar, j, gdcVar)) {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "shouldRequestContinue", 560, "ScreenProcessorManagerImpl.java")).v("Duplicate request, updating ContentCallback in requestToken and returning.  %s", str);
                return false;
            }
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "shouldRequestContinue", 565, "ScreenProcessorManagerImpl.java")).v("Different request, updating requestToken. %s", str);
            this.m.B();
            this.h.put(gdcVar, gcq.h(i, new ComponentName(str, str2), frcVar, j, gdcVar));
            return true;
        }
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "shouldRequestContinue", 547, "ScreenProcessorManagerImpl.java")).v("New request, creating requestToken. %s", str);
        this.m.B();
        this.h.put(gdcVar, gcq.h(i, new ComponentName(str, str2), frcVar, j, gdcVar));
        return true;
    }

    @Override // defpackage.gdd
    public final void a(egz egzVar, foc focVar) {
        int i;
        int E;
        if (focVar.c == 6 && (E = dor.E(((fod) focVar.d).c)) != 0 && E == 3) {
            synchronized (this) {
                this.f.c();
            }
        }
        lgq h = h();
        int i2 = ((lmc) h).c;
        int i3 = 0;
        while (i3 < i2) {
            lnr listIterator = ((lgq) ((gcd) h.get(i3)).e()).listIterator();
            while (true) {
                i = i3 + 1;
                if (listIterator.hasNext()) {
                    gcb gcbVar = (gcb) listIterator.next();
                    try {
                        gcbVar.c(egzVar, focVar);
                    } catch (Throwable unused) {
                        ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "notifyInteraction", 359, "ScreenProcessorManagerImpl.java")).v("%s.notifyInteraction failed", gcbVar.b());
                    }
                }
            }
            i3 = i;
        }
    }

    @Override // defpackage.gdd
    public final synchronized void b(int i, Bitmap bitmap, long j, Uri uri) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "processContextImage", 334, "ScreenProcessorManagerImpl.java")).t("Process context image for taskId %s", i);
        this.f.d(i, bitmap, j, uri);
    }

    @Override // defpackage.gdd
    public final void c(fnq fnqVar, gca gcaVar, foo fooVar, frd frdVar) {
        gdc g = g(fooVar);
        bko bkoVar = this.q;
        Objects.requireNonNull(bkoVar);
        this.o.execute(new gdj(bkoVar));
        lph lphVar = a;
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "classifyContentSelections", 227, "ScreenProcessorManagerImpl.java")).v("Classify content selections for scenario %s", g);
        if (!this.g.containsKey(g)) {
            ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "classifyContentSelections", 229, "ScreenProcessorManagerImpl.java")).v("Scenario: %s doesn't have any associated ScreenProcessors or is disabled.", g);
            return;
        }
        mgb.Q(lxz.h(k(g, gcaVar), CancellationException.class, new gdo(1), this.n), new gds(this, g, fnqVar, fooVar, f("CLASSIFY_SELECTIONS"), frdVar, gcaVar), this.n);
    }

    @Override // defpackage.gdd
    public final void d(final gca gcaVar, foo fooVar, final frc frcVar) {
        int ac = dor.ac(fooVar.n);
        if (ac != 0 && ac == 8) {
            this.n.execute(new Runnable() { // from class: gdp
                @Override // java.lang.Runnable
                public final void run() {
                    nzn nznVar;
                    gdt gdtVar = gdt.this;
                    gdtVar.m.B();
                    lgq h = gdtVar.h();
                    int i = ((lmc) h).c;
                    lph lphVar = gdw.a;
                    frc frcVar2 = frcVar;
                    int i2 = 0;
                    while (true) {
                        nznVar = gdtVar.m;
                        if (i2 >= i) {
                            break;
                        }
                        gcd gcdVar = (gcd) h.get(i2);
                        try {
                            StringBuilder sb = new StringBuilder();
                            lnr listIterator = ((lgq) gcdVar.e()).listIterator();
                            while (listIterator.hasNext()) {
                                sb.append(((gcb) listIterator.next()).b());
                                sb.append("; ");
                            }
                            gcdVar.f();
                            nznVar.C("Provider[" + gcdVar.c() + "]", sb.toString());
                        } catch (Throwable unused) {
                            ((lpe) ((lpe) gdw.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerUtils", "obtainSetupInfo", 42, "ScreenProcessorManagerUtils.java")).s("ScreenProcessorProvider initialization failed");
                            nznVar.C("Provider[" + gcdVar.c() + "]", "ERROR");
                            nznVar.E(String.format("Initialization of %s  provider failed.", gcdVar.c()));
                        }
                        i2++;
                    }
                    gdtVar.j = (fph) ((mns) nznVar.a).m();
                    mns createBuilder = fnq.a.createBuilder();
                    fph fphVar = (fph) ((mns) gdtVar.m.a).m();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    gca gcaVar2 = gcaVar;
                    fnq fnqVar = (fnq) createBuilder.b;
                    fphVar.getClass();
                    fnqVar.i = fphVar;
                    fnqVar.b |= 32;
                    try {
                        frcVar2.b(doz.E(doz.Y((fnq) createBuilder.m()), gcaVar2.g.intValue()));
                    } catch (RemoteException unused2) {
                        ((lpe) ((lpe) gdt.a.g()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "initializeProviders", 516, "ScreenProcessorManagerImpl.java")).s("Unable to provide initialization to caller.");
                    }
                }
            });
            return;
        }
        gdc g = g(fooVar);
        if (!l(gcaVar.k, gcaVar.i, gcaVar.j, frcVar, gcaVar.e.longValue(), g)) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "suggestContentSelections", 146, "ScreenProcessorManagerImpl.java")).s("Duplicate or invalid request found, not proceeding with request.");
        } else if (!this.g.containsKey(g)) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "suggestContentSelections", 150, "ScreenProcessorManagerImpl.java")).v("Scenario: %s doesn't have any associated ScreenProcessors or is disabled.", g);
        } else {
            mgb.Q(k(g, gcaVar), new gdr(this, fooVar, gcaVar, g), this.n);
        }
    }

    @Override // defpackage.gdd
    public final void e(PrintWriter printWriter) {
        gdw.a(this.j, printWriter);
        this.k.g(printWriter);
    }

    public final eil f(String str) {
        eil a2 = ((fhq) this.m.c).a(str);
        a2.e();
        return a2;
    }

    public final lgq h() {
        return lgq.k(Collection.EL.stream(this.g.values()).flatMap(new gdh(3)).iterator());
    }

    public final synchronized boolean i(foo fooVar, gca gcaVar, gdc gdcVar) {
        gcq gcqVar = (gcq) this.h.get(gdcVar);
        if (fooVar != null && gcqVar != null && gcqVar.c()) {
            if (!gcqVar.e(gcaVar.k, gcaVar.i, gcaVar.j, gdcVar)) {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "doRequestsMatch", 882, "ScreenProcessorManagerImpl.java")).s("-- Interaction context / ongoing token do not match");
                return false;
            }
            return true;
        }
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "doRequestsMatch", 877, "ScreenProcessorManagerImpl.java")).s("-- Interaction context / callback is empty");
        return false;
    }
}
