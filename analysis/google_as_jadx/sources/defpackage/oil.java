package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: oil  reason: default package */
/* loaded from: classes.dex */
public final class oil implements Iterator, ogz {
    final /* synthetic */ oim a;
    private final Iterator b;

    public oil(oim oimVar) {
        this.a = oimVar;
        this.b = oimVar.a.a();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.a.b.a(this.b.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.b();
    }
}
