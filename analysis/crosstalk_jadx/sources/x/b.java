package x;

import x.r;
/* loaded from: classes.dex */
final class b extends r {

    /* renamed from: a  reason: collision with root package name */
    private final r.b f15909a;

    /* renamed from: b  reason: collision with root package name */
    private final r.a f15910b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(r.b bVar, r.a aVar) {
        if (bVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f15909a = bVar;
        this.f15910b = aVar;
    }

    @Override // x.r
    public r.a c() {
        return this.f15910b;
    }

    @Override // x.r
    public r.b d() {
        return this.f15909a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f15909a.equals(rVar.d())) {
                r.a aVar = this.f15910b;
                r.a c10 = rVar.c();
                if (aVar == null) {
                    if (c10 == null) {
                        return true;
                    }
                } else if (aVar.equals(c10)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f15909a.hashCode() ^ 1000003) * 1000003;
        r.a aVar = this.f15910b;
        return hashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "CameraState{type=" + this.f15909a + ", error=" + this.f15910b + "}";
    }
}
