package defpackage;

import j$.util.concurrent.ConcurrentLinkedQueue;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lbu  reason: default package */
/* loaded from: classes.dex */
public final class lbu extends ReentrantLock {
    public final lco a;
    volatile int b;
    long c;
    public int d;
    int e;
    public volatile AtomicReferenceArray f;
    final long g;
    final ReferenceQueue h;
    final ReferenceQueue i;
    final Queue j;
    final AtomicInteger k = new AtomicInteger();
    final Queue l;
    final Queue m;
    final hgz n;

    public lbu(lco lcoVar, int i, long j, hgz hgzVar) {
        ReferenceQueue referenceQueue;
        Queue queue;
        Queue queue2;
        Queue queue3;
        this.a = lcoVar;
        this.g = j;
        this.n = hgzVar;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(i);
        this.e = (atomicReferenceArray.length() * 3) / 4;
        if (!lcoVar.g()) {
            int i2 = this.e;
            if (i2 == j) {
                this.e = i2 + 1;
            }
        }
        this.f = atomicReferenceArray;
        if (lcoVar.n()) {
            referenceQueue = new ReferenceQueue();
        } else {
            referenceQueue = null;
        }
        this.h = referenceQueue;
        this.i = lcoVar.o() ? new ReferenceQueue() : null;
        if (lcoVar.m()) {
            queue = new ConcurrentLinkedQueue();
        } else {
            queue = lco.c;
        }
        this.j = queue;
        if (lcoVar.j()) {
            queue2 = new lcm();
        } else {
            queue2 = lco.c;
        }
        this.l = queue2;
        if (lcoVar.m()) {
            queue3 = new laz();
        } else {
            queue3 = lco.c;
        }
        this.m = queue3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void A(lcp lcpVar, Object obj, long j) {
        lcd lcaVar;
        lco lcoVar = this.a;
        lcd d = lcpVar.d();
        lao laoVar = lcoVar.v;
        hgz.an(true, "Weights must be non-negative");
        int ordinal = this.a.k.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    lcaVar = new lci(this.i, obj, lcpVar);
                } else {
                    throw null;
                }
            } else {
                lcaVar = new lbv(this.i, obj, lcpVar);
            }
        } else {
            lcaVar = new lca(obj);
        }
        lcpVar.p(lcaVar);
        k();
        this.c++;
        if (this.a.i()) {
            lcpVar.k(j);
        }
        if (this.a.l()) {
            lcpVar.q(j);
        }
        this.m.add(lcpVar);
        this.l.add(lcpVar);
        d.e(obj);
    }

    final lcp a(lcp lcpVar, lcp lcpVar2) {
        Object j = lcpVar.j();
        if (j != null) {
            lcd d = lcpVar.d();
            Object obj = d.get();
            if (obj == null && d.f()) {
                return null;
            }
            lcp a = this.a.r.a(this, lcpVar, lcpVar2, j);
            a.p(d.b(this.i, obj, a));
            return a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final lcp b(Object obj, int i) {
        AtomicReferenceArray atomicReferenceArray = this.f;
        for (lcp lcpVar = (lcp) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & i); lcpVar != null; lcpVar = lcpVar.e()) {
            if (lcpVar.a() == i) {
                Object j = lcpVar.j();
                if (j == null) {
                    v();
                } else if (this.a.h.d(obj, j)) {
                    return lcpVar;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final lcp c(Object obj, int i, long j) {
        lcp b = b(obj, i);
        if (b == null) {
            return null;
        }
        if (this.a.k(b, j)) {
            w(j);
            return null;
        }
        return b;
    }

    public final lcp d(Object obj, int i, lcp lcpVar) {
        lbg lbgVar = this.a.r;
        hgz.at(obj);
        return lbgVar.b(this, obj, i, lcpVar);
    }

    final lcp e(lcp lcpVar, lcp lcpVar2) {
        int i = this.b;
        lcp e = lcpVar2.e();
        while (lcpVar != lcpVar2) {
            lcp a = a(lcpVar, e);
            if (a != null) {
                e = a;
            } else {
                s(lcpVar);
                i--;
            }
            lcpVar = lcpVar.e();
        }
        this.b = i;
        return e;
    }

    public final Object f(Object obj, int i) {
        long a;
        lcp c;
        try {
            Object obj2 = null;
            if (this.b != 0 && (c = c(obj, i, (a = this.a.q.a()))) != null) {
                Object obj3 = c.d().get();
                if (obj3 != null) {
                    r(c, a);
                    c.j();
                    pac pacVar = this.a.w;
                    obj2 = obj3;
                } else {
                    v();
                }
            }
            return obj2;
        } finally {
            p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object g(Object obj, int i, lbo lboVar, man manVar) {
        Object i2;
        lcq lcqVar;
        Object obj2 = null;
        try {
            i2 = a.i(manVar);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (i2 != null) {
                lboVar.j();
                lock();
                long a = this.a.q.a();
                t(a);
                int i3 = this.b + 1;
                if (i3 > this.e) {
                    n();
                    i3 = this.b + 1;
                }
                AtomicReferenceArray atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & i;
                lcp lcpVar = (lcp) atomicReferenceArray.get(length);
                lcp lcpVar2 = lcpVar;
                while (true) {
                    if (lcpVar2 != null) {
                        Object j = lcpVar2.j();
                        if (lcpVar2.a() == i && j != null && this.a.h.d(obj, j)) {
                            lcd d = lcpVar2.d();
                            Object obj3 = d.get();
                            if (lboVar != d) {
                                if (obj3 != null || d == lco.b) {
                                    y(obj, i2, 0, lcq.REPLACED);
                                    unlock();
                                }
                            } else {
                                obj2 = obj3;
                            }
                            this.d++;
                            if (lboVar.f()) {
                                if (obj2 == null) {
                                    lcqVar = lcq.COLLECTED;
                                } else {
                                    lcqVar = lcq.REPLACED;
                                }
                                y(obj, obj2, lboVar.a(), lcqVar);
                                i3--;
                            }
                            A(lcpVar2, i2, a);
                            this.b = i3;
                            m(lcpVar2);
                            unlock();
                        } else {
                            lcpVar2 = lcpVar2.e();
                        }
                    } else {
                        this.d++;
                        lcp d2 = d(obj, i, lcpVar);
                        A(d2, i2, a);
                        atomicReferenceArray.set(length, d2);
                        this.b = i3;
                        m(d2);
                        unlock();
                        break;
                    }
                }
                u();
                return i2;
            }
            throw new laq(bfn.e(obj, "CacheLoader returned null for key ", "."));
        } catch (Throwable th2) {
            obj2 = i2;
            th = th2;
            if (obj2 == null) {
                lboVar.j();
                lock();
                try {
                    AtomicReferenceArray atomicReferenceArray2 = this.f;
                    int length2 = (atomicReferenceArray2.length() - 1) & i;
                    lcp lcpVar3 = (lcp) atomicReferenceArray2.get(length2);
                    lcp lcpVar4 = lcpVar3;
                    while (true) {
                        if (lcpVar4 == null) {
                            break;
                        }
                        Object j2 = lcpVar4.j();
                        if (lcpVar4.a() == i && j2 != null && this.a.h.d(obj, j2)) {
                            if (lcpVar4.d() == lboVar) {
                                if (lboVar.f()) {
                                    lcpVar4.p(lboVar.a);
                                } else {
                                    atomicReferenceArray2.set(length2, e(lcpVar3, lcpVar4));
                                }
                            }
                        } else {
                            lcpVar4 = lcpVar4.e();
                        }
                    }
                } finally {
                    unlock();
                    u();
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object h(lcp lcpVar, long j) {
        if (lcpVar.j() == null) {
            v();
            return null;
        }
        Object obj = lcpVar.d().get();
        if (obj == null) {
            v();
            return null;
        } else if (this.a.k(lcpVar, j)) {
            w(j);
            return null;
        } else {
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object i(Object obj, int i, Object obj2, boolean z) {
        Object obj3;
        int i2;
        lock();
        try {
            long a = this.a.q.a();
            t(a);
            if (this.b + 1 > this.e) {
                n();
            }
            AtomicReferenceArray atomicReferenceArray = this.f;
            int length = (atomicReferenceArray.length() - 1) & i;
            lcp lcpVar = (lcp) atomicReferenceArray.get(length);
            lcp lcpVar2 = lcpVar;
            while (true) {
                obj3 = null;
                if (lcpVar2 != null) {
                    Object j = lcpVar2.j();
                    if (lcpVar2.a() == i && j != null && this.a.h.d(obj, j)) {
                        lcd d = lcpVar2.d();
                        Object obj4 = d.get();
                        if (obj4 == null) {
                            this.d++;
                            if (d.f()) {
                                y(obj, null, d.a(), lcq.COLLECTED);
                                A(lcpVar2, obj2, a);
                                i2 = this.b;
                            } else {
                                A(lcpVar2, obj2, a);
                                i2 = this.b + 1;
                            }
                            this.b = i2;
                            m(lcpVar2);
                        } else {
                            if (z) {
                                q(lcpVar2, a);
                            } else {
                                this.d++;
                                y(obj, obj4, d.a(), lcq.REPLACED);
                                A(lcpVar2, obj2, a);
                                m(lcpVar2);
                            }
                            obj3 = obj4;
                        }
                    } else {
                        lcpVar2 = lcpVar2.e();
                    }
                } else {
                    this.d++;
                    lcp d2 = d(obj, i, lcpVar);
                    A(d2, obj2, a);
                    atomicReferenceArray.set(length, d2);
                    this.b++;
                    m(d2);
                    break;
                }
            }
            return obj3;
        } finally {
            unlock();
            u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object j(lcp lcpVar, Object obj, lcd lcdVar) {
        if (lcdVar.g()) {
            hgz.aq(!Thread.holdsLock(lcpVar), "Recursive load of: %s", obj);
            Object d = lcdVar.d();
            if (d != null) {
                r(lcpVar, this.a.q.a());
                return d;
            }
            throw new laq(bfn.e(obj, "CacheLoader returned null for key ", "."));
        }
        throw new AssertionError();
    }

    final void k() {
        while (true) {
            lcp lcpVar = (lcp) this.j.poll();
            if (lcpVar != null) {
                if (this.m.contains(lcpVar)) {
                    this.m.add(lcpVar);
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f3, code lost:
        if (r3.isHeldByCurrentThread() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00fd, code lost:
        if (r3.isHeldByCurrentThread() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010c, code lost:
        if (r3.isHeldByCurrentThread() == false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void l() {
        int i = 0;
        if (this.a.n()) {
            int i2 = 0;
            do {
                Reference poll = this.h.poll();
                if (poll == null) {
                    break;
                }
                lco lcoVar = this.a;
                lcp lcpVar = (lcp) poll;
                int a = lcpVar.a();
                lbu b = lcoVar.b(a);
                b.lock();
                try {
                    int i3 = b.b;
                    AtomicReferenceArray atomicReferenceArray = b.f;
                    int length = a & (atomicReferenceArray.length() - 1);
                    lcp lcpVar2 = (lcp) atomicReferenceArray.get(length);
                    lcp lcpVar3 = lcpVar2;
                    while (true) {
                        if (lcpVar3 == null) {
                            break;
                        } else if (lcpVar3 == lcpVar) {
                            b.d++;
                            atomicReferenceArray.set(length, b.z(lcpVar2, lcpVar3, lcpVar3.j(), lcpVar3.d().get(), lcpVar3.d(), lcq.COLLECTED));
                            b.b--;
                            break;
                        } else {
                            lcpVar3 = lcpVar3.e();
                        }
                    }
                    b.unlock();
                    b.u();
                    i2++;
                } catch (Throwable th) {
                    b.unlock();
                    b.u();
                    throw th;
                }
            } while (i2 != 16);
        }
        if (this.a.o()) {
            do {
                Reference poll2 = this.i.poll();
                if (poll2 != null) {
                    lco lcoVar2 = this.a;
                    lcd lcdVar = (lcd) poll2;
                    lcp c = lcdVar.c();
                    int a2 = c.a();
                    lbu b2 = lcoVar2.b(a2);
                    Object j = c.j();
                    b2.lock();
                    try {
                        int i4 = b2.b;
                        AtomicReferenceArray atomicReferenceArray2 = b2.f;
                        int length2 = a2 & (atomicReferenceArray2.length() - 1);
                        lcp lcpVar4 = (lcp) atomicReferenceArray2.get(length2);
                        lcp lcpVar5 = lcpVar4;
                        while (true) {
                            if (lcpVar5 != null) {
                                Object j2 = lcpVar5.j();
                                if (lcpVar5.a() == a2 && j2 != null && b2.a.h.d(j, j2)) {
                                    if (lcpVar5.d() == lcdVar) {
                                        b2.d++;
                                        atomicReferenceArray2.set(length2, b2.z(lcpVar4, lcpVar5, j2, lcdVar.get(), lcdVar, lcq.COLLECTED));
                                        b2.b--;
                                        b2.unlock();
                                    } else {
                                        b2.unlock();
                                    }
                                } else {
                                    lcpVar5 = lcpVar5.e();
                                }
                            } else {
                                b2.unlock();
                            }
                        }
                        b2.u();
                        i++;
                    } catch (Throwable th2) {
                        b2.unlock();
                        if (!b2.isHeldByCurrentThread()) {
                            b2.u();
                        }
                        throw th2;
                    }
                } else {
                    return;
                }
            } while (i != 16);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
        if (x(r0, r0.a(), defpackage.lcq.SIZE) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
        throw new java.lang.AssertionError();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(lcp lcpVar) {
        if (this.a.h()) {
            k();
            if (lcpVar.d().a() <= this.g || x(lcpVar, lcpVar.a(), lcq.SIZE)) {
                while (this.c > this.g) {
                    for (lcp lcpVar2 : this.m) {
                        if (lcpVar2.d().a() > 0) {
                            break;
                        }
                    }
                    throw new AssertionError();
                }
                return;
            }
            throw new AssertionError();
        }
    }

    final void n() {
        int i;
        AtomicReferenceArray atomicReferenceArray = this.f;
        int length = atomicReferenceArray.length();
        if (length >= 1073741824) {
            return;
        }
        int i2 = this.b;
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length + length);
        this.e = (atomicReferenceArray2.length() * 3) / 4;
        int length2 = atomicReferenceArray2.length() - 1;
        for (int i3 = 0; i3 < length; i3++) {
            lcp lcpVar = (lcp) atomicReferenceArray.get(i3);
            if (lcpVar != null) {
                lcp e = lcpVar.e();
                int a = lcpVar.a() & length2;
                if (e == null) {
                    atomicReferenceArray2.set(a, lcpVar);
                } else {
                    lcp lcpVar2 = lcpVar;
                    while (e != null) {
                        int a2 = e.a() & length2;
                        if (a2 != a) {
                            i = a2;
                        } else {
                            i = a;
                        }
                        if (a2 != a) {
                            lcpVar2 = e;
                        }
                        e = e.e();
                        a = i;
                    }
                    atomicReferenceArray2.set(a, lcpVar2);
                    while (lcpVar != lcpVar2) {
                        int a3 = lcpVar.a() & length2;
                        lcp a4 = a(lcpVar, (lcp) atomicReferenceArray2.get(a3));
                        if (a4 != null) {
                            atomicReferenceArray2.set(a3, a4);
                        } else {
                            s(lcpVar);
                            i2--;
                        }
                        lcpVar = lcpVar.e();
                    }
                }
            }
        }
        this.f = atomicReferenceArray2;
        this.b = i2;
    }

    final void o(long j) {
        lcp lcpVar;
        lcp lcpVar2;
        k();
        do {
            lcpVar = (lcp) this.l.peek();
            if (lcpVar == null || !this.a.k(lcpVar, j)) {
                do {
                    lcpVar2 = (lcp) this.m.peek();
                    if (lcpVar2 == null || !this.a.k(lcpVar2, j)) {
                        return;
                    }
                } while (x(lcpVar2, lcpVar2.a(), lcq.EXPIRED));
                throw new AssertionError();
            }
        } while (x(lcpVar, lcpVar.a(), lcq.EXPIRED));
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void p() {
        if ((this.k.incrementAndGet() & 63) == 0) {
            t(this.a.q.a());
            u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void q(lcp lcpVar, long j) {
        if (this.a.i()) {
            lcpVar.k(j);
        }
        this.m.add(lcpVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void r(lcp lcpVar, long j) {
        if (this.a.i()) {
            lcpVar.k(j);
        }
        this.j.add(lcpVar);
    }

    final void s(lcp lcpVar) {
        Object j = lcpVar.j();
        lcpVar.a();
        y(j, lcpVar.d().get(), lcpVar.d().a(), lcq.COLLECTED);
        this.l.remove(lcpVar);
        this.m.remove(lcpVar);
    }

    public final void t(long j) {
        if (tryLock()) {
            try {
                l();
                o(j);
                this.k.set(0);
            } finally {
                unlock();
            }
        }
    }

    public final void u() {
        if (!isHeldByCurrentThread()) {
            lco lcoVar = this.a;
            while (true) {
                lcs lcsVar = (lcs) lcoVar.o.poll();
                if (lcsVar != null) {
                    try {
                        lcoVar.p.a(lcsVar);
                    } catch (Throwable th) {
                        lco.a.logp(Level.WARNING, "com.google.common.cache.LocalCache", "processPendingNotifications", "Exception thrown by removal listener", th);
                    }
                } else {
                    return;
                }
            }
        }
    }

    final void v() {
        if (tryLock()) {
            try {
                l();
            } finally {
                unlock();
            }
        }
    }

    final void w(long j) {
        if (tryLock()) {
            try {
                o(j);
            } finally {
                unlock();
            }
        }
    }

    final boolean x(lcp lcpVar, int i, lcq lcqVar) {
        AtomicReferenceArray atomicReferenceArray = this.f;
        int length = i & (atomicReferenceArray.length() - 1);
        lcp lcpVar2 = (lcp) atomicReferenceArray.get(length);
        for (lcp lcpVar3 = lcpVar2; lcpVar3 != null; lcpVar3 = lcpVar3.e()) {
            if (lcpVar3 == lcpVar) {
                this.d++;
                atomicReferenceArray.set(length, z(lcpVar2, lcpVar3, lcpVar3.j(), lcpVar3.d().get(), lcpVar3.d(), lcqVar));
                this.b--;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void y(Object obj, Object obj2, int i, lcq lcqVar) {
        this.c -= i;
        int ordinal = lcqVar.ordinal();
        if (ordinal != 0 && ordinal != 1 && ordinal != 2 && ordinal != 3 && ordinal != 4) {
            throw null;
        }
        if (this.a.o != lco.c) {
            this.a.o.offer(new lcs(obj, obj2, lcqVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final lcp z(lcp lcpVar, lcp lcpVar2, Object obj, Object obj2, lcd lcdVar, lcq lcqVar) {
        y(obj, obj2, lcdVar.a(), lcqVar);
        this.l.remove(lcpVar2);
        this.m.remove(lcpVar2);
        if (lcdVar.g()) {
            lcdVar.e(null);
            return lcpVar;
        }
        return e(lcpVar, lcpVar2);
    }
}
