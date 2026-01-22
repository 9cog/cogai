package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: mqy  reason: default package */
/* loaded from: classes.dex */
public final class mqy implements Iterator, ogz {
    private final /* synthetic */ Iterator a;

    public mqy(Iterator it) {
        ogo.e(it, "delegate");
        this.a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.b();
    }
}
