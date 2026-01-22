package s2;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b extends k {

    /* renamed from: a  reason: collision with root package name */
    private final long f15301a;

    /* renamed from: b  reason: collision with root package name */
    private final k2.o f15302b;

    /* renamed from: c  reason: collision with root package name */
    private final k2.i f15303c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(long j10, k2.o oVar, k2.i iVar) {
        this.f15301a = j10;
        if (oVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f15302b = oVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f15303c = iVar;
    }

    @Override // s2.k
    public k2.i b() {
        return this.f15303c;
    }

    @Override // s2.k
    public long c() {
        return this.f15301a;
    }

    @Override // s2.k
    public k2.o d() {
        return this.f15302b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            return this.f15301a == kVar.c() && this.f15302b.equals(kVar.d()) && this.f15303c.equals(kVar.b());
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f15301a;
        return this.f15303c.hashCode() ^ ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f15302b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f15301a + ", transportContext=" + this.f15302b + ", event=" + this.f15303c + "}";
    }
}
