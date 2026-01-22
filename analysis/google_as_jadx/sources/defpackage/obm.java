package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: obm  reason: default package */
/* loaded from: classes.dex */
final class obm extends nig {
    private final List a;
    private final AtomicInteger b;
    private final int c;

    public obm(List list, AtomicInteger atomicInteger) {
        hgz.ab(!list.isEmpty(), "empty list");
        this.a = list;
        this.b = atomicInteger;
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((nig) it.next()).hashCode();
        }
        this.c = i;
    }

    @Override // defpackage.nig
    public final nic a(nid nidVar) {
        return ((nig) this.a.get((this.b.getAndIncrement() & Integer.MAX_VALUE) % this.a.size())).a(nidVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof obm)) {
            return false;
        }
        obm obmVar = (obm) obj;
        if (obmVar == this) {
            return true;
        }
        if (this.c != obmVar.c || this.b != obmVar.b || this.a.size() != obmVar.a.size() || !new HashSet(this.a).containsAll(obmVar.a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        kzh az = hgz.az(obm.class);
        az.b("subchannelPickers", this.a);
        return az.toString();
    }
}
