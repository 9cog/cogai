package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lex  reason: default package */
/* loaded from: classes.dex */
public final class lex extends ley {
    private static final long serialVersionUID = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lex(Comparable comparable) {
        super(comparable);
        hgz.at(comparable);
    }

    @Override // defpackage.ley
    public final ley b(ldx ldxVar, lfi lfiVar) {
        int ordinal = ldxVar.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return this;
            }
            throw new AssertionError();
        }
        Comparable b = lfiVar.b(this.b);
        if (b == null) {
            return lew.a;
        }
        return new lev(b);
    }

    @Override // defpackage.ley
    public final ley c(ldx ldxVar, lfi lfiVar) {
        int ordinal = ldxVar.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                Comparable b = lfiVar.b(this.b);
                if (b == null) {
                    return leu.a;
                }
                return new lev(b);
            }
            throw new AssertionError();
        }
        return this;
    }

    @Override // defpackage.ley
    public final Comparable d(lfi lfiVar) {
        return lfiVar.b(this.b);
    }

    @Override // defpackage.ley
    public final Comparable e(lfi lfiVar) {
        return this.b;
    }

    @Override // defpackage.ley
    public final void f(StringBuilder sb) {
        sb.append('[');
        sb.append(this.b);
    }

    @Override // defpackage.ley
    public final void g(StringBuilder sb) {
        sb.append(this.b);
        sb.append(')');
    }

    @Override // defpackage.ley
    public final boolean h(Comparable comparable) {
        if (llu.b(this.b, comparable) <= 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ley
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        String obj = this.b.toString();
        return "\\" + obj + "/";
    }
}
