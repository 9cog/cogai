package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: npz  reason: default package */
/* loaded from: classes.dex */
public class npz extends nfz {
    private static final Logger c = Logger.getLogger(npz.class.getName());
    private static final nfz d = new npu();
    public final ngt a;
    public nfz b;
    private final ScheduledFuture e;
    private final Executor f;
    private volatile boolean g;
    private nkf h;
    private List i = new ArrayList();
    private npy j;
    private ogl k;

    /* JADX INFO: Access modifiers changed from: protected */
    public npz(Executor executor, ScheduledExecutorService scheduledExecutorService, ngu nguVar) {
        long j;
        boolean d2;
        String str;
        a.x(executor, "callExecutor");
        this.f = executor;
        a.x(scheduledExecutorService, "scheduler");
        ngt k = ngt.k();
        this.a = k;
        ngu b = k.b();
        ScheduledFuture<?> scheduledFuture = null;
        if (nguVar != null || b != null) {
            if (nguVar != null) {
                j = nguVar.b(TimeUnit.NANOSECONDS);
            } else {
                j = Long.MAX_VALUE;
            }
            if (b != null && b.b(TimeUnit.NANOSECONDS) < j) {
                j = b.b(TimeUnit.NANOSECONDS);
                Logger logger = c;
                if (logger.isLoggable(Level.FINE)) {
                    StringBuilder sb = new StringBuilder(String.format(Locale.US, "Call timeout set to '%d' ns, due to context deadline.", Long.valueOf(j)));
                    if (nguVar == null) {
                        sb.append(" Explicit call timeout was not set.");
                    } else {
                        sb.append(String.format(Locale.US, " Explicit call timeout was '%d' ns.", Long.valueOf(nguVar.b(TimeUnit.NANOSECONDS))));
                    }
                    logger.logp(Level.FINE, "io.grpc.internal.DelayedClientCall", "scheduleDeadlineIfNeeded", sb.toString());
                }
            }
            long abs = Math.abs(j) / TimeUnit.SECONDS.toNanos(1L);
            long abs2 = Math.abs(j) % TimeUnit.SECONDS.toNanos(1L);
            StringBuilder sb2 = new StringBuilder();
            if (nguVar == null) {
                d2 = true;
            } else if (b == null) {
                d2 = false;
            } else {
                d2 = b.d(nguVar);
            }
            if (true != d2) {
                str = "CallOptions";
            } else {
                str = "Context";
            }
            if (j < 0) {
                sb2.append("ClientCall started after ");
                sb2.append(str);
                sb2.append(" deadline was exceeded. Deadline has been exceeded for ");
            } else {
                sb2.append("Deadline ");
                sb2.append(str);
                sb2.append(" will be exceeded in ");
            }
            sb2.append(abs);
            sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
            sb2.append("s. ");
            scheduledFuture = scheduledExecutorService.schedule(new nps(this, sb2, 1, null), j, TimeUnit.NANOSECONDS);
        }
        this.e = scheduledFuture;
    }

    private final void j(Runnable runnable) {
        synchronized (this) {
            if (!this.g) {
                this.i.add(runnable);
            } else {
                runnable.run();
            }
        }
    }

    @Override // defpackage.nfz
    public final void a(String str, Throwable th) {
        nkf f;
        nkf nkfVar = nkf.c;
        if (str != null) {
            f = nkfVar.f(str);
        } else {
            f = nkfVar.f("Call cancelled without message");
        }
        if (th != null) {
            f = f.e(th);
        }
        g(f, false);
    }

    @Override // defpackage.nfz
    public final void b() {
        j(new npx(this, 1));
    }

    @Override // defpackage.nfz
    public final void c(int i) {
        if (this.g) {
            this.b.c(i);
        } else {
            j(new npt(this, i));
        }
    }

    @Override // defpackage.nfz
    public final void d(Object obj) {
        if (this.g) {
            this.b.d(obj);
        } else {
            j(new nps(this, obj, 2, null));
        }
    }

    @Override // defpackage.nfz
    public final void e(ogl oglVar, niy niyVar) {
        boolean z;
        nkf nkfVar;
        boolean z2;
        if (this.k == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "already started");
        synchronized (this) {
            this.k = oglVar;
            nkfVar = this.h;
            z2 = this.g;
            if (!z2) {
                npy npyVar = new npy(oglVar);
                this.j = npyVar;
                oglVar = npyVar;
            }
        }
        if (nkfVar != null) {
            this.f.execute(new npv(this, oglVar, nkfVar));
        } else if (z2) {
            this.b.e(oglVar, niyVar);
        } else {
            j(new npw(this, oglVar, niyVar, 1));
        }
    }

    public final void g(nkf nkfVar, boolean z) {
        ogl oglVar;
        boolean z2;
        synchronized (this) {
            if (this.b == null) {
                i(d);
                oglVar = this.k;
                this.h = nkfVar;
                z2 = false;
            } else if (!z) {
                oglVar = null;
                z2 = true;
            } else {
                return;
            }
            if (z2) {
                j(new nps(this, nkfVar, 0));
            } else {
                if (oglVar != null) {
                    this.f.execute(new npv(this, oglVar, nkfVar));
                }
                h();
            }
            f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (r0.hasNext() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        npy npyVar;
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.i.isEmpty()) {
                    break;
                }
                list = this.i;
                this.i = arrayList;
            }
            if (npyVar == null) {
                this.f.execute(new npr(this, npyVar));
                return;
            }
            return;
            list.clear();
            arrayList = list;
        }
        this.i = null;
        this.g = true;
        npyVar = this.j;
        if (npyVar == null) {
        }
    }

    public final void i(nfz nfzVar) {
        boolean z;
        nfz nfzVar2 = this.b;
        if (nfzVar2 == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.aq(z, "realCall already set to %s", nfzVar2);
        ScheduledFuture scheduledFuture = this.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.b = nfzVar;
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("realCall", this.b);
        return aA.toString();
    }

    protected void f() {
    }
}
