package defpackage;

import java.util.Collection;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ldi  reason: default package */
/* loaded from: classes.dex */
final class ldi extends ldf implements Set {
    final /* synthetic */ ldj f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ldi(ldj ldjVar, Object obj, Set set) {
        super(ldjVar, obj, set, null);
        this.f = ldjVar;
    }

    @Override // defpackage.ldf, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean w = hie.w((Set) this.b, collection);
        if (w) {
            int size2 = this.b.size();
            this.f.b += size2 - size;
            c();
        }
        return w;
    }
}
