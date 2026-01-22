package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nxa  reason: default package */
/* loaded from: classes.dex */
public final class nxa extends nju implements nhn {
    public static final Logger b = Logger.getLogger(nxa.class.getName());
    public static final nxg c = new nws();
    public Executor d;
    public final nhf e;
    public final nhf f;
    public final List g;
    public final long h;
    public nkf i;
    public boolean j;
    public boolean l;
    public final ngt n;
    public final ngx o;
    public final nhl p;
    public final noq q;
    public final nxl[] r;
    public final ogl s;
    private final nho t;
    private final nud u;
    private boolean v;
    private boolean w;
    private boolean x;
    private final nrs y;
    public final Object k = new Object();
    public final Set m = new HashSet();

    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Map, java.lang.Object] */
    public nxa(nxd nxdVar, nrs nrsVar, ngt ngtVar) {
        nud nudVar = nxdVar.i;
        a.x(nudVar, "executorPool");
        this.u = nudVar;
        nzl nzlVar = nxdVar.r;
        HashMap hashMap = new HashMap();
        for (par parVar : ((HashMap) nzlVar.a).values()) {
            for (par parVar2 : parVar.a.values()) {
                hashMap.put(((njc) parVar2.b).b, parVar2);
            }
        }
        DesugarCollections.unmodifiableList(new ArrayList(((HashMap) nzlVar.a).values()));
        this.e = new nrr(DesugarCollections.unmodifiableMap(hashMap));
        nhf nhfVar = nxdVar.h;
        a.x(nhfVar, "fallbackRegistry");
        this.f = nhfVar;
        this.y = nrsVar;
        this.t = nho.b("Server", String.valueOf(f()));
        a.x(ngtVar, "rootContext");
        this.n = new ngt(ngtVar.f, ngtVar.g + 1);
        this.o = nxdVar.j;
        this.g = DesugarCollections.unmodifiableList(new ArrayList(nxdVar.d));
        List list = nxdVar.e;
        this.r = (nxl[]) list.toArray(new nxl[list.size()]);
        this.h = nxdVar.l;
        nhl nhlVar = nxdVar.q;
        this.p = nhlVar;
        this.q = new noq(nxv.a);
        ogl oglVar = nxdVar.s;
        a.x(oglVar, "ticker");
        this.s = oglVar;
        nhk nhkVar = (nhk) nhlVar.g.put(Long.valueOf(nhl.a(this)), new nhk());
        nhl.b(nhlVar.c, this);
    }

    private final List f() {
        List unmodifiableList;
        synchronized (this.k) {
            unmodifiableList = DesugarCollections.unmodifiableList(this.y.b());
        }
        return unmodifiableList;
    }

    @Override // defpackage.nju
    public final List a() {
        List f;
        synchronized (this.k) {
            hgz.an(this.v, "Not started");
            hgz.an(!this.x, "Already terminated");
            f = f();
        }
        return f;
    }

    public final void b() {
        synchronized (this.k) {
            if (this.w && this.m.isEmpty() && this.l) {
                if (!this.x) {
                    this.x = true;
                    nhl nhlVar = this.p;
                    nhl.c(nhlVar.c, this);
                    nhk nhkVar = (nhk) nhlVar.g.remove(Long.valueOf(nhl.a(this)));
                    Executor executor = this.d;
                    if (executor != null) {
                        this.u.b(executor);
                        this.d = null;
                    }
                    this.k.notifyAll();
                } else {
                    throw new AssertionError("Server already terminated");
                }
            }
        }
    }

    @Override // defpackage.nht
    public final nho c() {
        return this.t;
    }

    public final void d() {
        synchronized (this.k) {
            if (!this.w) {
                this.w = true;
                boolean z = this.v;
                if (!z) {
                    this.l = true;
                    b();
                }
                if (z) {
                    this.y.d();
                }
            }
        }
        nkf f = nkf.k.f("Server shutdownNow invoked");
        synchronized (this.k) {
            if (this.i != null) {
                return;
            }
            this.i = f;
            ArrayList arrayList = new ArrayList(this.m);
            boolean z2 = this.j;
            if (z2) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((nxh) arrayList.get(i)).p(f);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final void e() {
        synchronized (this.k) {
            hgz.an(!this.v, "Already started");
            hgz.an(!this.w, "Shutting down");
            this.y.e(new nwt(this));
            ?? a = this.u.a();
            a.x(a, "executor");
            this.d = a;
            this.v = true;
        }
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.f("logId", this.t.a);
        aA.b("transportServer", this.y);
        return aA.toString();
    }
}
