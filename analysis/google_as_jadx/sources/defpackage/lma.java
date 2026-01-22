package defpackage;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lma  reason: default package */
/* loaded from: classes.dex */
public final class lma extends let {
    private static final long serialVersionUID = 0;
    private final llu d;

    public lma(llu lluVar, lfi lfiVar) {
        super(lfiVar);
        this.d = lluVar;
    }

    public static boolean T(Comparable comparable, Comparable comparable2) {
        if (comparable2 != null && llu.b(comparable, comparable2) == 0) {
            return true;
        }
        return false;
    }

    private final let U(llu lluVar) {
        if (this.d.g(lluVar)) {
            return let.a(this.d.e(lluVar), this.a);
        }
        return new lfk(this.a);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // defpackage.lhz
    public final lgq D() {
        boolean z = this.a.b;
        return new lly(this);
    }

    @Override // defpackage.lif, java.util.SortedSet
    /* renamed from: R */
    public final Comparable first() {
        return (Comparable) Objects.requireNonNull(this.d.b.e(this.a));
    }

    @Override // defpackage.lif, java.util.SortedSet
    /* renamed from: S */
    public final Comparable last() {
        return (Comparable) Objects.requireNonNull(this.d.c.d(this.a));
    }

    @Override // defpackage.lif, java.util.NavigableSet
    /* renamed from: bq */
    public final lnq descendingIterator() {
        return new llx(this, last());
    }

    @Override // defpackage.lif, defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public final lnq iterator() {
        return new llw(this, first());
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return false;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return this.d.a((Comparable) obj);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        for (Object obj : collection) {
            if (!contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.let, defpackage.lif
    /* renamed from: d */
    public final let n(Comparable comparable, boolean z) {
        llu lluVar;
        ldx a = ldx.a(z);
        llu lluVar2 = llu.a;
        int ordinal = a.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                lluVar = llu.d(comparable);
            } else {
                throw new AssertionError();
            }
        } else {
            lluVar = new llu(lew.a, new lex(comparable));
        }
        return U(lluVar);
    }

    @Override // defpackage.lhz, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lma) {
            lma lmaVar = (lma) obj;
            if (this.a.equals(lmaVar.a)) {
                if (first().equals(lmaVar.first()) && last().equals(lmaVar.last())) {
                    return true;
                }
                return false;
            }
        }
        return super.equals(obj);
    }

    @Override // defpackage.let, defpackage.lif
    /* renamed from: g */
    public final let q(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        ley lexVar;
        ley levVar;
        if (comparable.compareTo(comparable2) == 0 && !z && !z2) {
            return new lfk(this.a);
        }
        ldx a = ldx.a(z);
        ldx a2 = ldx.a(z2);
        llu lluVar = llu.a;
        hgz.at(a);
        hgz.at(a2);
        if (a == ldx.OPEN) {
            lexVar = new lev(comparable);
        } else {
            lexVar = new lex(comparable);
        }
        if (a2 == ldx.OPEN) {
            levVar = new lex(comparable2);
        } else {
            levVar = new lev(comparable2);
        }
        return U(new llu(lexVar, levVar));
    }

    @Override // defpackage.lhz, java.util.Collection, java.util.Set
    public final int hashCode() {
        return hie.q(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return false;
    }

    @Override // defpackage.let, defpackage.lif
    /* renamed from: j */
    public final let t(Comparable comparable, boolean z) {
        llu lluVar;
        ldx a = ldx.a(z);
        llu lluVar2 = llu.a;
        int ordinal = a.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                lluVar = llu.c(comparable);
            } else {
                throw new AssertionError();
            }
        } else {
            lluVar = new llu(new lev(comparable), leu.a);
        }
        return U(lluVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        long intValue = ((Integer) last()).intValue() - ((Integer) first()).intValue();
        if (intValue >= 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return ((int) intValue) + 1;
    }

    @Override // defpackage.let
    public final llu u() {
        ldx ldxVar = ldx.CLOSED;
        return new llu(this.d.b.b(ldxVar, this.a), this.d.c.c(ldxVar, this.a));
    }

    @Override // defpackage.let, defpackage.lif, defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return new llz(this.d, this.a);
    }
}
