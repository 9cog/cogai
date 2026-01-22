package defpackage;

import j$.util.Objects;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lda  reason: default package */
/* loaded from: classes.dex */
public abstract class lda implements Iterator {
    final Iterator a;
    Object b = null;
    Collection c = null;
    Iterator d = liq.a;
    final /* synthetic */ ldj e;

    public lda(ldj ldjVar) {
        this.e = ldjVar;
        this.a = ldjVar.a.entrySet().iterator();
    }

    public abstract Object a(Object obj, Object obj2);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.a.hasNext() && !this.d.hasNext()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.a.next();
            this.b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.c = collection;
            this.d = collection.iterator();
        }
        return a(this.b, this.d.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.d.remove();
        if (((Collection) Objects.requireNonNull(this.c)).isEmpty()) {
            this.a.remove();
        }
        ldj ldjVar = this.e;
        ldjVar.b--;
    }
}
