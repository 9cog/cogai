package h0;

import androidx.concurrent.futures.c;
import h0.u;
/* loaded from: classes.dex */
final class a extends u.b {

    /* renamed from: a  reason: collision with root package name */
    private final int f9384a;

    /* renamed from: b  reason: collision with root package name */
    private final int f9385b;

    /* renamed from: c  reason: collision with root package name */
    private final c.a<Void> f9386c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i10, int i11, c.a<Void> aVar) {
        this.f9384a = i10;
        this.f9385b = i11;
        if (aVar == null) {
            throw new NullPointerException("Null completer");
        }
        this.f9386c = aVar;
    }

    @Override // h0.u.b
    c.a<Void> a() {
        return this.f9386c;
    }

    @Override // h0.u.b
    int b() {
        return this.f9384a;
    }

    @Override // h0.u.b
    int c() {
        return this.f9385b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u.b) {
            u.b bVar = (u.b) obj;
            return this.f9384a == bVar.b() && this.f9385b == bVar.c() && this.f9386c.equals(bVar.a());
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f9384a ^ 1000003) * 1000003) ^ this.f9385b) * 1000003) ^ this.f9386c.hashCode();
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f9384a + ", rotationDegrees=" + this.f9385b + ", completer=" + this.f9386c + "}";
    }
}
