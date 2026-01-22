package com.google.android.material.bottomappbar;

import r4.f;
import r4.m;
/* loaded from: classes.dex */
public class b extends f implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    private float f7183e;

    /* renamed from: f  reason: collision with root package name */
    private float f7184f;

    /* renamed from: g  reason: collision with root package name */
    private float f7185g;

    /* renamed from: h  reason: collision with root package name */
    private float f7186h;

    /* renamed from: i  reason: collision with root package name */
    private float f7187i;

    /* renamed from: j  reason: collision with root package name */
    private float f7188j;

    @Override // r4.f
    public void d(float f10, float f11, float f12, m mVar) {
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21 = this.f7185g;
        if (f21 == 0.0f) {
            mVar.m(f10, 0.0f);
            return;
        }
        float f22 = ((this.f7184f * 2.0f) + f21) / 2.0f;
        float f23 = f12 * this.f7183e;
        float f24 = f11 + this.f7187i;
        float f25 = (this.f7186h * f12) + ((1.0f - f12) * f22);
        if (f25 / f22 >= 1.0f) {
            mVar.m(f10, 0.0f);
            return;
        }
        float f26 = this.f7188j;
        float f27 = f26 * f12;
        boolean z9 = f26 == -1.0f || Math.abs((f26 * 2.0f) - f21) < 0.1f;
        if (z9) {
            f13 = f25;
            f14 = 0.0f;
        } else {
            f14 = 1.75f;
            f13 = 0.0f;
        }
        float f28 = f22 + f23;
        float f29 = f13 + f23;
        float sqrt = (float) Math.sqrt((f28 * f28) - (f29 * f29));
        float f30 = f24 - sqrt;
        float f31 = f24 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f29));
        float f32 = (90.0f - degrees) + f14;
        mVar.m(f30, 0.0f);
        float f33 = f23 * 2.0f;
        mVar.a(f30 - f23, 0.0f, f30 + f23, f33, 270.0f, degrees);
        if (z9) {
            f16 = f24 - f22;
            f17 = (-f22) - f13;
            f15 = f24 + f22;
            f18 = f22 - f13;
            f19 = 180.0f - f32;
            f20 = (f32 * 2.0f) - 180.0f;
        } else {
            float f34 = this.f7184f;
            float f35 = f27 * 2.0f;
            float f36 = f24 - f22;
            mVar.a(f36, -(f27 + f34), f36 + f34 + f35, f34 + f27, 180.0f - f32, ((f32 * 2.0f) - 180.0f) / 2.0f);
            f15 = f24 + f22;
            float f37 = this.f7184f;
            mVar.m(f15 - ((f37 / 2.0f) + f27), f37 + f27);
            float f38 = this.f7184f;
            f16 = f15 - (f35 + f38);
            f17 = -(f27 + f38);
            f18 = f38 + f27;
            f19 = 90.0f;
            f20 = f32 - 90.0f;
        }
        mVar.a(f16, f17, f15, f18, f19, f20);
        mVar.a(f31 - f23, 0.0f, f31 + f23, f33, 270.0f - degrees, degrees);
        mVar.m(f10, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float e() {
        return this.f7186h;
    }

    public float f() {
        return this.f7188j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float h() {
        return this.f7184f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float i() {
        return this.f7183e;
    }

    public float j() {
        return this.f7185g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f7186h = f10;
    }

    public void l(float f10) {
        this.f7188j = f10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(float f10) {
        this.f7184f = f10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(float f10) {
        this.f7183e = f10;
    }

    public void q(float f10) {
        this.f7185g = f10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(float f10) {
        this.f7187i = f10;
    }
}
