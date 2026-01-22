package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ldc  reason: default package */
/* loaded from: classes.dex */
final class ldc extends lky {
    final /* synthetic */ ldj a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ldc(ldj ldjVar, Map map) {
        super(map);
        this.a = ldjVar;
    }

    @Override // defpackage.lky, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        hie.W(iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.b.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this != obj && !this.b.keySet().equals(obj)) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.b.keySet().hashCode();
    }

    @Override // defpackage.lky, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ldb(this, this.b.entrySet().iterator());
    }

    @Override // defpackage.lky, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Collection collection = (Collection) this.b.remove(obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.a.b -= size;
            if (size > 0) {
                return true;
            }
            return false;
        }
        return false;
    }
}
