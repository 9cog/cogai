package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lap  reason: default package */
/* loaded from: classes.dex */
public final class lap {
    static final lab a = new laf(new hgz());
    static final lai b;
    lbw g;
    lbw h;
    kyz k;
    kyz l;
    lcr m;
    lai n;
    lao p;
    boolean c = true;
    int d = -1;
    long e = -1;
    long f = -1;
    long i = -1;
    long j = -1;
    final lab o = a;

    static {
        new lar();
        b = new lal();
    }

    private final void j() {
        boolean z = true;
        if (this.p == null) {
            if (this.f != -1) {
                z = false;
            }
            hgz.an(z, "maximumWeight requires weigher");
        } else if (this.c) {
            if (this.f == -1) {
                z = false;
            }
            hgz.an(z, "weigher requires maximumWeight");
        } else if (this.f == -1) {
            lam.a.logp(Level.WARNING, "com.google.common.cache.CacheBuilder", "checkWeightWithWeigher", "ignoring weigher specified without maximumWeight");
        }
    }

    public final lak a() {
        j();
        hgz.an(true, "refreshAfterWrite requires a LoadingCache");
        return new lbq(new lco(this, null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final lbw b() {
        return (lbw) hgz.aB(this.g, lbw.STRONG);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final lbw c() {
        return (lbw) hgz.aB(this.h, lbw.STRONG);
    }

    public final void d(int i) {
        boolean z;
        int i2 = this.d;
        boolean z2 = true;
        if (i2 == -1) {
            z = true;
        } else {
            z = false;
        }
        hgz.ao(z, "concurrency level was already set to %s", i2);
        if (i <= 0) {
            z2 = false;
        }
        hgz.aa(z2);
        this.d = i;
    }

    public final void e(long j, TimeUnit timeUnit) {
        boolean z;
        long j2 = this.j;
        if (j2 == -1) {
            z = true;
        } else {
            z = false;
        }
        hgz.ap(z, "expireAfterAccess was already set to %s ns", j2);
        hgz.ar(true, j, timeUnit);
        this.j = timeUnit.toNanos(j);
    }

    public final void f(long j, TimeUnit timeUnit) {
        boolean z;
        long j2 = this.i;
        boolean z2 = true;
        if (j2 == -1) {
            z = true;
        } else {
            z = false;
        }
        hgz.ap(z, "expireAfterWrite was already set to %s ns", j2);
        if (j < 0) {
            z2 = false;
        }
        hgz.ar(z2, j, timeUnit);
        this.i = timeUnit.toNanos(j);
    }

    public final void g(long j) {
        boolean z;
        boolean z2;
        long j2 = this.e;
        boolean z3 = false;
        if (j2 == -1) {
            z = true;
        } else {
            z = false;
        }
        hgz.ap(z, "maximum size was already set to %s", j2);
        long j3 = this.f;
        if (j3 == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        hgz.ap(z2, "maximum weight was already set to %s", j3);
        if (this.p == null) {
            z3 = true;
        }
        hgz.an(z3, "maximum size can not be combined with weigher");
        hgz.ab(true, "maximum size must not be negative");
        this.e = j;
    }

    public final void h(lcr lcrVar) {
        boolean z;
        if (this.m == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.am(z);
        hgz.at(lcrVar);
        this.m = lcrVar;
    }

    public final las i(pac pacVar) {
        j();
        return new lbp(this, pacVar);
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        int i = this.d;
        if (i != -1) {
            aA.e("concurrencyLevel", i);
        }
        long j = this.e;
        if (j != -1) {
            aA.f("maximumSize", j);
        }
        long j2 = this.f;
        if (j2 != -1) {
            aA.f("maximumWeight", j2);
        }
        long j3 = this.i;
        if (j3 != -1) {
            aA.b("expireAfterWrite", j3 + "ns");
        }
        long j4 = this.j;
        if (j4 != -1) {
            aA.b("expireAfterAccess", j4 + "ns");
        }
        lbw lbwVar = this.g;
        if (lbwVar != null) {
            aA.b("keyStrength", knj.s(lbwVar.toString()));
        }
        lbw lbwVar2 = this.h;
        if (lbwVar2 != null) {
            aA.b("valueStrength", knj.s(lbwVar2.toString()));
        }
        if (this.k != null) {
            aA.a("keyEquivalence");
        }
        if (this.l != null) {
            aA.a("valueEquivalence");
        }
        if (this.m != null) {
            aA.a("removalListener");
        }
        return aA.toString();
    }
}
