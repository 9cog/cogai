package defpackage;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lel  reason: default package */
/* loaded from: classes.dex */
final class lel extends AbstractCollection {
    final /* synthetic */ lem a;

    public lel(lem lemVar) {
        this.a = lemVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        lem lemVar = this.a;
        Map j = lemVar.j();
        if (j != null) {
            return j.values().iterator();
        }
        return new leg(lemVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.a.size();
    }
}
