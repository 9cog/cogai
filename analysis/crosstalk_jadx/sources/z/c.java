package z;

import z.o;
/* loaded from: classes.dex */
final class c extends o.c {

    /* renamed from: a  reason: collision with root package name */
    private final h0.v<androidx.camera.core.o> f16520a;

    /* renamed from: b  reason: collision with root package name */
    private final h0.v<f0> f16521b;

    /* renamed from: c  reason: collision with root package name */
    private final int f16522c;

    /* renamed from: d  reason: collision with root package name */
    private final int f16523d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(h0.v<androidx.camera.core.o> vVar, h0.v<f0> vVar2, int i10, int i11) {
        if (vVar == null) {
            throw new NullPointerException("Null imageEdge");
        }
        this.f16520a = vVar;
        if (vVar2 == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f16521b = vVar2;
        this.f16522c = i10;
        this.f16523d = i11;
    }

    @Override // z.o.c
    h0.v<androidx.camera.core.o> a() {
        return this.f16520a;
    }

    @Override // z.o.c
    int b() {
        return this.f16522c;
    }

    @Override // z.o.c
    int c() {
        return this.f16523d;
    }

    @Override // z.o.c
    h0.v<f0> d() {
        return this.f16521b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o.c) {
            o.c cVar = (o.c) obj;
            return this.f16520a.equals(cVar.a()) && this.f16521b.equals(cVar.d()) && this.f16522c == cVar.b() && this.f16523d == cVar.c();
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f16520a.hashCode() ^ 1000003) * 1000003) ^ this.f16521b.hashCode()) * 1000003) ^ this.f16522c) * 1000003) ^ this.f16523d;
    }

    public String toString() {
        return "Out{imageEdge=" + this.f16520a + ", requestEdge=" + this.f16521b + ", inputFormat=" + this.f16522c + ", outputFormat=" + this.f16523d + "}";
    }
}
