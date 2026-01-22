package androidx.camera.camera2.internal;
/* loaded from: classes.dex */
class u3 implements x.n1 {

    /* renamed from: a  reason: collision with root package name */
    private float f2109a;

    /* renamed from: b  reason: collision with root package name */
    private final float f2110b;

    /* renamed from: c  reason: collision with root package name */
    private final float f2111c;

    /* renamed from: d  reason: collision with root package name */
    private float f2112d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u3(float f10, float f11) {
        this.f2110b = f10;
        this.f2111c = f11;
    }

    private float e(float f10) {
        float f11 = this.f2110b;
        float f12 = this.f2111c;
        if (f11 == f12) {
            return 0.0f;
        }
        if (f10 == f11) {
            return 1.0f;
        }
        if (f10 == f12) {
            return 0.0f;
        }
        float f13 = 1.0f / f12;
        return ((1.0f / f10) - f13) / ((1.0f / f11) - f13);
    }

    private float f(float f10) {
        if (f10 == 1.0f) {
            return this.f2110b;
        }
        if (f10 == 0.0f) {
            return this.f2111c;
        }
        float f11 = this.f2110b;
        float f12 = this.f2111c;
        double d10 = 1.0f / f12;
        return (float) u0.a.a(1.0d / (d10 + (((1.0f / f11) - d10) * f10)), f12, f11);
    }

    @Override // x.n1
    public float a() {
        return this.f2110b;
    }

    @Override // x.n1
    public float b() {
        return this.f2111c;
    }

    @Override // x.n1
    public float c() {
        return this.f2109a;
    }

    @Override // x.n1
    public float d() {
        return this.f2112d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(float f10) {
        if (f10 <= 1.0f && f10 >= 0.0f) {
            this.f2112d = f10;
            this.f2109a = f(f10);
            return;
        }
        throw new IllegalArgumentException("Requested linearZoom " + f10 + " is not within valid range [0..1]");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(float f10) {
        if (f10 <= this.f2110b && f10 >= this.f2111c) {
            this.f2109a = f10;
            this.f2112d = e(f10);
            return;
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + this.f2111c + " , " + this.f2110b + "]");
    }
}
