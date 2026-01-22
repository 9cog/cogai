package z;

import z.e0;
/* loaded from: classes.dex */
final class f extends e0.a {

    /* renamed from: a  reason: collision with root package name */
    private final h0.v<e0.b> f16545a;

    /* renamed from: b  reason: collision with root package name */
    private final int f16546b;

    /* renamed from: c  reason: collision with root package name */
    private final int f16547c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(h0.v<e0.b> vVar, int i10, int i11) {
        if (vVar == null) {
            throw new NullPointerException("Null edge");
        }
        this.f16545a = vVar;
        this.f16546b = i10;
        this.f16547c = i11;
    }

    @Override // z.e0.a
    h0.v<e0.b> a() {
        return this.f16545a;
    }

    @Override // z.e0.a
    int b() {
        return this.f16546b;
    }

    @Override // z.e0.a
    int c() {
        return this.f16547c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e0.a) {
            e0.a aVar = (e0.a) obj;
            return this.f16545a.equals(aVar.a()) && this.f16546b == aVar.b() && this.f16547c == aVar.c();
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f16545a.hashCode() ^ 1000003) * 1000003) ^ this.f16546b) * 1000003) ^ this.f16547c;
    }

    public String toString() {
        return "In{edge=" + this.f16545a + ", inputFormat=" + this.f16546b + ", outputFormat=" + this.f16547c + "}";
    }
}
