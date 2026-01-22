package defpackage;

import java.io.Serializable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ley  reason: default package */
/* loaded from: classes.dex */
public abstract class ley implements Comparable, Serializable {
    private static final long serialVersionUID = 0;
    final Comparable b;

    public ley(Comparable comparable) {
        this.b = comparable;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(ley leyVar) {
        if (leyVar != lew.a) {
            if (leyVar == leu.a) {
                return -1;
            }
            int b = llu.b(this.b, leyVar.b);
            if (b != 0) {
                return b;
            }
            return Boolean.compare(this instanceof lev, leyVar instanceof lev);
        }
        return 1;
    }

    public abstract ley b(ldx ldxVar, lfi lfiVar);

    public abstract ley c(ldx ldxVar, lfi lfiVar);

    public abstract Comparable d(lfi lfiVar);

    public abstract Comparable e(lfi lfiVar);

    public final boolean equals(Object obj) {
        if (obj instanceof ley) {
            try {
                if (compareTo((ley) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract void f(StringBuilder sb);

    public abstract void g(StringBuilder sb);

    public abstract boolean h(Comparable comparable);

    public abstract int hashCode();
}
