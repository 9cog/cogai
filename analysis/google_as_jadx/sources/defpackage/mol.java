package defpackage;

import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: mol  reason: default package */
/* loaded from: classes.dex */
final class mol implements Iterator {
    final /* synthetic */ mon a;
    private final Iterator b;

    public mol(mon monVar, Iterator it) {
        this.a = monVar;
        this.b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new mok(this.a, (Map.Entry) this.b.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.b.remove();
    }
}
