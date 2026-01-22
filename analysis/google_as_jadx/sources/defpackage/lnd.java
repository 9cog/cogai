package defpackage;

import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lnd  reason: default package */
/* loaded from: classes.dex */
final class lnd implements Iterator {
    final /* synthetic */ Iterator a;
    final /* synthetic */ lnf b;

    public lnd(lnf lnfVar, Iterator it) {
        this.a = it;
        this.b = lnfVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new lne((Map.Entry) this.a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
        this.b.b();
    }
}
