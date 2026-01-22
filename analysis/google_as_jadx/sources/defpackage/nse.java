package defpackage;

import j$.util.DesugarCollections;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nse  reason: default package */
/* loaded from: classes.dex */
public final class nse implements nhn {
    public final nsa a;
    public final ScheduledExecutorService b;
    public final nhl c;
    public final nfy d;
    public final boolean e;
    public final List f;
    public final nkl g;
    public final nsb h;
    public volatile List i;
    public final kzz j;
    public ntt k;
    public npn n;
    public volatile ntt o;
    public nkf q;
    public volatile nfs r;
    public nqr s;
    public par t;
    public par u;
    private final nho v;
    private final String w;
    private final npg x;
    private final noq y;
    public final Collection l = new ArrayList();
    public final nro m = new nrt(this);
    public volatile ngj p = ngj.a(ngi.IDLE);

    public nse(nhx nhxVar, String str, npg npgVar, ScheduledExecutorService scheduledExecutorService, nkl nklVar, nsa nsaVar, nhl nhlVar, noq noqVar, nho nhoVar, nfy nfyVar, List list) {
        Object obj;
        List list2 = nhxVar.a;
        hgz.ab(!list2.isEmpty(), "addressGroups is empty");
        b(list2, "addressGroups contains null entry");
        List unmodifiableList = DesugarCollections.unmodifiableList(new ArrayList(list2));
        this.i = unmodifiableList;
        this.h = new nsb(unmodifiableList);
        this.w = str;
        this.x = npgVar;
        this.b = scheduledExecutorService;
        this.j = new kzz();
        this.g = nklVar;
        this.a = nsaVar;
        this.c = nhlVar;
        this.y = noqVar;
        this.v = nhoVar;
        this.d = nfyVar;
        this.f = list;
        nhw nhwVar = nii.c;
        int i = 0;
        while (true) {
            Object[][] objArr = nhxVar.c;
            if (i < objArr.length) {
                if (nhwVar.equals(objArr[i][0])) {
                    obj = nhxVar.c[i][1];
                    break;
                }
                i++;
            } else {
                obj = nhwVar.a;
                break;
            }
        }
        this.e = ((Boolean) obj).booleanValue();
    }

    public static void b(List list, String str) {
        for (Object obj : list) {
            a.x(obj, str);
        }
    }

    public static final String k(nkf nkfVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(nkfVar.n);
        if (nkfVar.o != null) {
            sb.append("(");
            sb.append(nkfVar.o);
            sb.append(")");
        }
        if (nkfVar.p != null) {
            sb.append("[");
            sb.append(nkfVar.p);
            sb.append("]");
        }
        return sb.toString();
    }

    public final npe a() {
        ntt nttVar = this.o;
        if (nttVar != null) {
            return nttVar;
        }
        this.g.execute(new nru(this, 0));
        return null;
    }

    @Override // defpackage.nht
    public final nho c() {
        return this.v;
    }

    public final void d(ngi ngiVar) {
        this.g.c();
        e(ngj.a(ngiVar));
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, nih] */
    public final void e(ngj ngjVar) {
        boolean z;
        this.g.c();
        if (this.p.a != ngjVar.a) {
            if (this.p.a != ngi.SHUTDOWN) {
                z = true;
            } else {
                z = false;
            }
            hgz.an(z, "Cannot transition out of SHUTDOWN to ".concat(ngjVar.toString()));
            if (this.e && ngjVar.a == ngi.TRANSIENT_FAILURE) {
                this.p = ngj.a(ngi.IDLE);
            } else {
                this.p = ngjVar;
            }
            nsa nsaVar = this.a;
            hgz.an(true, "listener is null");
            nsaVar.a.a(ngjVar);
        }
    }

    public final void f() {
        this.g.execute(new nru(this, 3));
    }

    public final void g(npn npnVar, boolean z) {
        this.g.execute(new nrw(this, npnVar, z));
    }

    public final void h(nkf nkfVar) {
        this.g.execute(new nrv(this, nkfVar, 0));
    }

    public final void i() {
        boolean z;
        nhg nhgVar;
        this.g.c();
        if (this.t == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Should have no reconnectTask scheduled");
        nsb nsbVar = this.h;
        if (nsbVar.b == 0 && nsbVar.c == 0) {
            kzz kzzVar = this.j;
            kzzVar.c();
            kzzVar.d();
        }
        SocketAddress b = this.h.b();
        if (b instanceof nhg) {
            nhg nhgVar2 = (nhg) b;
            nhgVar = nhgVar2;
            b = nhgVar2.b;
        } else {
            nhgVar = null;
        }
        nfs a = this.h.a();
        String str = (String) a.a(ngy.a);
        npf npfVar = new npf();
        if (str == null) {
            str = this.w;
        }
        a.x(str, "authority");
        npfVar.a = str;
        npfVar.b = a;
        npfVar.c = null;
        npfVar.d = nhgVar;
        nsd nsdVar = new nsd();
        nsdVar.a = this.v;
        nrz nrzVar = new nrz(this.x.a(b, npfVar, nsdVar), this.y);
        nsdVar.a = nrzVar.c();
        nhl.b(this.c.f, nrzVar);
        this.n = nrzVar;
        this.l.add(nrzVar);
        Runnable d = nrzVar.d(new nsc(this, nrzVar));
        if (d != null) {
            this.g.b(d);
        }
        this.d.b(2, "Started transport {0}", nsdVar.a);
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.f("logId", this.v.a);
        aA.b("addressGroups", this.i);
        return aA.toString();
    }
}
