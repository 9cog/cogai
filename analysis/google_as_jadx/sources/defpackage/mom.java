package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: mom  reason: default package */
/* loaded from: classes.dex */
final class mom extends AbstractSet {
    final /* synthetic */ mon a;
    private final Set b;

    public mom(mon monVar, Set set) {
        this.a = monVar;
        this.b = set;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new mol(this.a, this.b.iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.b.size();
    }
}
