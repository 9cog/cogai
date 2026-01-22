package androidx.camera.core.impl;

import androidx.camera.core.impl.m2;
/* loaded from: classes.dex */
final class i extends m2 {

    /* renamed from: a  reason: collision with root package name */
    private final m2.b f2329a;

    /* renamed from: b  reason: collision with root package name */
    private final m2.a f2330b;

    /* renamed from: c  reason: collision with root package name */
    private final long f2331c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(m2.b bVar, m2.a aVar, long j10) {
        if (bVar == null) {
            throw new NullPointerException("Null configType");
        }
        this.f2329a = bVar;
        if (aVar == null) {
            throw new NullPointerException("Null configSize");
        }
        this.f2330b = aVar;
        this.f2331c = j10;
    }

    @Override // androidx.camera.core.impl.m2
    public m2.a c() {
        return this.f2330b;
    }

    @Override // androidx.camera.core.impl.m2
    public m2.b d() {
        return this.f2329a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m2) {
            m2 m2Var = (m2) obj;
            return this.f2329a.equals(m2Var.d()) && this.f2330b.equals(m2Var.c()) && this.f2331c == m2Var.f();
        }
        return false;
    }

    @Override // androidx.camera.core.impl.m2
    public long f() {
        return this.f2331c;
    }

    public int hashCode() {
        long j10 = this.f2331c;
        return ((((this.f2329a.hashCode() ^ 1000003) * 1000003) ^ this.f2330b.hashCode()) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "SurfaceConfig{configType=" + this.f2329a + ", configSize=" + this.f2330b + ", streamUseCase=" + this.f2331c + "}";
    }
}
