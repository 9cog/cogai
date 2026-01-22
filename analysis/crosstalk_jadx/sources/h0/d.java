package h0;

import h0.w0;
import java.util.List;
/* loaded from: classes.dex */
final class d extends w0.b {

    /* renamed from: a  reason: collision with root package name */
    private final o0 f9420a;

    /* renamed from: b  reason: collision with root package name */
    private final List<w0.d> f9421b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(o0 o0Var, List<w0.d> list) {
        if (o0Var == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.f9420a = o0Var;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f9421b = list;
    }

    @Override // h0.w0.b
    public List<w0.d> a() {
        return this.f9421b;
    }

    @Override // h0.w0.b
    public o0 b() {
        return this.f9420a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w0.b) {
            w0.b bVar = (w0.b) obj;
            return this.f9420a.equals(bVar.b()) && this.f9421b.equals(bVar.a());
        }
        return false;
    }

    public int hashCode() {
        return ((this.f9420a.hashCode() ^ 1000003) * 1000003) ^ this.f9421b.hashCode();
    }

    public String toString() {
        return "In{surfaceEdge=" + this.f9420a + ", outConfigs=" + this.f9421b + "}";
    }
}
