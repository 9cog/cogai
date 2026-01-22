package defpackage;

import j$.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lyw  reason: default package */
/* loaded from: classes.dex */
public abstract class lyw extends lza {
    private static final mam b = new mam(lyw.class);
    private lgh c;
    private final boolean d;
    private final boolean e;

    public lyw(lgh lghVar, boolean z, boolean z2) {
        super(lghVar.size());
        hgz.at(lghVar);
        this.c = lghVar;
        this.d = z;
        this.e = z2;
    }

    private final void t(int i, Future future) {
        try {
            f(i, a.i(future));
        } catch (ExecutionException e) {
            u(e.getCause());
        } catch (Throwable th) {
            u(th);
        }
    }

    private final void u(Throwable th) {
        hgz.at(th);
        if (this.d && !n(th)) {
            Set set = this.seenExceptions;
            if (set == null) {
                Set u = hie.u();
                e(u);
                lza.a.b(this, u);
                set = (Set) Objects.requireNonNull(this.seenExceptions);
            }
            if (w(set, th)) {
                v(th);
                return;
            }
        }
        if (th instanceof Error) {
            v(th);
        }
    }

    private static void v(Throwable th) {
        String str;
        if (true != (th instanceof Error)) {
            str = "Got more than one input Future failure. Logging failures after the first";
        } else {
            str = "Input Future failed with Error";
        }
        b.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", str, th);
    }

    private static boolean w(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lyo
    public final String a() {
        lgh lghVar = this.c;
        if (lghVar != null) {
            return "futures=".concat(lghVar.toString());
        }
        return super.a();
    }

    @Override // defpackage.lyo
    protected final void b() {
        boolean z;
        lgh lghVar = this.c;
        s(lyv.OUTPUT_FUTURE_DONE);
        boolean isCancelled = isCancelled();
        if (lghVar != null) {
            z = true;
        } else {
            z = false;
        }
        if (isCancelled & z) {
            boolean o = o();
            lnq it = lghVar.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(o);
            }
        }
    }

    @Override // defpackage.lza
    public final void e(Set set) {
        hgz.at(set);
        if (!isCancelled()) {
            w(set, (Throwable) Objects.requireNonNull(j()));
        }
    }

    public abstract void f(int i, Object obj);

    public final void g(lgh lghVar) {
        boolean z;
        int a = lza.a.a(this);
        int i = 0;
        if (a >= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Less than 0 remaining futures");
        if (a == 0) {
            if (lghVar != null) {
                lnq it = lghVar.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        t(i, future);
                    }
                    i++;
                }
            }
            this.seenExceptions = null;
            h();
            s(lyv.ALL_INPUT_FUTURES_PROCESSED);
        }
    }

    public abstract void h();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void q() {
        final lgh lghVar;
        Objects.requireNonNull(this.c);
        if (this.c.isEmpty()) {
            h();
        } else if (this.d) {
            lnq it = this.c.iterator();
            final int i = 0;
            while (it.hasNext()) {
                final man manVar = (man) it.next();
                int i2 = i + 1;
                if (manVar.isDone()) {
                    r(i, manVar);
                } else {
                    manVar.c(new Runnable() { // from class: lyt
                        @Override // java.lang.Runnable
                        public final void run() {
                            lyw.this.r(i, manVar);
                        }
                    }, lzj.a);
                }
                i = i2;
            }
        } else {
            lgh lghVar2 = this.c;
            if (true != this.e) {
                lghVar = null;
            } else {
                lghVar = lghVar2;
            }
            Runnable runnable = new Runnable() { // from class: lyu
                @Override // java.lang.Runnable
                public final void run() {
                    lyw.this.g(lghVar);
                }
            };
            lnq it2 = lghVar2.iterator();
            while (it2.hasNext()) {
                man manVar2 = (man) it2.next();
                if (manVar2.isDone()) {
                    g(lghVar);
                } else {
                    manVar2.c(runnable, lzj.a);
                }
            }
        }
    }

    public final void r(int i, man manVar) {
        try {
            if (manVar.isCancelled()) {
                this.c = null;
                cancel(false);
            } else {
                t(i, manVar);
            }
        } finally {
            g(null);
        }
    }

    public void s(lyv lyvVar) {
        hgz.at(lyvVar);
        this.c = null;
    }
}
