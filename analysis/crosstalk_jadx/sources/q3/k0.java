package q3;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class k0 extends m0 implements Serializable {

    /* renamed from: g */
    private final transient Map f13210g;

    /* renamed from: h */
    private transient int f13211h;

    public k0(Map map) {
        w.c(map.isEmpty());
        this.f13210g = map;
    }

    public static /* bridge */ /* synthetic */ int i(k0 k0Var) {
        return k0Var.f13211h;
    }

    public static /* bridge */ /* synthetic */ Map l(k0 k0Var) {
        return k0Var.f13210g;
    }

    public static /* bridge */ /* synthetic */ void m(k0 k0Var, int i10) {
        k0Var.f13211h = i10;
    }

    public static /* bridge */ /* synthetic */ void n(k0 k0Var, Object obj) {
        Object obj2;
        try {
            obj2 = k0Var.f13210g.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            k0Var.f13211h -= size;
        }
    }

    @Override // q3.w1
    public final boolean a(Object obj, Object obj2) {
        Collection collection = (Collection) this.f13210g.get(obj);
        if (collection != null) {
            if (collection.add(obj2)) {
                this.f13211h++;
                return true;
            }
            return false;
        }
        Collection g10 = g();
        if (g10.add(obj2)) {
            this.f13211h++;
            this.f13210g.put(obj, g10);
            return true;
        }
        throw new AssertionError("New Collection violated the Collection spec");
    }

    @Override // q3.m0
    final Map e() {
        return new c0(this, this.f13210g);
    }

    @Override // q3.m0
    final Set f() {
        return new e0(this, this.f13210g);
    }

    public abstract Collection g();

    public abstract Collection h(Object obj, Collection collection);

    public final Collection j(Object obj) {
        Collection collection = (Collection) this.f13210g.get(obj);
        if (collection == null) {
            collection = g();
        }
        return h(obj, collection);
    }

    public final List k(Object obj, List list, h0 h0Var) {
        return list instanceof RandomAccess ? new f0(this, obj, list, h0Var) : new j0(this, obj, list, h0Var);
    }

    public final void o() {
        for (Collection collection : this.f13210g.values()) {
            collection.clear();
        }
        this.f13210g.clear();
        this.f13211h = 0;
    }
}
