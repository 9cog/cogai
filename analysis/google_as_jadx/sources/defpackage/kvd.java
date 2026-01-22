package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: kvd  reason: default package */
/* loaded from: classes.dex */
public final class kvd {
    public final kva a;
    public final mbc d;
    public final AtomicLong b = new AtomicLong(b(Integer.MIN_VALUE, Integer.MIN_VALUE));
    public final AtomicReference c = new AtomicReference(null);
    private final AtomicReference e = new AtomicReference(null);
    private final Executor f = new mbb(lzj.a);

    public kvd(lzb lzbVar, Executor executor) {
        mbc mbcVar = new mbc();
        this.d = mbcVar;
        kva kvaVar = new kva(lzbVar, executor);
        this.a = kvaVar;
        mbcVar.c(kvaVar, lzj.a);
    }

    public static int a(long j) {
        return (int) (j >>> 32);
    }

    public static long b(int i, int i2) {
        return (i2 & 4294967295L) | (i << 32);
    }

    public final man c() {
        long j;
        final int a;
        man h;
        if (!this.d.isDone()) {
            do {
                j = this.b.get();
                a = a(j);
            } while (!this.b.compareAndSet(j, b(a, ((int) j) + 1)));
            final mbc mbcVar = new mbc();
            man manVar = (man) this.e.getAndSet(mbcVar);
            if (manVar == null) {
                h = mgb.N(kwy.b(new lzb() { // from class: kux
                    @Override // defpackage.lzb
                    public final man a() {
                        return kvd.this.d(a);
                    }
                }), lzj.a);
            } else {
                h = lxz.h(manVar, Throwable.class, kwy.c(new lzc() { // from class: kuy
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        Throwable th = (Throwable) obj;
                        return kvd.this.d(a);
                    }
                }), this.f);
            }
            mbcVar.p(h);
            final kvb kvbVar = new kvb(this, a);
            mbcVar.c(new Runnable() { // from class: kuz
                @Override // java.lang.Runnable
                public final void run() {
                    kvb kvbVar2 = kvbVar;
                    mbc mbcVar2 = mbcVar;
                    try {
                        Object P = mgb.P(mbcVar2);
                        kvd kvdVar = kvd.this;
                        kvdVar.d.d(P);
                        kvbVar2.p(kvdVar.d);
                    } catch (Throwable unused) {
                        kvbVar2.p(mbcVar2);
                    }
                }
            }, lzj.a);
            return kvbVar;
        }
        return this.d;
    }

    public final man d(int i) {
        kvc kvcVar;
        if (a(this.b.get()) > i) {
            return mgb.G();
        }
        kvc kvcVar2 = new kvc(i);
        do {
            kvcVar = (kvc) this.c.get();
            if (kvcVar != null && kvcVar.a > i) {
                return mgb.G();
            }
        } while (!a.s(this.c, kvcVar, kvcVar2));
        if (a(this.b.get()) > i) {
            kvcVar2.cancel(true);
            a.s(this.c, kvcVar2, null);
            return kvcVar2;
        }
        kva kvaVar = this.a;
        lzb lzbVar = kvaVar.a;
        Executor executor = kvaVar.b;
        if (lzbVar != null && executor != null) {
            kvcVar2.p(mgb.N(kwy.b(lzbVar), executor));
        } else {
            kvcVar2.p(this.d);
        }
        return kvcVar2;
    }
}
