package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ldo  reason: default package */
/* loaded from: classes.dex */
public abstract class ldo implements llh {
    private transient Collection a;
    private transient Set b;
    private transient lln c;
    private transient Collection d;
    private transient Map e;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof llh)) {
            return false;
        }
        return u().equals(((llh) obj).u());
    }

    public abstract lln f();

    public abstract Collection g();

    public abstract Collection h();

    public final int hashCode() {
        return u().hashCode();
    }

    public abstract Iterator i();

    public Iterator j() {
        throw null;
    }

    public abstract Map l();

    public abstract Set m();

    @Override // defpackage.llh
    public void q(Object obj, Object obj2) {
        throw null;
    }

    @Override // defpackage.llh
    public lln r() {
        lln llnVar = this.c;
        if (llnVar == null) {
            lln f = f();
            this.c = f;
            return f;
        }
        return llnVar;
    }

    @Override // defpackage.llh
    public Collection s() {
        Collection collection = this.a;
        if (collection == null) {
            Collection g = g();
            this.a = g;
            return g;
        }
        return collection;
    }

    @Override // defpackage.llh
    public Collection t() {
        Collection collection = this.d;
        if (collection == null) {
            Collection h = h();
            this.d = h;
            return h;
        }
        return collection;
    }

    public final String toString() {
        return u().toString();
    }

    @Override // defpackage.llh
    public Map u() {
        Map map = this.e;
        if (map == null) {
            Map l = l();
            this.e = l;
            return l;
        }
        return map;
    }

    @Override // defpackage.llh
    public Set v() {
        Set set = this.b;
        if (set == null) {
            Set m = m();
            this.b = m;
            return m;
        }
        return set;
    }

    @Override // defpackage.llh
    public final boolean w(Object obj, Object obj2) {
        Collection collection = (Collection) u().get(obj);
        if (collection != null && collection.contains(obj2)) {
            return true;
        }
        return false;
    }

    public boolean x(Object obj) {
        for (Collection collection : u().values()) {
            if (collection.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.llh
    public boolean y(Object obj, Object obj2) {
        Collection collection = (Collection) u().get(obj);
        if (collection != null && collection.remove(obj2)) {
            return true;
        }
        return false;
    }

    @Override // defpackage.llh
    public void z(Object obj, Iterable iterable) {
        hgz.at(iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (!collection.isEmpty()) {
                b(obj).addAll(collection);
                return;
            }
            return;
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            hie.X(b(obj), it);
        }
    }
}
