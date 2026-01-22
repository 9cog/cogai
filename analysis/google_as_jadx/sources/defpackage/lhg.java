package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lhg  reason: default package */
/* loaded from: classes.dex */
final class lhg extends lgh {
    public final lgy a;

    public lhg(lgy lgyVar) {
        this.a = lgyVar;
    }

    @Override // defpackage.lgh
    public final lnq br() {
        return new lhd(this);
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        throw null;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            lhd lhdVar = new lhd(this);
            while (lhdVar.hasNext()) {
                if (obj.equals(lhdVar.next())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return new lhd(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.a.size();
    }

    @Override // defpackage.lgh
    public final lgq w() {
        return new lhe(this.a.entrySet().w());
    }

    @Override // defpackage.lgh
    public Object writeReplace() {
        return new lhf(this.a);
    }
}
