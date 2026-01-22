package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nil  reason: default package */
/* loaded from: classes.dex */
public final class nil {
    private static final Logger a = Logger.getLogger(nil.class.getName());
    private static nil b;
    private static final Iterable c;
    private final LinkedHashSet d = new LinkedHashSet();
    private final LinkedHashMap e = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(Class.forName("nuu"));
        } catch (ClassNotFoundException e) {
            a.logp(Level.WARNING, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find pick-first LoadBalancer", (Throwable) e);
        }
        try {
            arrayList.add(Class.forName("obo"));
        } catch (ClassNotFoundException e2) {
            a.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find round-robin LoadBalancer", (Throwable) e2);
        }
        c = DesugarCollections.unmodifiableList(arrayList);
    }

    public static synchronized nil b() {
        nil nilVar;
        synchronized (nil.class) {
            if (b == null) {
                List<nij> q = nxl.q(nij.class, c, nij.class.getClassLoader(), new nik());
                b = new nil();
                for (nij nijVar : q) {
                    a.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(String.valueOf(nijVar))));
                    b.c(nijVar);
                }
                b.d();
            }
            nilVar = b;
        }
        return nilVar;
    }

    private final synchronized void c(nij nijVar) {
        nijVar.e();
        hgz.ab(true, "isAvailable() returned false");
        this.d.add(nijVar);
    }

    private final synchronized void d() {
        this.e.clear();
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            nij nijVar = (nij) it.next();
            String c2 = nijVar.c();
            if (((nij) this.e.get(c2)) != null) {
                nijVar.d();
            } else {
                this.e.put(c2, nijVar);
            }
        }
    }

    public final synchronized nij a(String str) {
        return (nij) this.e.get(str);
    }
}
