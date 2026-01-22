package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: lmr  reason: default package */
/* loaded from: classes.dex */
public final class lmr extends lmx {
    final /* synthetic */ Set a;
    final /* synthetic */ Set b;

    public lmr(Set set, Set set2) {
        this.a = set;
        this.b = set2;
    }

    @Override // defpackage.lmx
    public final int a() {
        return c(this.a) + c(this.b);
    }

    @Override // defpackage.lmx, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: b */
    public final lnq iterator() {
        return new lmq(this.a, this.b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!this.a.contains(obj) && !this.b.contains(obj)) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        if (this.a.isEmpty() && this.b.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int size = this.a.size();
        lnq it = ((lmi) this.b).iterator();
        while (it.hasNext()) {
            if (!this.a.contains(it.next())) {
                size++;
            }
        }
        return size;
    }
}
