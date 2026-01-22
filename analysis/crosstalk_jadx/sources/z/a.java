package z;

import android.graphics.Bitmap;
import z.h;
/* loaded from: classes.dex */
final class a extends h.a {

    /* renamed from: a  reason: collision with root package name */
    private final h0.c0<Bitmap> f16507a;

    /* renamed from: b  reason: collision with root package name */
    private final int f16508b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(h0.c0<Bitmap> c0Var, int i10) {
        if (c0Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.f16507a = c0Var;
        this.f16508b = i10;
    }

    @Override // z.h.a
    int a() {
        return this.f16508b;
    }

    @Override // z.h.a
    h0.c0<Bitmap> b() {
        return this.f16507a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h.a) {
            h.a aVar = (h.a) obj;
            return this.f16507a.equals(aVar.b()) && this.f16508b == aVar.a();
        }
        return false;
    }

    public int hashCode() {
        return ((this.f16507a.hashCode() ^ 1000003) * 1000003) ^ this.f16508b;
    }

    public String toString() {
        return "In{packet=" + this.f16507a + ", jpegQuality=" + this.f16508b + "}";
    }
}
