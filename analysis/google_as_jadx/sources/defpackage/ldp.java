package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ldp  reason: default package */
/* loaded from: classes.dex */
public abstract class ldp extends AbstractCollection implements lln {
    private transient Set a;

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        g();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        hgz.at(collection);
        if (collection instanceof lln) {
            lln llnVar = (lln) collection;
            if (llnVar instanceof ldk) {
                if (((ldk) llnVar).isEmpty()) {
                    return false;
                }
                throw null;
            } else if (llnVar.isEmpty()) {
                return false;
            } else {
                for (llm llmVar : llnVar.f()) {
                    llmVar.b();
                    llmVar.a();
                    g();
                }
                return true;
            }
        } else if (collection.isEmpty()) {
            return false;
        } else {
            return hie.X(this, collection.iterator());
        }
    }

    public abstract int b();

    public abstract Iterator c();

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (a(obj) > 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.lln
    public int d(Object obj, int i) {
        throw null;
    }

    @Override // defpackage.lln
    public Set e() {
        throw null;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return hie.E(this, obj);
    }

    @Override // defpackage.lln
    public final Set f() {
        Set set = this.a;
        if (set == null) {
            llp llpVar = new llp(this);
            this.a = llpVar;
            return llpVar;
        }
        return set;
    }

    @Override // defpackage.lln
    public final void g() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lln
    public final void h(Object obj) {
        hgz.S(0, "count");
        int i = -a(obj);
        if (i > 0) {
            g();
        } else if (i < 0) {
            d(obj, -i);
        }
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return f().hashCode();
    }

    @Override // defpackage.lln
    public final boolean i(Object obj, int i) {
        hgz.S(i, "oldCount");
        hgz.S(0, "newCount");
        if (a(obj) != i) {
            return false;
        }
        h(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return f().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        if (d(obj, 1) > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection instanceof lln) {
            collection = ((lln) collection).e();
        }
        return e().removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        hgz.at(collection);
        if (collection instanceof lln) {
            collection = ((lln) collection).e();
        }
        return e().retainAll(collection);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return f().toString();
    }
}
