package defpackage;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.logging.Level;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nsz  reason: default package */
/* loaded from: classes.dex */
public final class nsz extends njg {
    final nsx a;
    final njj b;
    final /* synthetic */ ntg c;

    public nsz(ntg ntgVar, nsx nsxVar, njj njjVar) {
        this.c = ntgVar;
        this.a = nsxVar;
        a.x(njjVar, "resolver");
        this.b = njjVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x01fe, code lost:
        if (r0.a.c().equals(r2.c()) == false) goto L48;
     */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.njg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nkf a(njh njhVar) {
        ntr ntrVar;
        nkf nkfVar;
        String str;
        Object obj;
        Object obj2;
        this.c.m.c();
        if (this.c.q == this.b) {
            nkh nkhVar = njhVar.a;
            if (!nkhVar.d()) {
                d(nkhVar.a());
                return nkhVar.a();
            }
            Object c = nkhVar.c();
            this.c.F.b(1, "Resolved address: {0}, config={1}", c, njhVar.b);
            ntg ntgVar = this.c;
            if (ntgVar.Q != 2) {
                ntgVar.F.b(2, "Address resolved: {0}", c);
                this.c.Q = 2;
            }
            nje njeVar = njhVar.c;
            nhm nhmVar = (nhm) njhVar.b.a(nhm.a);
            if (njeVar != null && (obj2 = njeVar.b) != null) {
                ntrVar = (ntr) obj2;
            } else {
                ntrVar = null;
            }
            if (njeVar != null) {
                nkfVar = njeVar.a;
            } else {
                nkfVar = null;
            }
            ntg ntgVar2 = this.c;
            if (!ntgVar2.K) {
                if (ntrVar != null) {
                    ntgVar2.F.a(2, "Service config from name resolver discarded by channel settings");
                }
                ntg ntgVar3 = this.c;
                ntrVar = ntg.d;
                if (nhmVar != null) {
                    ntgVar3.F.a(2, "Config selector from name resolver discarded by channel settings");
                }
                this.c.H.d(ntrVar.a());
            } else {
                if (ntrVar != null) {
                    if (nhmVar != null) {
                        ntgVar2.H.d(nhmVar);
                        if (ntrVar.a() != null) {
                            this.c.F.a(1, "Method configs in service config will be discarded due to presence ofconfig-selector");
                        }
                    } else {
                        ntgVar2.H.d(ntrVar.a());
                    }
                } else if (nkfVar != null) {
                    if (!ntgVar2.J) {
                        ntgVar2.F.a(2, "Fallback to error due to invalid first service config without default config");
                        b(njeVar.a);
                        return njeVar.a;
                    }
                    ntrVar = ntgVar2.I;
                } else {
                    ntd ntdVar = ntgVar2.H;
                    ntrVar = ntg.d;
                    ntdVar.d(null);
                }
                if (!ntrVar.equals(this.c.I)) {
                    ntg ntgVar4 = this.c;
                    if (ntrVar == ntg.d) {
                        str = " to empty";
                    } else {
                        str = "";
                    }
                    ntgVar4.F.b(2, "Service config changed{0}", str);
                    ntg ntgVar5 = this.c;
                    ntgVar5.I = ntrVar;
                    ntgVar5.P.a = ntrVar.a;
                }
                try {
                    this.c.J = true;
                } catch (RuntimeException e) {
                    nho nhoVar = this.c.h;
                    ntg.a.logp(Level.WARNING, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "onResult2", "[" + String.valueOf(nhoVar) + "] Unexpected exception from parsing service config", (Throwable) e);
                }
            }
            nfs nfsVar = njhVar.b;
            if (this.a == this.c.s) {
                nfq nfqVar = new nfq(nfsVar);
                nfr nfrVar = nhm.a;
                if (((nfs) nfqVar.a).b.containsKey(nfrVar)) {
                    IdentityHashMap identityHashMap = new IdentityHashMap(((nfs) nfqVar.a).b);
                    identityHashMap.remove(nfrVar);
                    nfqVar.a = new nfs(identityHashMap);
                }
                Object obj3 = nfqVar.b;
                if (obj3 != null) {
                    ((IdentityHashMap) obj3).remove(nfrVar);
                }
                Map map = ntrVar.c;
                if (map != null) {
                    nfqVar.b(nii.a, map);
                    nfqVar.a();
                }
                nfs a = nfqVar.a();
                ?? c2 = nkhVar.c();
                Object obj4 = ntrVar.b;
                nog nogVar = this.a.a;
                nie nieVar = new nie(c2, a, obj4);
                nxk nxkVar = (nxk) nieVar.c;
                if (nxkVar == null) {
                    try {
                        par parVar = nogVar.d;
                        nij a2 = ((nil) parVar.a).a((String) parVar.b);
                        if (a2 != null) {
                            nxkVar = new nxk(a2, null);
                        } else {
                            throw new nok("Trying to load '" + ((String) obj) + "' because using default policy, but it's unavailable");
                        }
                    } catch (nok e2) {
                        nogVar.a.f(ngi.TRANSIENT_FAILURE, new noi(nkf.j.f(e2.getMessage())));
                        nogVar.b.e();
                        nogVar.c = null;
                        nogVar.b = new noj();
                        return nkf.b;
                    }
                }
                nij nijVar = nogVar.c;
                if (nijVar != null) {
                }
                nogVar.a.f(ngi.CONNECTING, new noh());
                nogVar.b.e();
                nogVar.c = nxkVar.a;
                nii niiVar = nogVar.b;
                nogVar.b = nogVar.c.a(nogVar.a);
                nogVar.a.a().b(2, "Load balancer changed from {0} to {1}", niiVar.getClass().getSimpleName(), nogVar.b.getClass().getSimpleName());
                Object obj5 = nxkVar.b;
                if (obj5 != null) {
                    nogVar.a.a().b(1, "Load-balancing config: {0}", obj5);
                }
                return nogVar.b.a(new nie(nieVar.a, nieVar.b, obj5));
            }
            return nkf.b;
        }
        return nkf.b;
    }

    @Override // defpackage.njg
    public final void b(nkf nkfVar) {
        hgz.ab(!nkfVar.h(), "the error status must not be OK");
        this.c.m.execute(new nsy(this, nkfVar, 1));
    }

    @Override // defpackage.njg
    public final void c(njh njhVar) {
        this.c.m.execute(new nsy(this, njhVar, 0));
    }

    public final void d(nkf nkfVar) {
        ntg.a.logp(Level.WARNING, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "handleErrorInSyncContext", "[{0}] Failed to resolve name. status={1}", new Object[]{this.c.h, nkfVar});
        ntd ntdVar = this.c.H;
        if (ntdVar.a.get() == ntg.e) {
            ntg ntgVar = ntdVar.c;
            ntdVar.d(null);
        }
        ntg ntgVar2 = this.c;
        if (ntgVar2.Q != 3) {
            ntgVar2.F.b(3, "Failed to resolve name: {0}", nkfVar);
            this.c.Q = 3;
        }
        nsx nsxVar = this.a;
        if (nsxVar != this.c.s) {
            return;
        }
        nsxVar.a.b.b(nkfVar);
    }
}
