package z;

import androidx.camera.core.n;
import z.t;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e extends t.a {

    /* renamed from: a  reason: collision with root package name */
    private final h0.c0<byte[]> f16530a;

    /* renamed from: b  reason: collision with root package name */
    private final n.g f16531b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(h0.c0<byte[]> c0Var, n.g gVar) {
        if (c0Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.f16530a = c0Var;
        if (gVar == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.f16531b = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // z.t.a
    public n.g a() {
        return this.f16531b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // z.t.a
    public h0.c0<byte[]> b() {
        return this.f16530a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t.a) {
            t.a aVar = (t.a) obj;
            return this.f16530a.equals(aVar.b()) && this.f16531b.equals(aVar.a());
        }
        return false;
    }

    public int hashCode() {
        return ((this.f16530a.hashCode() ^ 1000003) * 1000003) ^ this.f16531b.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.f16530a + ", outputFileOptions=" + this.f16531b + "}";
    }
}
