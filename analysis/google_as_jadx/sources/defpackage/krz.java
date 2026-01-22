package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: krz  reason: default package */
/* loaded from: classes.dex */
final class krz extends AbstractSet {
    final /* synthetic */ ksa a;

    public krz(ksa ksaVar) {
        this.a = ksaVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new kry(this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.a;
    }
}
