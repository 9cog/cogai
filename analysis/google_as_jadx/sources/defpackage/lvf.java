package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: lvf  reason: default package */
/* loaded from: classes.dex */
public final class lvf extends lyo {
    public static final Object a;
    public final lab b;
    public final luy c;
    public final kzk d;
    public final kzz e;
    public final lve f;
    private final Executor k;
    public volatile int g = 0;
    private final AtomicReference l = new AtomicReference(mgb.I(new Object()));

    static {
        Logger.getLogger(lvf.class.getCanonicalName());
        a = new Object();
    }

    public lvf(lab labVar, luy luyVar, kzk kzkVar, Executor executor, ScheduledExecutorService scheduledExecutorService, lai laiVar, lve lveVar) {
        this.b = labVar;
        this.c = luyVar;
        hgz.at(kzkVar);
        this.d = kzkVar;
        this.k = new lvc(this, executor);
        mgb.C(scheduledExecutorService);
        this.f = lveVar;
        this.e = kzz.b(laiVar);
        e();
        c(new lvb(), executor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lyo
    public final String a() {
        String am;
        man manVar = (man) this.l.get();
        String manVar2 = manVar.toString();
        luy luyVar = this.c;
        kzk kzkVar = this.d;
        String obj = this.b.toString();
        String obj2 = kzkVar.toString();
        String obj3 = luyVar.toString();
        int i = this.g;
        if (manVar.isDone()) {
            am = "";
        } else {
            am = a.am(manVar2, ", activeTry=[", "]");
        }
        return "futureSupplier=[" + obj + "], shouldContinue=[" + obj2 + "], strategy=[" + obj3 + "], tries=[" + i + "]" + am;
    }

    @Override // defpackage.lyo
    protected final void b() {
        man manVar = (man) this.l.getAndSet(mgb.G());
        if (manVar != null) {
            boolean z = true;
            if (isCancelled() && !o()) {
                z = false;
            }
            manVar.cancel(z);
        }
    }

    public final void e() {
        mbc mbcVar = new mbc();
        final man h = lys.h((man) this.l.getAndSet(mbcVar), new lzc() { // from class: luz
            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, man] */
            @Override // defpackage.lzc
            public final man a(Object obj) {
                lvf lvfVar = lvf.this;
                lvfVar.g++;
                try {
                    return lvfVar.b.a();
                } catch (Exception e) {
                    lvfVar.n(e);
                    return mgb.I(null);
                }
            }
        }, this.k);
        mbcVar.p(lxz.h(h, Exception.class, new lzc() { // from class: lva
            @Override // defpackage.lzc
            public final man a(Object obj) {
                man manVar = h;
                Exception exc = (Exception) obj;
                if (!manVar.isCancelled()) {
                    lvf lvfVar = lvf.this;
                    kzz kzzVar = lvfVar.e;
                    int i = lvfVar.g;
                    kzzVar.a(TimeUnit.MILLISECONDS);
                    luy luyVar = lvfVar.c;
                    long j = -1;
                    if (luyVar.bx(i) && true == luyVar.bx(i)) {
                        j = 0;
                    }
                    if (j >= 0 && lvfVar.d.a(exc)) {
                        ((lpe) ((lpe) ilj.a.l().i(exc)).j("com/google/android/libraries/micore/superpacks/packs/DownloadFetcher$1", "retryableExceptionCaught", 66, "DownloadFetcher.java")).s("Retriable exception caught");
                        lvfVar.e();
                        return mgb.I(lvf.a);
                    }
                    ((lpe) ((lpe) ilj.a.l().i(exc)).j("com/google/android/libraries/micore/superpacks/packs/DownloadFetcher$1", "terminalExceptionCaught", 72, "DownloadFetcher.java")).s("Terminal exception caught");
                    int i2 = lvfVar.g;
                    throw new luu(exc);
                }
                return manVar;
            }
        }, this.k));
        mbcVar.c(new lvd(this, mbcVar), lzj.a);
    }
}
