package defpackage;

import java.util.ArrayList;
import java.util.WeakHashMap;
/* compiled from: PG */
/* renamed from: kvl  reason: default package */
/* loaded from: classes.dex */
public final class kvl {
    private static final WeakHashMap a = new WeakHashMap();
    private static final WeakHashMap b = new WeakHashMap();

    public static void a(Throwable th) {
        Throwable th2;
        boolean z;
        knj knjVar;
        synchronized (b) {
            th2 = th;
            while (th2 != null) {
                if (b.containsKey(th2)) {
                    break;
                }
                th2 = th2.getCause();
            }
            WeakHashMap weakHashMap = b;
            if (th2 != null) {
                z = true;
            } else {
                z = false;
            }
            weakHashMap.put(th, Boolean.valueOf(z));
        }
        if (th2 == null) {
            hgz.an(true, "Trace uncaught exception is disabled.");
            synchronized (a) {
                Throwable th3 = th;
                while (th3 != null) {
                    try {
                        if (a.containsKey(th3)) {
                            break;
                        }
                        th3 = th3.getCause();
                    } finally {
                    }
                }
                if (th3 == null) {
                    knjVar = null;
                } else {
                    WeakHashMap weakHashMap2 = a;
                    weakHashMap2.put(th, (kwp) weakHashMap2.get(th3));
                    knjVar = new knj();
                }
            }
            if (knjVar == null) {
                ArrayList arrayList = new ArrayList();
                for (kwl a2 = kvr.a(); a2 != null; a2 = a2.a()) {
                    arrayList.add(a2);
                }
                lgl e = lgq.e(arrayList.size());
                lgl e2 = lgq.e(arrayList.size());
                for (kwl kwlVar : hie.R(arrayList)) {
                    e2.h(kwlVar.b());
                    e.h(kwlVar.g());
                }
                lgq f = e2.f();
                e.f();
                kwp kwpVar = new kwp(f);
                WeakHashMap weakHashMap3 = a;
                synchronized (weakHashMap3) {
                    weakHashMap3.put(th, kwpVar);
                }
            }
        }
    }
}
