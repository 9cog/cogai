package l2;

import l2.g;
/* loaded from: classes.dex */
final class b extends g {

    /* renamed from: a  reason: collision with root package name */
    private final g.a f11555a;

    /* renamed from: b  reason: collision with root package name */
    private final long f11556b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(g.a aVar, long j10) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f11555a = aVar;
        this.f11556b = j10;
    }

    @Override // l2.g
    public long b() {
        return this.f11556b;
    }

    @Override // l2.g
    public g.a c() {
        return this.f11555a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return this.f11555a.equals(gVar.c()) && this.f11556b == gVar.b();
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f11556b;
        return ((this.f11555a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f11555a + ", nextRequestWaitMillis=" + this.f11556b + "}";
    }
}
