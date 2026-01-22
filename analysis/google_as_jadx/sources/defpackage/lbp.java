package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* compiled from: PG */
/* renamed from: lbp  reason: default package */
/* loaded from: classes.dex */
public final class lbp extends lbq implements las {
    private static final long serialVersionUID = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lbp(lap lapVar, pac pacVar) {
        super(new lco(lapVar, pacVar));
        hgz.at(pacVar);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use LoadingSerializationProxy");
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        return c(obj);
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.las
    public final Object b(Object obj) {
        lbo lboVar;
        lcd lcdVar;
        boolean z;
        Object g;
        lcp b;
        hgz.at(obj);
        lco lcoVar = this.a;
        int a = lcoVar.a(obj);
        lbu b2 = lcoVar.b(a);
        hgz.at(obj);
        pac pacVar = lcoVar.w;
        hgz.at(pacVar);
        try {
            try {
                try {
                    if (b2.b != 0 && (b = b2.b(obj, a)) != null) {
                        long a2 = b2.a.q.a();
                        g = b2.h(b, a2);
                        if (g != null) {
                            b2.r(b, a2);
                            hgz hgzVar = b2.n;
                        } else {
                            lcd d = b.d();
                            if (d.g()) {
                                g = b2.j(b, obj, d);
                            }
                        }
                        return g;
                    }
                    long a3 = b2.a.q.a();
                    b2.t(a3);
                    int i = b2.b - 1;
                    AtomicReferenceArray atomicReferenceArray = b2.f;
                    int length = (atomicReferenceArray.length() - 1) & a;
                    lcp lcpVar = (lcp) atomicReferenceArray.get(length);
                    lcp lcpVar2 = lcpVar;
                    while (true) {
                        lboVar = null;
                        if (lcpVar2 != null) {
                            Object j = lcpVar2.j();
                            if (lcpVar2.a() == a && j != null && b2.a.h.d(obj, j)) {
                                lcdVar = lcpVar2.d();
                                if (lcdVar.g()) {
                                    z = false;
                                } else {
                                    Object obj2 = lcdVar.get();
                                    if (obj2 == null) {
                                        b2.y(j, null, lcdVar.a(), lcq.COLLECTED);
                                    } else if (b2.a.k(lcpVar2, a3)) {
                                        b2.y(j, obj2, lcdVar.a(), lcq.EXPIRED);
                                    } else {
                                        b2.q(lcpVar2, a3);
                                        hgz hgzVar2 = b2.n;
                                        g = obj2;
                                    }
                                    b2.l.remove(lcpVar2);
                                    b2.m.remove(lcpVar2);
                                    b2.b = i;
                                }
                            } else {
                                lcpVar2 = lcpVar2.e();
                            }
                        } else {
                            lcdVar = null;
                            break;
                        }
                    }
                    z = true;
                    if (z) {
                        lboVar = new lbo();
                        if (lcpVar2 == null) {
                            lcpVar2 = b2.d(obj, a, lcpVar);
                            lcpVar2.p(lboVar);
                            atomicReferenceArray.set(length, lcpVar2);
                        } else {
                            lcpVar2.p(lboVar);
                        }
                    }
                    if (z) {
                        try {
                            synchronized (lcpVar2) {
                                g = b2.g(obj, a, lboVar, lboVar.k(obj, pacVar));
                            }
                            hgz hgzVar3 = b2.n;
                        } catch (Throwable th) {
                            hgz hgzVar4 = b2.n;
                            throw th;
                        }
                    } else {
                        g = b2.j(lcpVar2, obj, lcdVar);
                    }
                    return g;
                } finally {
                    b2.unlock();
                    b2.u();
                }
                b2.lock();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (!(cause instanceof Error)) {
                    if (cause instanceof RuntimeException) {
                        throw new mbk(cause);
                    }
                    throw e;
                }
                throw new lzl((Error) cause);
            }
        } finally {
            b2.p();
        }
    }

    public final Object c(Object obj) {
        try {
            return b(obj);
        } catch (ExecutionException e) {
            throw new mbk(e.getCause());
        }
    }

    @Override // defpackage.lbq
    Object writeReplace() {
        return new lbm(this.a);
    }
}
