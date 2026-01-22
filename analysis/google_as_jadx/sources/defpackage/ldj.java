package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ldj  reason: default package */
/* loaded from: classes.dex */
public abstract class ldj extends ldo implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;
    public transient Map a;
    public transient int b;

    /* JADX INFO: Access modifiers changed from: protected */
    public ldj(Map map) {
        hgz.aa(map.isEmpty());
        this.a = map;
    }

    public abstract Collection a();

    @Override // defpackage.llh
    public Collection b(Object obj) {
        Collection collection = (Collection) this.a.get(obj);
        if (collection == null) {
            collection = a();
        }
        return c(obj, collection);
    }

    public Collection c(Object obj, Collection collection) {
        throw null;
    }

    @Override // defpackage.llh
    public final int e() {
        return this.b;
    }

    @Override // defpackage.ldo
    public final lln f() {
        return new lll(this);
    }

    @Override // defpackage.ldo
    public final Collection g() {
        if (this instanceof lmp) {
            return new ldm(this);
        }
        return new lli(this);
    }

    @Override // defpackage.ldo
    public final Collection h() {
        return new ldn(this);
    }

    @Override // defpackage.ldo
    public final Iterator i() {
        return new lcw(this);
    }

    @Override // defpackage.ldo
    public final Iterator j() {
        return new lcv(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List k(Object obj, List list, ldf ldfVar) {
        if (list instanceof RandomAccess) {
            return new ldd(this, obj, list, ldfVar);
        }
        return new ldh(this, obj, list, ldfVar);
    }

    @Override // defpackage.ldo
    public final Map l() {
        return new lcz(this, this.a);
    }

    @Override // defpackage.ldo
    public final Set m() {
        return new ldc(this, this.a);
    }

    @Override // defpackage.llh
    public final void n() {
        for (Collection collection : this.a.values()) {
            collection.clear();
        }
        this.a.clear();
        this.b = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void o(Map map) {
        this.a = map;
        this.b = 0;
        for (Collection collection : map.values()) {
            hgz.aa(!collection.isEmpty());
            this.b += collection.size();
        }
    }

    @Override // defpackage.llh
    public final boolean p(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override // defpackage.ldo, defpackage.llh
    public final void q(Object obj, Object obj2) {
        Collection collection = (Collection) this.a.get(obj);
        if (collection == null) {
            Collection a = a();
            if (a.add(obj2)) {
                this.b++;
                this.a.put(obj, a);
                return;
            }
            throw new AssertionError("New Collection violated the Collection spec");
        } else if (collection.add(obj2)) {
            this.b++;
        }
    }
}
