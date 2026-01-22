package z;

import z.e0;
/* loaded from: classes.dex */
final class g extends e0.b {

    /* renamed from: a  reason: collision with root package name */
    private final f0 f16557a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.camera.core.o f16558b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(f0 f0Var, androidx.camera.core.o oVar) {
        if (f0Var == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.f16557a = f0Var;
        if (oVar == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f16558b = oVar;
    }

    @Override // z.e0.b
    androidx.camera.core.o a() {
        return this.f16558b;
    }

    @Override // z.e0.b
    f0 b() {
        return this.f16557a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e0.b) {
            e0.b bVar = (e0.b) obj;
            return this.f16557a.equals(bVar.b()) && this.f16558b.equals(bVar.a());
        }
        return false;
    }

    public int hashCode() {
        return ((this.f16557a.hashCode() ^ 1000003) * 1000003) ^ this.f16558b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f16557a + ", imageProxy=" + this.f16558b + "}";
    }
}
