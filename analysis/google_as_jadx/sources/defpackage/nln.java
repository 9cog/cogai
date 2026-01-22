package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: nln  reason: default package */
/* loaded from: classes.dex */
public final class nln extends nlp implements npn {
    public final nkz a;
    public final nlc b;
    public final long c;
    public ScheduledFuture d;
    private final nud n;
    private final Executor o;
    private final AtomicInteger p;
    private nts q;
    private int r;
    private final nxl s;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.concurrent.Executor, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nln(nle nleVar, nko nkoVar, npf npfVar) {
        super(r0, r9, nho.a(nln.class, r1 + "->" + r2));
        nud nudVar = nleVar.c;
        nfs nfsVar = npfVar.b;
        Context context = nleVar.a;
        nkv nkvVar = nleVar.g;
        nfs nfsVar2 = nfs.a;
        nfq nfqVar = new nfq(nfs.a);
        nfqVar.b(nra.a, njt.NONE);
        nfqVar.b(nra.b, nfsVar);
        nfqVar.b(nhe.b, nko.b(context));
        nfqVar.b(nhe.a, nkoVar);
        nfqVar.b(h, nkvVar);
        nfs a = nfqVar.a();
        String simpleName = nleVar.a.getClass().getSimpleName();
        String valueOf = String.valueOf(nkoVar);
        this.r = 1001;
        nud nudVar2 = nleVar.d;
        this.n = nudVar2;
        this.a = nleVar.e;
        this.o = nudVar2.a();
        this.c = 60000L;
        this.p = new AtomicInteger();
        lai laiVar = lai.a;
        this.s = new nxl();
        this.b = new nmy(nleVar.b, nleVar.a, nkoVar.a.cloneFilter(), this);
    }

    private static npb B(nkf nkfVar, ngc[] ngcVarArr) {
        nxr.d(nxr.b(ngcVarArr));
        return new nqs(nkfVar, ngcVarArr);
    }

    @Override // defpackage.npe
    public final synchronized npb b(njc njcVar, niy niyVar, nfw nfwVar, ngc[] ngcVarArr) {
        nkf f;
        if (!A(3)) {
            if (x()) {
                f = this.l;
            } else {
                f = nkf.j.f("newStream() before transportReady()");
            }
            return B(f, ngcVarArr);
        }
        int i = this.r;
        int i2 = i + 1;
        this.r = i2;
        if (i2 == 16777215) {
            this.r = 1001;
        }
        nxr b = nxr.b(ngcVarArr);
        nly nlyVar = new nly(this, this.k, i, nrh.h(nfwVar));
        if (this.j.putIfAbsent(Integer.valueOf(i), nlyVar) == null) {
            if (nlyVar.a && this.p.getAndIncrement() == 0) {
                this.q.a(true);
            }
            nmn nmnVar = new nmn(this, i, njcVar, niyVar, b);
            if (njcVar.a.a()) {
                return new nmz(nlyVar, nmnVar);
            }
            return new nmh(nlyVar, nmnVar);
        }
        nkf f2 = nkf.j.f("Clashing call IDs");
        u(f2, true);
        return B(f2, ngcVarArr);
    }

    @Override // defpackage.ntt
    public final synchronized Runnable d(nts ntsVar) {
        this.q = ntsVar;
        return new nlk(this, 0);
    }

    public final synchronized void e(Throwable th) {
        u(nkf.j.f("Could not evaluate SecurityPolicy").e(th), true);
    }

    public final synchronized void f(IBinder iBinder, nkf nkfVar) {
        if (A(2)) {
            if (!nkfVar.h()) {
                u(nkfVar, true);
            } else if (!y(nmm.b(iBinder, this.o))) {
                u(nkf.k.f("Failed to observe outgoing binder"), true);
            } else if (!x()) {
                z(3);
                nts ntsVar = this.q;
                nfs nfsVar = this.k;
                ntsVar.e();
                this.k = nfsVar;
                this.q.b();
                ScheduledFuture scheduledFuture = this.d;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    this.d = null;
                }
            }
        }
    }

    @Override // defpackage.nlp
    protected final void g(Parcel parcel) {
        parcel.readInt();
        this.s.o();
    }

    @Override // defpackage.nlp
    protected final void h(Parcel parcel) {
        njt njtVar;
        man M;
        final int callingUid = Binder.getCallingUid();
        nfq nfqVar = new nfq(this.k);
        nfqVar.b(f, Integer.valueOf(callingUid));
        nfr nfrVar = nra.a;
        if (callingUid == Process.myUid()) {
            njtVar = njt.PRIVACY_AND_INTEGRITY;
        } else {
            njtVar = njt.INTEGRITY;
        }
        nfqVar.b(nfrVar, njtVar);
        this.k = nfqVar.a();
        if (A(2)) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readInt != 1) {
                u(nkf.k.f("Wire format version mismatch"), true);
            } else if (readStrongBinder == null) {
                u(nkf.k.f("Malformed SETUP_TRANSPORT data"), true);
            } else {
                nkz nkzVar = this.a;
                if (nkzVar instanceof nkp) {
                    M = ((nkp) nkzVar).b();
                } else {
                    M = mgb.M(new Callable() { // from class: nll
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return nln.this.a.a(callingUid);
                        }
                    }, this.o);
                }
                mgb.Q(M, new nlm(this, readStrongBinder), this.o);
            }
        }
    }

    @Override // defpackage.nlp
    public final void i(nkf nkfVar) {
        this.q.c(nkfVar);
    }

    @Override // defpackage.nlp
    public final void j() {
        if (this.p.getAndSet(0) > 0) {
            this.q.a(false);
        }
        ScheduledFuture scheduledFuture = this.d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.d = null;
        }
        ((nmy) this.b).c(nkf.c);
        this.q.d();
    }

    public final synchronized void k(IBinder iBinder) {
        s(nmm.b(iBinder, this.o));
    }

    public final synchronized void l() {
        if (A(2)) {
            this.d = null;
            long j = this.c;
            nkf nkfVar = nkf.e;
            u(nkfVar.f("Connect timeout " + j + "ms lapsed"), true);
        }
    }

    public final synchronized void m(nkf nkfVar) {
        u(nkfVar, true);
    }

    @Override // defpackage.nlp
    public final void n() {
        super.n();
        this.n.b(this.o);
    }

    @Override // defpackage.ntt
    public final synchronized void o(nkf nkfVar) {
        a.x(nkfVar, "reason");
        u(nkfVar, false);
    }

    @Override // defpackage.ntt
    public final synchronized void p(nkf nkfVar) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.nlp
    public final void q(nmc nmcVar) {
        if (nmcVar.e() && this.p.decrementAndGet() == 0) {
            this.q.a(false);
        }
        super.q(nmcVar);
    }
}
