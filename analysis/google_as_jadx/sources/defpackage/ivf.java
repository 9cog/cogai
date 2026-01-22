package defpackage;

import android.database.sqlite.SQLiteException;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ivf  reason: default package */
/* loaded from: classes.dex */
public final class ivf implements inj, imj {
    public static final long a = TimeUnit.DAYS.toMillis(1);
    public final idq b;
    private final ivr d;
    private final boolean e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final long i;
    private final int j;

    public ivf(ive iveVar) {
        this.d = iveVar.b;
        this.b = iveVar.i;
        this.e = iveVar.c;
        this.f = iveVar.d;
        this.g = iveVar.e;
        this.h = iveVar.f;
        this.i = iveVar.h;
        this.j = iveVar.g;
    }

    @Override // defpackage.ilo
    public final String a() {
        return "ScheduledDownloadFetcher";
    }

    @Override // defpackage.inj
    public final ing b(ino inoVar) {
        if (inoVar.g().isEmpty()) {
            ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadFetcher", "query", 235, "ScheduledDownloadFetcher.java")).v("Pack %s has no download URLs", inoVar);
            return null;
        }
        return ing.b(inoVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa A[Catch: ivq | IOException -> 0x010a, all -> 0x0111, TRY_ENTER, TryCatch #1 {ivq | IOException -> 0x010a, blocks: (B:4:0x001a, B:8:0x0033, B:9:0x0038, B:34:0x00fa, B:35:0x0100, B:40:0x0109), top: B:49:0x001a, outer: #0 }] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.ilc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized man c(ily ilyVar) {
        boolean z;
        man manVar;
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadFetcher", "cancel", 218, "ScheduledDownloadFetcher.java")).v("Canceling fetch for pack %s", ilyVar);
        try {
            ivr ivrVar = this.d;
            idq idqVar = this.b;
            String ilyVar2 = ilyVar.toString();
            long currentTimeMillis = System.currentTimeMillis();
            ilm ilmVar = ivl.a;
            boolean z2 = true;
            if (currentTimeMillis > 0) {
                z = true;
            } else {
                z = false;
            }
            hgz.aa(z);
            synchronized (ivl.b) {
                manVar = (man) ivl.d.get(ilyVar2);
                if (manVar == null) {
                    iom a2 = idqVar.a(ilyVar2);
                    if (a2 != null) {
                        if (!a2.c) {
                            if (ivl.f.e(ilyVar2)) {
                                ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "cancel", 224, "ScheduledDownloadManager.java")).v("Canceling active download: %s", a2.f().e());
                                izc izcVar = ivl.f;
                                ity ityVar = (ity) izcVar.d.get(ilyVar2);
                                if (ityVar != null) {
                                    ityVar.a(itq.CANCELLATION, (ilm) izcVar.a);
                                }
                                manVar = new mbc();
                                ivl.d.put(ilyVar2, manVar);
                            } else {
                                ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "cancel", 241, "ScheduledDownloadManager.java")).v("Canceling inactive download: %s", a2.f().e());
                                mbc mbcVar = (mbc) ivl.c.remove(ilyVar2);
                                if (mbcVar != null) {
                                    mbcVar.cancel(false);
                                }
                                idqVar.c(ilyVar2);
                                if (z2) {
                                    ivl.b(ivrVar, idqVar, null, currentTimeMillis, "download cancelled");
                                }
                                manVar = mgb.I(null);
                            }
                        } else {
                            ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "cancel", 258, "ScheduledDownloadManager.java")).v("Canceling completed download: %s", a2.f().e());
                            idqVar.c(ilyVar2);
                        }
                    }
                    z2 = false;
                    if (z2) {
                    }
                    manVar = mgb.I(null);
                }
            }
        } catch (ivq | IOException e) {
            return mgb.H(e);
        }
        return manVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Object, iod] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, iod] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, iod] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [ion] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [ino] */
    @Override // defpackage.inj
    public final man d(final ino inoVar, inh inhVar, File file) {
        boolean z;
        iom a2;
        mbc mbcVar;
        man J;
        String str;
        inh inhVar2 = inhVar;
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadFetcher", "fetch", 151, "ScheduledDownloadFetcher.java")).G("Fetching %s with params: %s", inoVar.o(), inhVar2);
        if (!inoVar.g().isEmpty()) {
            if (inhVar2 == null) {
                inhVar2 = inh.c;
            }
            String ilyVar = inoVar.o().toString();
            final ?? n = ioo.n();
            n.c(ilyVar);
            n.a = inoVar.e();
            ind indVar = (ind) inhVar2;
            n.d(indVar.a.c(inoVar.a()));
            n.l(inoVar.g());
            n.j(System.currentTimeMillis());
            n.h(inhVar2.j(this.e));
            n.f(inhVar2.h(this.f));
            n.g(inhVar2.i(this.g));
            n.e(inhVar2.g(this.h));
            n.k(this.i);
            n.b(file.getAbsolutePath());
            int i = this.j;
            int i2 = indVar.b;
            if (i2 != 0) {
                i = i2;
            }
            n.i(i);
            final iom iomVar = new iom(n.a(), false, null, 0L, 0L);
            try {
                try {
                    try {
                        try {
                            synchronized (this) {
                                try {
                                    ivr ivrVar = this.d;
                                    idq idqVar = this.b;
                                    long currentTimeMillis = System.currentTimeMillis();
                                    ilm ilmVar = ivl.a;
                                    if (currentTimeMillis > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    hgz.aa(z);
                                    String l = iomVar.l();
                                    try {
                                        synchronized (ivl.b) {
                                            try {
                                                a2 = idqVar.a(l);
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        if (a2 != null) {
                                                            boolean z2 = a2.c;
                                                            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "register", 108, "ScheduledDownloadManager.java")).H("Registering existing download %s, completed: %b", l, z2);
                                                            if (z2) {
                                                                idqVar.c(l);
                                                                String str2 = a2.d;
                                                                if (str2 != null && !str2.isEmpty()) {
                                                                    ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "register", 120, "ScheduledDownloadManager.java")).v("Pending completed download had failed, returning error %s", str2);
                                                                    J = mgb.H(new iuk(str2));
                                                                } else {
                                                                    ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "register", 125, "ScheduledDownloadManager.java")).s("Pending completed download had succeeded, completing future");
                                                                    if (!a2.i().isEmpty()) {
                                                                        str = (String) a2.i().get(0);
                                                                    } else {
                                                                        str = null;
                                                                    }
                                                                    J = mgb.I(new ini(str));
                                                                }
                                                                ivl.a.c(new ihn() { // from class: ivd
                                                                    @Override // defpackage.ihn
                                                                    public final void a(Object obj) {
                                                                        if (r3 != 0) {
                                                                            long j = ivf.a;
                                                                            ino inoVar2 = inoVar;
                                                                            Object obj2 = iomVar;
                                                                            lgq g = inoVar2.g();
                                                                            inc e = inoVar2.e();
                                                                            ime e2 = imf.e();
                                                                            iom iomVar2 = (iom) obj2;
                                                                            e2.c(iomVar2.o());
                                                                            e2.e(iomVar2.q());
                                                                            e2.d(iomVar2.p());
                                                                            e2.b(iomVar2.n());
                                                                            e2.a();
                                                                            ((ivg) obj).v(g, e);
                                                                            return;
                                                                        }
                                                                        long j2 = ivf.a;
                                                                        ino inoVar3 = inoVar;
                                                                        ((ivg) obj).w(inoVar3.g(), inoVar3.e(), (Throwable) iomVar);
                                                                    }
                                                                });
                                                                return J;
                                                            }
                                                            if ((iomVar.b() & 1) == 0) {
                                                                long j = iomVar.e;
                                                                long j2 = a2.e;
                                                                if (j < j2) {
                                                                    iomVar.m(j2);
                                                                    iomVar.f = a2.f;
                                                                }
                                                            }
                                                            idqVar.d(iomVar);
                                                        } else {
                                                            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "register", 141, "ScheduledDownloadManager.java")).v("Registering new download: %s", l);
                                                            try {
                                                                if (idqVar.a.getWritableDatabase().insertOrThrow("pending_downloads", null, iomVar.e()) < 0) {
                                                                    try {
                                                                        ?? r0 = idqVar.a;
                                                                        String l2 = iomVar.l();
                                                                        IOException iOException = new IOException("SqlitePendingDownloadQueue#insert, SQL insert failed, download: " + l2);
                                                                        r0.a(iOException);
                                                                        throw iOException;
                                                                    } catch (SQLiteException e) {
                                                                        e = e;
                                                                        ?? r2 = idqVar.a;
                                                                        IOException iOException2 = new IOException("SqlitePendingDownloadQueue#insert, SQL insert failed, download: ".concat(iomVar.l()), e);
                                                                        r2.a(iOException2);
                                                                        throw iOException2;
                                                                    }
                                                                }
                                                            } catch (SQLiteException e2) {
                                                                e = e2;
                                                            }
                                                        }
                                                        ivl.a.c(new ihn() { // from class: ivd
                                                            @Override // defpackage.ihn
                                                            public final void a(Object obj) {
                                                                if (r3 != 0) {
                                                                    long j3 = ivf.a;
                                                                    ino inoVar2 = inoVar;
                                                                    Object obj2 = iomVar;
                                                                    lgq g = inoVar2.g();
                                                                    inc e3 = inoVar2.e();
                                                                    ime e22 = imf.e();
                                                                    iom iomVar2 = (iom) obj2;
                                                                    e22.c(iomVar2.o());
                                                                    e22.e(iomVar2.q());
                                                                    e22.d(iomVar2.p());
                                                                    e22.b(iomVar2.n());
                                                                    e22.a();
                                                                    ((ivg) obj).v(g, e3);
                                                                    return;
                                                                }
                                                                long j22 = ivf.a;
                                                                ino inoVar3 = inoVar;
                                                                ((ivg) obj).w(inoVar3.g(), inoVar3.e(), (Throwable) iomVar);
                                                            }
                                                        });
                                                        return J;
                                                    } catch (ivq e3) {
                                                        e = e3;
                                                        n = inoVar;
                                                        ivl.a.c(new ihn() { // from class: ivd
                                                            @Override // defpackage.ihn
                                                            public final void a(Object obj) {
                                                                if (r3 != 0) {
                                                                    long j3 = ivf.a;
                                                                    ino inoVar2 = n;
                                                                    Object obj2 = e;
                                                                    lgq g = inoVar2.g();
                                                                    inc e32 = inoVar2.e();
                                                                    ime e22 = imf.e();
                                                                    iom iomVar2 = (iom) obj2;
                                                                    e22.c(iomVar2.o());
                                                                    e22.e(iomVar2.q());
                                                                    e22.d(iomVar2.p());
                                                                    e22.b(iomVar2.n());
                                                                    e22.a();
                                                                    ((ivg) obj).v(g, e32);
                                                                    return;
                                                                }
                                                                long j22 = ivf.a;
                                                                ino inoVar3 = n;
                                                                ((ivg) obj).w(inoVar3.g(), inoVar3.e(), (Throwable) e);
                                                            }
                                                        });
                                                        return mgb.H(e);
                                                    }
                                                    ivl.b(ivrVar, idqVar, null, currentTimeMillis, "download registered");
                                                    J = mgb.J(mbcVar);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    throw th;
                                                }
                                                mbcVar = (mbc) ivl.c.get(l);
                                                if (mbcVar == null) {
                                                    mbcVar = new mbc();
                                                    ivl.c.put(l, mbcVar);
                                                }
                                                izc izcVar = ivl.f;
                                                ity ityVar = (ity) izcVar.d.get(iomVar.l());
                                                if (ityVar != null) {
                                                    int a3 = iomVar.a();
                                                    int a4 = ityVar.a.a();
                                                    if (ityVar.b.equals(ivp.a(iomVar)) && a3 >= a4) {
                                                        if (a3 > a4 && !ityVar.b()) {
                                                            ityVar.a = iomVar;
                                                            ityVar.b = ivp.a(iomVar);
                                                            for (ity ityVar2 : izcVar.d.values()) {
                                                                if (ityVar2 != ityVar) {
                                                                    ityVar2.a(itq.PREEMPTED, (ilm) izcVar.a);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    ityVar.a(itq.PARAMETERS_CHANGED, (ilm) izcVar.a);
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            }
                        } catch (ivq e4) {
                            e = e4;
                            n = inoVar;
                        }
                    } catch (ivq e5) {
                        e = e5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (IOException e6) {
                return mgb.H(e6);
            }
        } else {
            throw new IllegalArgumentException("The pack manifest has no download URLs.");
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [imj, java.lang.Object] */
    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, boolean z) {
        printWriter.println("## ScheduledDownloadFetcher status report");
        printWriter.printf(Locale.US, "- requires charging: %b\n", Boolean.valueOf(this.f));
        printWriter.printf(Locale.US, "- requires unmetered: %b\n", Boolean.valueOf(this.e));
        printWriter.printf(Locale.US, "- requires idle: %b\n", Boolean.valueOf(this.g));
        printWriter.printf(Locale.US, "- requires battery-not-low: %b\n", Boolean.valueOf(this.h));
        printWriter.printf(Locale.US, "- scheduling flags: %s\n", ina.m(this.j));
        printWriter.println();
        this.b.b.v(printWriter, z);
    }
}
