package defpackage;

import j$.util.Objects;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: let  reason: default package */
/* loaded from: classes.dex */
public abstract class let extends lif {
    final lfi a;

    public let(lfi lfiVar) {
        super(llr.a);
        this.a = lfiVar;
    }

    public static let a(llu lluVar, lfi lfiVar) {
        llu e;
        hgz.at(lluVar);
        hgz.at(lfiVar);
        try {
            if (lluVar.b != lew.a) {
                e = lluVar;
            } else {
                e = lluVar.e(llu.c(((lfh) lfiVar).d()));
            }
            if (lluVar.c == leu.a) {
                e = e.e(llu.d(((lfh) lfiVar).c()));
            }
            if (!e.h() && llu.b((Comparable) Objects.requireNonNull(lluVar.b.e(lfiVar)), (Comparable) Objects.requireNonNull(lluVar.c.d(lfiVar))) <= 0) {
                return new lma(e, lfiVar);
            }
            return new lfk(lfiVar);
        } catch (NoSuchElementException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static let v(int i) {
        Integer valueOf = Integer.valueOf(i);
        llu lluVar = llu.a;
        return a(new llu(new lex(0), new lev(valueOf)), lfh.a);
    }

    @Override // defpackage.lif
    /* renamed from: b */
    public final let l(Comparable comparable) {
        hgz.at(comparable);
        return d(comparable, false);
    }

    @Override // defpackage.lif
    /* renamed from: c */
    public final let m(Comparable comparable, boolean z) {
        hgz.at(comparable);
        return d(comparable, z);
    }

    public abstract let d(Comparable comparable, boolean z);

    @Override // defpackage.lif, java.util.NavigableSet, java.util.SortedSet
    /* renamed from: e */
    public final let subSet(Comparable comparable, Comparable comparable2) {
        boolean z;
        hgz.at(comparable);
        hgz.at(comparable2);
        if (this.b.compare(comparable, comparable2) <= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.aa(z);
        return g(comparable, true, comparable2, false);
    }

    @Override // defpackage.lif, java.util.NavigableSet
    /* renamed from: f */
    public final let subSet(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        boolean z3;
        hgz.at(comparable);
        hgz.at(comparable2);
        if (this.b.compare(comparable, comparable2) <= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        hgz.aa(z3);
        return g(comparable, z, comparable2, z2);
    }

    public abstract let g(Comparable comparable, boolean z, Comparable comparable2, boolean z2);

    @Override // defpackage.lif, java.util.NavigableSet, java.util.SortedSet
    /* renamed from: h */
    public final let tailSet(Comparable comparable) {
        hgz.at(comparable);
        return j(comparable, true);
    }

    @Override // defpackage.lif, java.util.NavigableSet
    /* renamed from: i */
    public final let tailSet(Comparable comparable, boolean z) {
        hgz.at(comparable);
        return j(comparable, z);
    }

    public abstract let j(Comparable comparable, boolean z);

    @Override // defpackage.lif
    public lif k() {
        return new lfg(this);
    }

    @Override // defpackage.lif
    public /* bridge */ /* synthetic */ lif n(Object obj, boolean z) {
        throw null;
    }

    @Override // defpackage.lif
    public /* bridge */ /* synthetic */ lif q(Object obj, boolean z, Object obj2, boolean z2) {
        throw null;
    }

    @Override // defpackage.lif
    public /* bridge */ /* synthetic */ lif t(Object obj, boolean z) {
        throw null;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return u().toString();
    }

    public abstract llu u();

    @Override // defpackage.lif, defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }
}
