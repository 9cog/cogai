package defpackage;

import java.util.AbstractSet;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ksh  reason: default package */
/* loaded from: classes.dex */
public final class ksh extends AbstractSet {
    final /* synthetic */ ksi a;

    public ksh(ksi ksiVar) {
        this.a = ksiVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: a */
    public final ksg iterator() {
        return new ksg(this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        for (String str : this.a.b.b) {
            this.a.b.c(str).e(this.a.a, null);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        for (String str : this.a.b.b) {
            if (this.a.b.c(str).d(this.a.a) != null) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = 0;
        for (String str : this.a.b.b) {
            if (this.a.b.c(str).d(this.a.a) != null) {
                i++;
            }
        }
        return i;
    }
}
