package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
/* compiled from: PG */
/* renamed from: pe  reason: default package */
/* loaded from: classes.dex */
public class pe implements Iterable {
    public pa b;
    public pa c;
    public final WeakHashMap d = new WeakHashMap();
    public int e = 0;

    protected pa a(Object obj) {
        pa paVar = this.b;
        while (paVar != null && !paVar.a.equals(obj)) {
            paVar = paVar.c;
        }
        return paVar;
    }

    public Object b(Object obj) {
        pa a = a(obj);
        if (a == null) {
            return null;
        }
        this.e--;
        if (!this.d.isEmpty()) {
            for (pd pdVar : this.d.keySet()) {
                pdVar.aM(a);
            }
        }
        pa paVar = a.d;
        pa paVar2 = a.c;
        if (paVar != null) {
            paVar.c = paVar2;
        } else {
            this.b = paVar2;
        }
        pa paVar3 = a.c;
        if (paVar3 != null) {
            paVar3.d = paVar;
        } else {
            this.c = paVar;
        }
        a.c = null;
        a.d = null;
        return a.b;
    }

    public final pa d(Object obj, Object obj2) {
        pa paVar = new pa(obj, obj2);
        this.e++;
        pa paVar2 = this.c;
        if (paVar2 == null) {
            this.b = paVar;
        } else {
            paVar2.c = paVar;
            paVar.d = paVar2;
        }
        this.c = paVar;
        return paVar;
    }

    public final pb e() {
        pb pbVar = new pb(this);
        this.d.put(pbVar, false);
        return pbVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pe)) {
            return false;
        }
        pe peVar = (pe) obj;
        if (this.e != peVar.e) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = peVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry next = ((pc) it).next();
            Map.Entry next2 = ((pc) it2).next();
            if (next == null) {
                if (next2 != null) {
                    return false;
                }
                next2 = null;
            }
            if (next != null && !next.equals(next2)) {
                return false;
            }
        }
        if (!it.hasNext() && !it2.hasNext()) {
            return true;
        }
        return false;
    }

    public final Object f(Object obj, Object obj2) {
        pa a = a(obj);
        if (a != null) {
            return a.b;
        }
        d(obj, obj2);
        return null;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((pc) it).next().hashCode();
        }
        return i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        oy oyVar = new oy(this.b, this.c);
        this.d.put(oyVar, false);
        return oyVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((pc) it).next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
