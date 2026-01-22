package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lqg  reason: default package */
/* loaded from: classes.dex */
final class lqg extends AbstractSet {
    final /* synthetic */ lqi a;

    public lqg(lqi lqiVar) {
        this.a = lqiVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new lqf(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.b;
    }
}
