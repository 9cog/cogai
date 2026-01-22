package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lew  reason: default package */
/* loaded from: classes.dex */
public final class lew extends ley {
    public static final lew a = new lew();
    private static final long serialVersionUID = 0;

    private lew() {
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
        return -1;
    }

    @Override // defpackage.ley
    public final ley b(ldx ldxVar, lfi lfiVar) {
        throw new IllegalStateException();
    }

    @Override // defpackage.ley
    public final ley c(ldx ldxVar, lfi lfiVar) {
        throw new AssertionError("this statement should be unreachable");
    }

    @Override // defpackage.ley, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((ley) obj);
    }

    @Override // defpackage.ley
    public final Comparable d(lfi lfiVar) {
        throw new AssertionError();
    }

    @Override // defpackage.ley
    public final Comparable e(lfi lfiVar) {
        return ((lfh) lfiVar).d();
    }

    @Override // defpackage.ley
    public final void f(StringBuilder sb) {
        sb.append("(-∞");
    }

    @Override // defpackage.ley
    public final void g(StringBuilder sb) {
        throw new AssertionError();
    }

    @Override // defpackage.ley
    public final boolean h(Comparable comparable) {
        return true;
    }

    @Override // defpackage.ley
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "-∞";
    }
}
