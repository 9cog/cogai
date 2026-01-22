package q3;
/* loaded from: classes.dex */
public final class bh {

    /* renamed from: a  reason: collision with root package name */
    private final k1 f12873a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ bh(zg zgVar, ah ahVar) {
        k1 k1Var;
        k1Var = zgVar.f14027a;
        this.f12873a = k1Var;
    }

    @r2(zza = 1)
    public final k1 a() {
        return this.f12873a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bh) {
            return b3.q.a(this.f12873a, ((bh) obj).f12873a);
        }
        return false;
    }

    public final int hashCode() {
        return b3.q.b(this.f12873a);
    }
}
