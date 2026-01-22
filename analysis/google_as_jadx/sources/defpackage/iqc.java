package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: iqc  reason: default package */
/* loaded from: classes.dex */
public final class iqc {
    public final ips a;
    public final List b;
    public long g;
    public long h;
    public long i;
    private final long k;
    private final long l;
    private final Set j = new HashSet();
    public final List c = new ArrayList();
    public final Map d = new HashMap();
    public final Map e = new HashMap();
    public final ipz f = new ipz();

    public iqc(ips ipsVar, iqb iqbVar, List list, long j) {
        Collection<iqb> values;
        this.a = ipsVar;
        this.b = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.j.add(((ipx) it.next()).e());
        }
        this.g = j;
        synchronized (ipsVar.b) {
            values = ipsVar.d.values();
        }
        for (iqb iqbVar2 : values) {
            if (!iqbVar2.c) {
                Map l = ipsVar.l(iqbVar2.a, ips.a);
                this.e.putAll(l);
                if (iqbVar2.equals(iqbVar)) {
                    this.d.putAll(l);
                }
            }
        }
        this.k = hgz.r(this.d.values());
        this.l = hgz.r(this.e.values());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long a() {
        return hgz.q(this.e.values());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long b() {
        return hgz.q(this.d.values());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long c() {
        return (this.l + this.h) - this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long d() {
        return (this.k + this.h) - this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e(long j, ipx ipxVar, final int i, int i2) {
        Map map;
        long j2;
        long b;
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/gc/ReservationContext", "collectGarbage", 168, "ReservationContext.java")).K("Executing garbage collection, extra needed: %d, gcType: %d, threshold: %d", Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i2));
        if (i == 3) {
            map = this.e;
        } else {
            map = this.d;
        }
        Set set = this.j;
        ips ipsVar = this.a;
        ArrayList<ipk> arrayList = new ArrayList();
        for (ipk ipkVar : map.values()) {
            ipv ipvVar = ipsVar.i;
            if (!ipvVar.b(ipkVar.b) && !set.contains(ipkVar.a) && ipkVar.c().b() != 2) {
                arrayList.add(ipkVar);
            }
        }
        for (ipk ipkVar2 : arrayList) {
            ipkVar2.c();
        }
        Collections.sort(arrayList, new Comparator() { // from class: ipy
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                ipk ipkVar3 = (ipk) obj;
                ipk ipkVar4 = (ipk) obj2;
                try {
                    iog c = ipkVar3.c();
                    int a = ipkVar3.a();
                    iog c2 = ipkVar4.c();
                    int a2 = ipkVar4.a();
                    int compare = Long.compare(c.b(), c2.b());
                    if (compare == 0) {
                        int compare2 = Long.compare(a, a2);
                        if (compare2 == 0) {
                            int compare3 = Long.compare(c.d(), c2.d());
                            if (compare3 == 0) {
                                int i3 = i;
                                if (i3 != 3 && i3 != 2) {
                                    return Long.compare(c.e(), c2.e());
                                }
                                return Long.compare(ipkVar3.b(), ipkVar4.b());
                            }
                            return compare3;
                        }
                        return compare2;
                    }
                    return compare;
                } catch (IOException e) {
                    throw new IllegalStateException("Failed to get metadata", e);
                }
            }
        });
        ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/gc/ReservationContext", "collectGarbage", 176, "ReservationContext.java")).v("All GC candidates (sorted): %s", arrayList);
        int f = ipxVar.f();
        ArrayList<ipk> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        long j3 = j;
        while (true) {
            if (it.hasNext()) {
                ipk ipkVar3 = (ipk) it.next();
                iog c = ipkVar3.c();
                int b2 = c.b();
                Iterator it2 = it;
                if (b2 > i2) {
                    ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/gc/GcUtil", "selectForGc", 166, "GcUtil.java")).K("Skipping %s, reservation state (%s) larger than threshold (%s)", ipkVar3, ina.l(b2), ina.l(i2));
                } else {
                    int a = ipkVar3.a();
                    if (b2 > 0 && a >= f) {
                        ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/gc/GcUtil", "selectForGc", 179, "GcUtil.java")).K("Skipping %s, priority (%d) higher or equal than current (%d)", ipkVar3, Integer.valueOf(a), Integer.valueOf(f));
                    } else {
                        arrayList2.add(ipkVar3);
                        if (i != 3 && i != 2) {
                            b = c.e();
                        } else {
                            b = ipkVar3.b();
                        }
                        j3 -= b;
                        j2 = 0;
                        if (j3 <= 0) {
                            break;
                        }
                        it = it2;
                    }
                }
                it = it2;
            } else {
                j2 = 0;
                break;
            }
        }
        ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/gc/ReservationContext", "collectGarbage", 182, "ReservationContext.java")).v("Files selected for GC: %s", arrayList2);
        long j4 = j2;
        for (ipk ipkVar4 : arrayList2) {
            this.e.remove(ipkVar4.a);
            this.d.remove(ipkVar4.a);
            long b3 = ipkVar4.b();
            this.c.add(ipkVar4);
            j4 = Math.max(j4, j4 + b3);
            long j5 = this.g;
            this.g = Math.max(j5, b3 + j5);
        }
        long j6 = this.i;
        this.i = Math.max(j6, j6 + j4);
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/gc/ReservationContext", "delete", 211, "ReservationContext.java")).y("%d files garbage collected (uncommitted): %d bytes", arrayList2.size(), j4);
    }
}
