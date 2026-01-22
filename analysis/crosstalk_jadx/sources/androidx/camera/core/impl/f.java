package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
/* loaded from: classes.dex */
final class f extends y1 {

    /* renamed from: a  reason: collision with root package name */
    private final Surface f2283a;

    /* renamed from: b  reason: collision with root package name */
    private final Size f2284b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2285c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Surface surface, Size size, int i10) {
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f2283a = surface;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f2284b = size;
        this.f2285c = i10;
    }

    @Override // androidx.camera.core.impl.y1
    public int b() {
        return this.f2285c;
    }

    @Override // androidx.camera.core.impl.y1
    public Size c() {
        return this.f2284b;
    }

    @Override // androidx.camera.core.impl.y1
    public Surface d() {
        return this.f2283a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y1) {
            y1 y1Var = (y1) obj;
            return this.f2283a.equals(y1Var.d()) && this.f2284b.equals(y1Var.c()) && this.f2285c == y1Var.b();
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f2283a.hashCode() ^ 1000003) * 1000003) ^ this.f2284b.hashCode()) * 1000003) ^ this.f2285c;
    }

    public String toString() {
        return "OutputSurface{surface=" + this.f2283a + ", size=" + this.f2284b + ", imageFormat=" + this.f2285c + "}";
    }
}
