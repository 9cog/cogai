package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lll  reason: default package */
/* loaded from: classes.dex */
final class lll extends ldp {
    final llh a;

    public lll(llh llhVar) {
        this.a = llhVar;
    }

    @Override // defpackage.lln
    public final int a(Object obj) {
        Collection collection = (Collection) hie.H(this.a.u(), obj);
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Override // defpackage.ldp
    public final int b() {
        return this.a.u().size();
    }

    @Override // defpackage.ldp
    public final Iterator c() {
        return new llk(this.a.u().entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.a.n();
    }

    @Override // defpackage.ldp, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.a.p(obj);
    }

    @Override // defpackage.ldp, defpackage.lln
    public final int d(Object obj, int i) {
        hgz.S(i, "occurrences");
        if (i == 0) {
            return a(obj);
        }
        Collection collection = (Collection) hie.H(this.a.u(), obj);
        if (collection == null) {
            return 0;
        }
        int size = collection.size();
        if (i >= size) {
            collection.clear();
        } else {
            Iterator it = collection.iterator();
            for (int i2 = 0; i2 < i; i2++) {
                it.next();
                it.remove();
            }
        }
        return size;
    }

    @Override // defpackage.ldp, defpackage.lln
    public final Set e() {
        return this.a.v();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new lks(this.a.s().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.lln
    public final int size() {
        return this.a.e();
    }
}
