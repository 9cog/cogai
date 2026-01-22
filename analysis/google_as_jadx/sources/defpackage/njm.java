package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: njm  reason: default package */
/* loaded from: classes.dex */
public final class njm {
    private static final Logger a = Logger.getLogger(njm.class.getName());
    private static njm b;
    private String c = "unknown";
    private final LinkedHashSet d = new LinkedHashSet();
    private lgy e = lmh.a;

    public static synchronized njm b() {
        njm njmVar;
        synchronized (njm.class) {
            if (b == null) {
                ArrayList arrayList = new ArrayList();
                try {
                    arrayList.add(Class.forName("nqq"));
                } catch (ClassNotFoundException e) {
                    a.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getHardCodedClasses", "Unable to find DNS NameResolver", (Throwable) e);
                }
                List<njk> q = nxl.q(njk.class, DesugarCollections.unmodifiableList(arrayList), njk.class.getClassLoader(), new njl());
                if (q.isEmpty()) {
                    a.logp(Level.WARNING, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                }
                b = new njm();
                for (njk njkVar : q) {
                    a.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(String.valueOf(njkVar))));
                    b.f(njkVar);
                }
                b.g();
            }
            njmVar = b;
        }
        return njmVar;
    }

    private final synchronized void f(njk njkVar) {
        njkVar.d();
        hgz.ab(true, "isAvailable() returned false");
        this.d.add(njkVar);
    }

    private final synchronized void g() {
        HashMap hashMap = new HashMap();
        Iterator it = this.d.iterator();
        String str = "unknown";
        char c = 0;
        while (it.hasNext()) {
            njk njkVar = (njk) it.next();
            String b2 = njkVar.b();
            if (((njk) hashMap.get(b2)) != null) {
                njkVar.e();
            } else {
                hashMap.put(b2, njkVar);
            }
            njkVar.e();
            if (c < 5) {
                njkVar.e();
                str = njkVar.b();
            }
            c = 5;
        }
        this.e = lgy.h(hashMap);
        this.c = str;
    }

    public final njk a(String str) {
        if (str == null) {
            return null;
        }
        return (njk) d().get(str.toLowerCase(Locale.US));
    }

    public final synchronized String c() {
        return this.c;
    }

    final synchronized Map d() {
        return this.e;
    }

    public final synchronized void e(njk njkVar) {
        f(njkVar);
        g();
    }
}
