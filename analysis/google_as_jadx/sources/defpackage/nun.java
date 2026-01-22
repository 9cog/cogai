package defpackage;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nun  reason: default package */
/* loaded from: classes.dex */
public final class nun extends nii {
    public static final Logger f = Logger.getLogger(nun.class.getName());
    public final nia g;
    public final Map h = new HashMap();
    public final nui i;
    public int j;
    public boolean k;
    public ngi l;
    public ngi m;
    public boolean n;
    public nqr o;
    public par p;
    public par q;
    private final boolean r;
    private final boolean s;

    public nun(nia niaVar) {
        int i = lgq.d;
        this.i = new nui(lmc.a);
        boolean z = false;
        this.j = 0;
        this.k = true;
        this.p = null;
        ngi ngiVar = ngi.IDLE;
        this.l = ngiVar;
        this.m = ngiVar;
        if (!j()) {
            int i2 = nuu.b;
            if (nrh.i("GRPC_PF_USE_HAPPY_EYEBALLS")) {
                z = true;
            }
        }
        this.r = z;
        this.n = true;
        this.q = null;
        this.s = j();
        this.g = niaVar;
    }

    static boolean j() {
        return nrh.i("GRPC_SERIALIZE_RETRIES");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
        if (r3.size() == 1) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SocketAddress k(nif nifVar) {
        boolean z;
        noc nocVar = (noc) nifVar;
        nocVar.i.m.c();
        hgz.an(nocVar.g, "not started");
        List list = nocVar.e;
        if (list != null) {
            z = true;
        }
        z = false;
        hgz.aq(z, "%s does not have exactly one group", list);
        return (SocketAddress) ((ngy) list.get(0)).b.get(0);
    }

    private final void l() {
        if (this.r) {
            par parVar = this.p;
            if (parVar == null || !parVar.i()) {
                nia niaVar = this.g;
                this.p = niaVar.c().d(new nug(this, 0), 250L, TimeUnit.MILLISECONDS, niaVar.d());
            }
        }
    }

    @Override // defpackage.nii
    public final nkf a(nie nieVar) {
        boolean z;
        nuj nujVar;
        Boolean bool;
        if (this.l != ngi.SHUTDOWN) {
            Boolean bool2 = (Boolean) nieVar.b.a(e);
            if (bool2 != null && bool2.booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            this.n = z;
            List<ngy> list = nieVar.a;
            if (list.isEmpty()) {
                List list2 = nieVar.a;
                nkf f2 = nkf.k.f("NameResolver returned no usable address. addrs=" + String.valueOf(list2) + ", attrs=" + nieVar.b.toString());
                b(f2);
                return f2;
            }
            for (ngy ngyVar : list) {
                if (ngyVar == null) {
                    List list3 = nieVar.a;
                    nkf f3 = nkf.k.f("NameResolver returned address list with null endpoint. addrs=" + String.valueOf(list3) + ", attrs=" + nieVar.b.toString());
                    b(f3);
                    return f3;
                }
            }
            this.k = true;
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (ngy ngyVar2 : list) {
                ArrayList arrayList2 = new ArrayList();
                for (SocketAddress socketAddress : ngyVar2.b) {
                    if (hashSet.add(socketAddress)) {
                        arrayList2.add(socketAddress);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList.add(new ngy(arrayList2, ngyVar2.c));
                }
            }
            Object obj = nieVar.c;
            if ((obj instanceof nuj) && (bool = (nujVar = (nuj) obj).a) != null && bool.booleanValue()) {
                Long l = nujVar.b;
                Collections.shuffle(arrayList, new Random());
            }
            int i = lgq.d;
            lgl lglVar = new lgl();
            lglVar.i(arrayList);
            lgq f4 = lglVar.f();
            if (this.l == ngi.READY) {
                nui nuiVar = this.i;
                SocketAddress b = nuiVar.b();
                nuiVar.d(f4);
                if (this.i.g(b)) {
                    nif nifVar = ((num) this.h.get(b)).a;
                    nui nuiVar2 = this.i;
                    nifVar.d(Collections.singletonList(new ngy(nuiVar2.b(), nuiVar2.a())));
                    return nkf.b;
                }
            } else {
                this.i.d(f4);
            }
            HashSet<SocketAddress> hashSet2 = new HashSet(this.h.keySet());
            HashSet hashSet3 = new HashSet();
            int i2 = ((lmc) f4).c;
            for (int i3 = 0; i3 < i2; i3++) {
                hashSet3.addAll(((ngy) f4.get(i3)).b);
            }
            for (SocketAddress socketAddress2 : hashSet2) {
                if (!hashSet3.contains(socketAddress2)) {
                    ((num) this.h.remove(socketAddress2)).a.b();
                }
            }
            if (hashSet2.size() == 0) {
                ngi ngiVar = ngi.CONNECTING;
                this.l = ngiVar;
                h(ngiVar, new nuk(nic.a));
            }
            ngi ngiVar2 = this.l;
            if (ngiVar2 == ngi.READY) {
                ngi ngiVar3 = ngi.IDLE;
                this.l = ngiVar3;
                h(ngiVar3, new nul(this, this));
            } else if (ngiVar2 == ngi.CONNECTING || ngiVar2 == ngi.TRANSIENT_FAILURE) {
                f();
                d();
            }
            return nkf.b;
        }
        return nkf.h.f("Already shut down");
    }

    @Override // defpackage.nii
    public final void b(nkf nkfVar) {
        if (this.l == ngi.SHUTDOWN) {
            return;
        }
        for (num numVar : this.h.values()) {
            numVar.a.b();
        }
        this.h.clear();
        nui nuiVar = this.i;
        int i = lgq.d;
        nuiVar.d(lmc.a);
        ngi ngiVar = ngi.TRANSIENT_FAILURE;
        this.l = ngiVar;
        h(ngiVar, new nuk(nic.b(nkfVar)));
    }

    @Override // defpackage.nii
    public final void d() {
        if (this.i.f() && this.l != ngi.SHUTDOWN) {
            nui nuiVar = this.i;
            Map map = this.h;
            SocketAddress b = nuiVar.b();
            num numVar = (num) map.get(b);
            if (numVar == null) {
                nfs a = this.i.a();
                nuh nuhVar = new nuh(this);
                nia niaVar = this.g;
                nhv nhvVar = new nhv();
                nhvVar.c(hie.P(new ngy(b, a)));
                nhvVar.b(b, nuhVar);
                nhvVar.b(nii.c, Boolean.valueOf(this.s));
                nif b2 = niaVar.b(nhvVar.a());
                final num numVar2 = new num(b2, ngi.IDLE);
                nuhVar.a = numVar2;
                this.h.put(b, numVar2);
                nhx nhxVar = ((noc) b2).a;
                if (this.n || nhxVar.b.a(nii.d) == null) {
                    numVar2.d = ngj.a(ngi.READY);
                }
                b2.c(new nih() { // from class: nuf
                    @Override // defpackage.nih
                    public final void a(ngj ngjVar) {
                        ngi ngiVar;
                        nun nunVar = nun.this;
                        Map map2 = nunVar.h;
                        num numVar3 = numVar2;
                        if (numVar3 == map2.get(nun.k(numVar3.a)) && (ngiVar = ngjVar.a) != ngi.SHUTDOWN) {
                            if (ngiVar == ngi.IDLE && numVar3.b == ngi.READY) {
                                nunVar.g.e();
                            }
                            numVar3.b(ngiVar);
                            ngi ngiVar2 = nunVar.l;
                            ngi ngiVar3 = ngi.TRANSIENT_FAILURE;
                            if (ngiVar2 == ngiVar3 || nunVar.m == ngiVar3) {
                                if (ngiVar != ngi.CONNECTING) {
                                    if (ngiVar == ngi.IDLE) {
                                        nunVar.d();
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                            int ordinal = ngiVar.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal != 2) {
                                        if (ordinal == 3) {
                                            nunVar.i.c();
                                            ngi ngiVar4 = ngi.IDLE;
                                            nunVar.l = ngiVar4;
                                            nunVar.h(ngiVar4, new nul(nunVar, nunVar));
                                            return;
                                        }
                                        throw new IllegalArgumentException("Unsupported state:".concat(ngiVar.toString()));
                                    }
                                    if (nunVar.i.f() && nunVar.h.get(nunVar.i.b()) == numVar3) {
                                        if (nunVar.i.e()) {
                                            nunVar.f();
                                            nunVar.d();
                                        } else {
                                            nunVar.g();
                                        }
                                    }
                                    if (nunVar.h.size() >= nunVar.i.a) {
                                        for (num numVar4 : nunVar.h.values()) {
                                            if (!numVar4.c) {
                                                return;
                                            }
                                        }
                                        ngi ngiVar5 = ngi.TRANSIENT_FAILURE;
                                        nunVar.l = ngiVar5;
                                        nunVar.h(ngiVar5, new nuk(nic.b(ngjVar.b)));
                                        int i = nunVar.j + 1;
                                        nunVar.j = i;
                                        if (i >= nunVar.i.a || nunVar.k) {
                                            nunVar.k = false;
                                            nunVar.j = 0;
                                            nunVar.g.e();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                par parVar = nunVar.q;
                                if (parVar != null) {
                                    parVar.h();
                                    nunVar.q = null;
                                }
                                nunVar.o = null;
                                nunVar.f();
                                for (num numVar5 : nunVar.h.values()) {
                                    if (!numVar5.a.equals(numVar3.a)) {
                                        numVar5.a.b();
                                    }
                                }
                                nunVar.h.clear();
                                numVar3.b(ngi.READY);
                                nunVar.h.put(nun.k(numVar3.a), numVar3);
                                nunVar.i.g(nun.k(numVar3.a));
                                nunVar.l = ngi.READY;
                                nunVar.i(numVar3);
                                return;
                            }
                            ngi ngiVar6 = ngi.CONNECTING;
                            nunVar.l = ngiVar6;
                            nunVar.h(ngiVar6, new nuk(nic.a));
                        }
                    }
                });
                numVar = numVar2;
            }
            int ordinal = numVar.b.ordinal();
            if (ordinal != 0) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        numVar.a.a();
                        numVar.b(ngi.CONNECTING);
                        l();
                        return;
                    }
                    return;
                } else if (!this.s) {
                    this.i.e();
                    d();
                    return;
                } else if (!this.i.f()) {
                    g();
                    return;
                } else {
                    numVar.a.a();
                    numVar.b(ngi.CONNECTING);
                    return;
                }
            }
            l();
        }
    }

    @Override // defpackage.nii
    public final void e() {
        f.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer", "shutdown", "Shutting down, currently have {} subchannels created", Integer.valueOf(this.h.size()));
        ngi ngiVar = ngi.SHUTDOWN;
        this.l = ngiVar;
        this.m = ngiVar;
        f();
        par parVar = this.q;
        if (parVar != null) {
            parVar.h();
            this.q = null;
        }
        this.o = null;
        for (num numVar : this.h.values()) {
            numVar.a.b();
        }
        this.h.clear();
    }

    public final void f() {
        par parVar = this.p;
        if (parVar != null) {
            parVar.h();
            this.p = null;
        }
    }

    public final void g() {
        if (this.s && this.q == null) {
            if (this.o == null) {
                this.o = new nqr();
            }
            long a = this.o.a();
            nia niaVar = this.g;
            this.q = niaVar.c().d(new nug(this, 1), a, TimeUnit.NANOSECONDS, niaVar.d());
        }
    }

    public final void h(ngi ngiVar, nig nigVar) {
        if (ngiVar == this.m && (ngiVar == ngi.IDLE || ngiVar == ngi.CONNECTING)) {
            return;
        }
        this.m = ngiVar;
        this.g.f(ngiVar, nigVar);
    }

    public final void i(num numVar) {
        if (numVar.b == ngi.READY) {
            if (!this.n && numVar.a() != ngi.READY) {
                ngi a = numVar.a();
                ngi ngiVar = ngi.TRANSIENT_FAILURE;
                if (a == ngiVar) {
                    h(ngiVar, new nuk(nic.b(numVar.d.b)));
                    return;
                } else if (this.m != ngiVar) {
                    h(numVar.a(), new nuk(nic.a));
                    return;
                } else {
                    return;
                }
            }
            h(ngi.READY, new nhz(nic.c(numVar.a)));
        }
    }
}
