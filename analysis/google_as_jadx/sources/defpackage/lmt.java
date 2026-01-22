package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lmt  reason: default package */
/* loaded from: classes.dex */
public final class lmt extends lmx {
    final /* synthetic */ Set a;
    final /* synthetic */ Set b;

    public lmt(Set set, Set set2) {
        this.a = set;
        this.b = set2;
    }

    @Override // defpackage.lmx
    public final int a() {
        return Math.min(c(this.a), c(this.b));
    }

    @Override // defpackage.lmx, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: b */
    public final lnq iterator() {
        return new lms(this.a, this.b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (this.a.contains(obj) && this.b.contains(obj)) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (this.a.containsAll(collection) && this.b.containsAll(collection)) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return Collections.disjoint(this.b, this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = 0;
        for (Object obj : this.a) {
            if (this.b.contains(obj)) {
                i++;
            }
        }
        return i;
    }
}
