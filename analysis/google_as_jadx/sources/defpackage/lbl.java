package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lbl  reason: default package */
/* loaded from: classes.dex */
final class lbl extends lav {
    final /* synthetic */ lco b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lbl(lco lcoVar) {
        super(lcoVar);
        this.b = lcoVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.b.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new lbk(this.b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (this.b.remove(obj) != null) {
            return true;
        }
        return false;
    }
}
