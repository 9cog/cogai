package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
/* loaded from: classes.dex */
public final class p1 extends x0 {

    /* renamed from: o  reason: collision with root package name */
    private final Surface f2373o;

    public p1(Surface surface) {
        this.f2373o = surface;
    }

    public p1(Surface surface, Size size, int i10) {
        super(size, i10);
        this.f2373o = surface;
    }

    @Override // androidx.camera.core.impl.x0
    public b5.a<Surface> r() {
        return b0.f.h(this.f2373o);
    }
}
