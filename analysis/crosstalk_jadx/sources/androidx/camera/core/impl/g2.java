package androidx.camera.core.impl;

import androidx.lifecycle.LiveData;
/* loaded from: classes.dex */
public class g2 extends g1 {

    /* renamed from: b  reason: collision with root package name */
    private final f0 f2301b;

    /* renamed from: c  reason: collision with root package name */
    private final f2 f2302c;

    public g2(f0 f0Var, f2 f2Var) {
        super(f0Var);
        this.f2301b = f0Var;
        this.f2302c = f2Var;
    }

    @Override // x.p
    public LiveData<Integer> c() {
        return !this.f2302c.l(6) ? new androidx.lifecycle.r(0) : this.f2301b.c();
    }

    @Override // androidx.camera.core.impl.f0
    public f0 d() {
        return this.f2301b;
    }

    @Override // x.p
    public boolean i() {
        if (this.f2302c.l(5)) {
            return this.f2301b.i();
        }
        return false;
    }

    @Override // x.p
    public LiveData<x.n1> l() {
        return !this.f2302c.l(0) ? new androidx.lifecycle.r(c0.f.e(1.0f, 1.0f, 1.0f, 0.0f)) : this.f2301b.l();
    }
}
