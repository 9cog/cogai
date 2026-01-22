package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: obj  reason: default package */
/* loaded from: classes.dex */
public abstract class obj extends nii {
    public static final Logger f = Logger.getLogger(obj.class.getName());
    public final nia h;
    protected boolean i;
    protected ngi k;
    public List g = new ArrayList(0);
    protected final nij j = new nuu();

    /* JADX INFO: Access modifiers changed from: protected */
    public obj(nia niaVar) {
        this.h = niaVar;
        f.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "<init>", "Created");
    }

    @Override // defpackage.nii
    public final nkf a(nie nieVar) {
        ArrayList<obh> arrayList;
        nkf nkfVar;
        try {
            this.i = true;
            f.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "acceptResolvedAddressesInternal", "Received resolution result: {0}", nieVar);
            LinkedHashMap K = hie.K(nieVar.a.size());
            Iterator it = nieVar.a.iterator();
            while (true) {
                arrayList = null;
                if (!it.hasNext()) {
                    break;
                }
                ngy ngyVar = (ngy) it.next();
                nfs nfsVar = nfs.a;
                List list = nieVar.a;
                nfs nfsVar2 = nieVar.b;
                Object obj = nieVar.c;
                List singletonList = Collections.singletonList(ngyVar);
                nfq nfqVar = new nfq(nfs.a);
                nfqVar.b(e, true);
                K.put(new obi(ngyVar), new nie(singletonList, nfqVar.a(), null));
            }
            if (K.isEmpty()) {
                nkfVar = nkf.k.f("NameResolver returned no usable address. ".concat(String.valueOf(String.valueOf(nieVar))));
                b(nkfVar);
            } else {
                LinkedHashMap K2 = hie.K(this.g.size());
                for (obh obhVar : this.g) {
                    K2.put(obhVar.a, obhVar);
                }
                ArrayList arrayList2 = new ArrayList(K.size());
                for (Map.Entry entry : K.entrySet()) {
                    obh obhVar2 = (obh) K2.remove(entry.getKey());
                    if (obhVar2 == null) {
                        obhVar2 = f(entry.getKey());
                    }
                    arrayList2.add(obhVar2);
                    if (entry.getValue() != null) {
                        obhVar2.b.c((nie) entry.getValue());
                    }
                }
                this.g = arrayList2;
                arrayList = new ArrayList(K2.values());
                nkfVar = nkf.b;
            }
            if (nkfVar.h()) {
                g();
                for (obh obhVar3 : arrayList) {
                    obhVar3.b();
                }
            }
            return nkfVar;
        } finally {
            this.i = false;
        }
    }

    @Override // defpackage.nii
    public final void b(nkf nkfVar) {
        if (this.k != ngi.READY) {
            this.h.f(ngi.TRANSIENT_FAILURE, new nhz(nic.b(nkfVar)));
        }
    }

    @Override // defpackage.nii
    public final void e() {
        f.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "shutdown", "Shutdown");
        for (obh obhVar : this.g) {
            obhVar.b();
        }
        this.g.clear();
    }

    protected obh f(Object obj) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void g();
}
