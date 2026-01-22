package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: pn  reason: default package */
/* loaded from: classes.dex */
final class pn extends AbstractSet {
    final /* synthetic */ pt a;

    public pn(pt ptVar) {
        this.a = ptVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new pq(this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.f;
    }
}
