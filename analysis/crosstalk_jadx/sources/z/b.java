package z;

import android.util.Size;
import z.o;
/* loaded from: classes.dex */
final class b extends o.b {

    /* renamed from: c  reason: collision with root package name */
    private final Size f16511c;

    /* renamed from: d  reason: collision with root package name */
    private final int f16512d;

    /* renamed from: e  reason: collision with root package name */
    private final int f16513e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f16514f;

    /* renamed from: g  reason: collision with root package name */
    private final x.o0 f16515g;

    /* renamed from: h  reason: collision with root package name */
    private final h0.v<f0> f16516h;

    /* renamed from: i  reason: collision with root package name */
    private final h0.v<x.j0> f16517i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Size size, int i10, int i11, boolean z9, x.o0 o0Var, h0.v<f0> vVar, h0.v<x.j0> vVar2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f16511c = size;
        this.f16512d = i10;
        this.f16513e = i11;
        this.f16514f = z9;
        this.f16515g = o0Var;
        if (vVar == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f16516h = vVar;
        if (vVar2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.f16517i = vVar2;
    }

    @Override // z.o.b
    h0.v<x.j0> b() {
        return this.f16517i;
    }

    @Override // z.o.b
    x.o0 c() {
        return this.f16515g;
    }

    @Override // z.o.b
    int d() {
        return this.f16512d;
    }

    @Override // z.o.b
    int e() {
        return this.f16513e;
    }

    public boolean equals(Object obj) {
        x.o0 o0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof o.b) {
            o.b bVar = (o.b) obj;
            return this.f16511c.equals(bVar.g()) && this.f16512d == bVar.d() && this.f16513e == bVar.e() && this.f16514f == bVar.i() && ((o0Var = this.f16515g) != null ? o0Var.equals(bVar.c()) : bVar.c() == null) && this.f16516h.equals(bVar.f()) && this.f16517i.equals(bVar.b());
        }
        return false;
    }

    @Override // z.o.b
    h0.v<f0> f() {
        return this.f16516h;
    }

    @Override // z.o.b
    Size g() {
        return this.f16511c;
    }

    public int hashCode() {
        int hashCode = (((((((this.f16511c.hashCode() ^ 1000003) * 1000003) ^ this.f16512d) * 1000003) ^ this.f16513e) * 1000003) ^ (this.f16514f ? 1231 : 1237)) * 1000003;
        x.o0 o0Var = this.f16515g;
        return ((((hashCode ^ (o0Var == null ? 0 : o0Var.hashCode())) * 1000003) ^ this.f16516h.hashCode()) * 1000003) ^ this.f16517i.hashCode();
    }

    @Override // z.o.b
    boolean i() {
        return this.f16514f;
    }

    public String toString() {
        return "In{size=" + this.f16511c + ", inputFormat=" + this.f16512d + ", outputFormat=" + this.f16513e + ", virtualCamera=" + this.f16514f + ", imageReaderProxyProvider=" + this.f16515g + ", requestEdge=" + this.f16516h + ", errorEdge=" + this.f16517i + "}";
    }
}
