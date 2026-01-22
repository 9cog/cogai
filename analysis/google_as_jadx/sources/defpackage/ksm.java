package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: ksm  reason: default package */
/* loaded from: classes.dex */
final class ksm extends AbstractSet {
    final /* synthetic */ kso a;
    private final ksh b;

    public ksm(kso ksoVar) {
        this.a = ksoVar;
        this.b = new ksh(new ksi(ksoVar, ksoVar.b.a));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.a.clear();
        this.b.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ksl(this.a, this.b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.a.size() + this.b.size();
    }
}
