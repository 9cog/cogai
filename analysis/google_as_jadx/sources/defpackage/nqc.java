package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nqc  reason: default package */
/* loaded from: classes.dex */
public final class nqc implements ntt {
    public final nkl b;
    public Runnable c;
    public Runnable d;
    public Runnable e;
    public nts f;
    private final Executor j;
    private final nho i = nho.a(nqc.class, null);
    public final Object a = new Object();
    public Collection g = new LinkedHashSet();
    public volatile par h = new par((Object) null, (Object) null);

    public nqc(Executor executor, nkl nklVar) {
        this.j = executor;
        this.b = nklVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(nig nigVar) {
        Runnable runnable;
        synchronized (this.a) {
            this.h = new par(nigVar, this.h.b);
            if (nigVar != null && e()) {
                ArrayList arrayList = new ArrayList(this.g);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    nqb nqbVar = (nqb) arrayList.get(i);
                    nic a = nigVar.a(nqbVar.a);
                    nfw nfwVar = nqbVar.a.a;
                    npe c = nrh.c(a, nfwVar.f());
                    if (c != null) {
                        Executor executor = this.j;
                        Executor executor2 = nfwVar.c;
                        if (executor2 != null) {
                            executor = executor2;
                        }
                        Runnable p = nqbVar.p(c);
                        if (p != null) {
                            executor.execute(p);
                        }
                        arrayList2.add(nqbVar);
                    }
                }
                synchronized (this.a) {
                    if (!e()) {
                        return;
                    }
                    this.g.removeAll(arrayList2);
                    if (this.g.isEmpty()) {
                        this.g = new LinkedHashSet();
                    }
                    if (!e()) {
                        this.b.b(this.d);
                        if (this.h.b != null && (runnable = this.e) != null) {
                            this.b.b(runnable);
                            this.e = null;
                        }
                    }
                    this.b.a();
                }
            }
        }
    }

    @Override // defpackage.npe
    public final npb b(njc njcVar, niy niyVar, nfw nfwVar, ngc[] ngcVarArr) {
        npb nqsVar;
        par parVar;
        int size;
        try {
            nid nidVar = new nid(njcVar, niyVar, nfwVar, new nue());
            par parVar2 = this.h;
            while (true) {
                Object obj = parVar2.b;
                if (obj != null) {
                    nqsVar = new nqs((nkf) obj, ngcVarArr);
                    break;
                }
                Object obj2 = parVar2.a;
                if (obj2 != null) {
                    nic a = ((nig) obj2).a(nidVar);
                    nfw nfwVar2 = nidVar.a;
                    npe c = nrh.c(a, nfwVar2.f());
                    if (c != null) {
                        nqsVar = c.b(nidVar.c, nidVar.b, nfwVar2, ngcVarArr);
                        break;
                    }
                }
                synchronized (this.a) {
                    parVar = this.h;
                    if (parVar2 == parVar) {
                        nqsVar = new nqb(this, nidVar, ngcVarArr);
                        this.g.add(nqsVar);
                        synchronized (this.a) {
                            size = this.g.size();
                        }
                        if (size == 1) {
                            this.b.b(this.c);
                        }
                        for (ngc ngcVar : ngcVarArr) {
                        }
                    }
                }
                parVar2 = parVar;
            }
            return nqsVar;
        } finally {
            this.b.a();
        }
    }

    @Override // defpackage.nht
    public final nho c() {
        return this.i;
    }

    @Override // defpackage.ntt
    public final Runnable d(nts ntsVar) {
        throw null;
    }

    public final boolean e() {
        boolean z;
        synchronized (this.a) {
            z = !this.g.isEmpty();
        }
        return z;
    }

    @Override // defpackage.ntt
    public final void o(nkf nkfVar) {
        Runnable runnable;
        synchronized (this.a) {
            if (this.h.b != null) {
                return;
            }
            this.h = new par(this.h.a, nkfVar);
            this.b.b(new nqa(this, 3));
            if (!e() && (runnable = this.e) != null) {
                this.b.b(runnable);
                this.e = null;
            }
            this.b.a();
        }
    }

    @Override // defpackage.ntt
    public final void p(nkf nkfVar) {
        throw null;
    }
}
