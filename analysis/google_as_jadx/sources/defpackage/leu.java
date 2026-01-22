package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: leu  reason: default package */
/* loaded from: classes.dex */
public final class leu extends ley {
    public static final leu a = new leu();
    private static final long serialVersionUID = 0;

    private leu() {
        super("");
    }

    private Object readResolve() {
        return a;
    }

    @Override // defpackage.ley
    public final int a(ley leyVar) {
        if (leyVar == this) {
            return 0;
        }
        return 1;
    }

    @Override // defpackage.ley
    public final ley b(ldx ldxVar, lfi lfiVar) {
        throw new AssertionError("this statement should be unreachable");
    }

    @Override // defpackage.ley
    public final ley c(ldx ldxVar, lfi lfiVar) {
        throw new IllegalStateException();
    }

    @Override // defpackage.ley, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((ley) obj);
    }

    @Override // defpackage.ley
    public final Comparable d(lfi lfiVar) {
        return ((lfh) lfiVar).c();
    }

    @Override // defpackage.ley
    public final Comparable e(lfi lfiVar) {
        throw new AssertionError();
    }

    @Override // defpackage.ley
    public final void f(StringBuilder sb) {
        throw new AssertionError();
    }

    @Override // defpackage.ley
    public final void g(StringBuilder sb) {
        sb.append("+∞)");
    }

    @Override // defpackage.ley
    public final boolean h(Comparable comparable) {
        return false;
    }

    @Override // defpackage.ley
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "+∞";
    }
}
