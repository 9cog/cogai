package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lev  reason: default package */
/* loaded from: classes.dex */
public final class lev extends ley {
    private static final long serialVersionUID = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lev(Comparable comparable) {
        super(comparable);
        hgz.at(comparable);
    }

    @Override // defpackage.ley
    public final ley b(ldx ldxVar, lfi lfiVar) {
        int ordinal = ldxVar.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                Comparable a = lfiVar.a(this.b);
                if (a == null) {
                    return lew.a;
                }
                return new lex(a);
            }
            throw new AssertionError();
        }
        return this;
    }

    @Override // defpackage.ley
    public final ley c(ldx ldxVar, lfi lfiVar) {
        int ordinal = ldxVar.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return this;
            }
            throw new AssertionError();
        }
        Comparable a = lfiVar.a(this.b);
        if (a == null) {
            return leu.a;
        }
        return new lex(a);
    }

    @Override // defpackage.ley
    public final Comparable d(lfi lfiVar) {
        return this.b;
    }

    @Override // defpackage.ley
    public final Comparable e(lfi lfiVar) {
        return lfiVar.a(this.b);
    }

    @Override // defpackage.ley
    public final void f(StringBuilder sb) {
        sb.append('(');
        sb.append(this.b);
    }

    @Override // defpackage.ley
    public final void g(StringBuilder sb) {
        sb.append(this.b);
        sb.append(']');
    }

    @Override // defpackage.ley
    public final boolean h(Comparable comparable) {
        if (llu.b(this.b, comparable) < 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ley
    public final int hashCode() {
        return ~this.b.hashCode();
    }

    public final String toString() {
        String obj = this.b.toString();
        return "/" + obj + "\\";
    }
}
