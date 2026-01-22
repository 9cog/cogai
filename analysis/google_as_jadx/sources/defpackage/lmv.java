package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: lmv  reason: default package */
/* loaded from: classes.dex */
public final class lmv extends lmx {
    final /* synthetic */ Set a;
    final /* synthetic */ Set b;

    public lmv(Set set, Set set2) {
        this.a = set;
        this.b = set2;
    }

    @Override // defpackage.lmx
    public final int a() {
        return c(this.a);
    }

    @Override // defpackage.lmx, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: b */
    public final lnq iterator() {
        return new lmu(this.a, this.b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (this.a.contains(obj) && !this.b.contains(obj)) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.b.containsAll(this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = 0;
        for (Object obj : this.a) {
            if (!this.b.contains(obj)) {
                i++;
            }
        }
        return i;
    }
}
