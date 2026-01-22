package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lik  reason: default package */
/* loaded from: classes.dex */
final class lik implements Iterator {
    boolean a = true;
    final /* synthetic */ Iterator b;

    public lik(Iterator it) {
        this.b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.b.next();
        this.a = false;
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        hgz.R(!this.a);
        this.b.remove();
    }
}
