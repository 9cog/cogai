package defpackage;

import java.io.File;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* renamed from: iri  reason: default package */
/* loaded from: classes.dex */
public final class iri implements inj, imj {
    public static final lve a = new iqx();
    public final ScheduledExecutorService b;
    public final ilm d = new ilm(lzj.a);
    public final Map e = new HashMap();
    private final List f;

    public iri(ScheduledExecutorService scheduledExecutorService, List list) {
        this.b = scheduledExecutorService;
        this.f = list;
    }

    @Override // defpackage.ilo
    public final String a() {
        return "DownloadFetcher";
    }

    @Override // defpackage.inj
    public final ing b(ino inoVar) {
        if (!inoVar.g().isEmpty()) {
            try {
                e((String) hgz.u(inoVar.g(), null));
                return ing.b(inoVar);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.ilc
    public final man c(ily ilyVar) {
        mbc mbcVar;
        ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/packs/DownloadFetcher", "cancel", 121, "DownloadFetcher.java")).v("Download fetcher cancelling %s", ilyVar);
        synchronized (this) {
            irh irhVar = (irh) this.e.get(ilyVar);
            if (irhVar != null) {
                synchronized (irhVar) {
                    mbcVar = irhVar.g;
                    if (mbcVar == null) {
                        irhVar.a.b(irhVar.d);
                        irhVar.g = new mbc();
                        mbcVar = irhVar.g;
                    }
                }
                return mbcVar;
            }
            return mgb.I(null);
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.concurrent.Executor, java.util.concurrent.ScheduledExecutorService, java.lang.Object] */
    @Override // defpackage.inj
    public final man d(ino inoVar, inh inhVar, File file) {
        man manVar;
        lgq g = inoVar.g();
        String str = (String) hgz.u(g, null);
        ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/packs/DownloadFetcher", "fetch", 99, "DownloadFetcher.java")).L("Download fetcher fetching %s to %s with params %s, url: %s", inoVar, file, inhVar, str);
        if (!g.isEmpty()) {
            synchronized (this) {
                irh irhVar = (irh) this.e.get(inoVar.o());
                if (irhVar == null) {
                    if (inhVar == null) {
                        inhVar = inh.c;
                    }
                    final irh irhVar2 = new irh(this, e(str), inoVar, inhVar, file);
                    this.e.put(inoVar.o(), irhVar2);
                    synchronized (irhVar2) {
                        lab labVar = new lab() { // from class: iqy
                            @Override // defpackage.lab
                            public final Object a() {
                                int i;
                                irh irhVar3 = irh.this;
                                String str2 = ((ikq) irhVar3.b.o()).a;
                                lgq g2 = irhVar3.b.g();
                                synchronized (irhVar3) {
                                    i = irhVar3.f;
                                    irhVar3.f = i + 1;
                                }
                                irk irkVar = irhVar3.a;
                                String str3 = (String) g2.get(i);
                                hgz.at(str3);
                                return irkVar.e(str2, str3, irhVar3.d, irhVar3.c, irhVar3.j);
                            }
                        };
                        luv luvVar = new luv(((lmc) irhVar2.b.g()).c);
                        kzk kzkVar = irhVar2.e;
                        ScheduledExecutorService scheduledExecutorService = irhVar2.i.b;
                        lve lveVar = a;
                        Object obj = lvf.a;
                        lai laiVar = lai.a;
                        kzi h = kzi.h(scheduledExecutorService);
                        hgz.an(true, "Either executor or scheduledExecutorService needs to be set.");
                        ?? r5 = ((kzm) h).a;
                        irhVar2.h = gsc.l(new lvf(labVar, luvVar, kzkVar, r5, r5, laiVar, lveVar), new Callable() { // from class: iqz
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                irh irhVar3 = irh.this;
                                synchronized (irhVar3.i) {
                                    irh irhVar4 = (irh) irhVar3.i.e.remove(irhVar3.b.o());
                                    if (irhVar4 != null) {
                                        irhVar4.close();
                                    }
                                }
                                synchronized (irhVar3) {
                                    mbc mbcVar = irhVar3.g;
                                    if (mbcVar != null) {
                                        mbcVar.d(null);
                                    }
                                }
                                return mgb.I(null);
                            }
                        }, irhVar2.i.b);
                    }
                    irhVar = irhVar2;
                }
                synchronized (irhVar) {
                    manVar = irhVar.h;
                }
            }
            return manVar;
        }
        throw new IllegalArgumentException("Manifest has no download URLs");
    }

    final irk e(String str) {
        for (irk irkVar : this.f) {
            if (str != null && irkVar.c(str)) {
                return irkVar;
            }
        }
        throw new IllegalArgumentException(String.format("No registered download protocol could support URL %s", str));
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, boolean z) {
        synchronized (this) {
            printWriter.println("## DownloadFetcher status report");
            imp a2 = imq.a();
            a2.b('|');
            printWriter.println("Ongoing downloads:");
            imo a3 = ina.a();
            a2.a = "pack";
            a3.b(a2.a());
            a2.a = "file";
            a3.b(a2.a());
            a3.b = "-There are no ongoing downloads-";
            for (Map.Entry entry : this.e.entrySet()) {
                a3.c(entry.getKey(), ((irh) entry.getValue()).d.getName());
            }
            a3.a().m(printWriter);
        }
    }
}
