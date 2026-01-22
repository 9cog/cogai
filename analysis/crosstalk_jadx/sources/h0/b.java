package h0;

import android.opengl.EGLSurface;
import h0.a0;
/* loaded from: classes.dex */
final class b extends a0.a {

    /* renamed from: a  reason: collision with root package name */
    private final EGLSurface f9409a;

    /* renamed from: b  reason: collision with root package name */
    private final int f9410b;

    /* renamed from: c  reason: collision with root package name */
    private final int f9411c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.f9409a = eGLSurface;
        this.f9410b = i10;
        this.f9411c = i11;
    }

    @Override // h0.a0.a
    EGLSurface a() {
        return this.f9409a;
    }

    @Override // h0.a0.a
    int b() {
        return this.f9411c;
    }

    @Override // h0.a0.a
    int c() {
        return this.f9410b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a0.a) {
            a0.a aVar = (a0.a) obj;
            return this.f9409a.equals(aVar.a()) && this.f9410b == aVar.c() && this.f9411c == aVar.b();
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f9409a.hashCode() ^ 1000003) * 1000003) ^ this.f9410b) * 1000003) ^ this.f9411c;
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f9409a + ", width=" + this.f9410b + ", height=" + this.f9411c + "}";
    }
}
