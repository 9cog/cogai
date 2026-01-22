package c0;
/* loaded from: classes.dex */
final class a extends f {

    /* renamed from: a  reason: collision with root package name */
    private final float f5773a;

    /* renamed from: b  reason: collision with root package name */
    private final float f5774b;

    /* renamed from: c  reason: collision with root package name */
    private final float f5775c;

    /* renamed from: d  reason: collision with root package name */
    private final float f5776d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(float f10, float f11, float f12, float f13) {
        this.f5773a = f10;
        this.f5774b = f11;
        this.f5775c = f12;
        this.f5776d = f13;
    }

    @Override // c0.f, x.n1
    public float a() {
        return this.f5774b;
    }

    @Override // c0.f, x.n1
    public float b() {
        return this.f5775c;
    }

    @Override // c0.f, x.n1
    public float c() {
        return this.f5773a;
    }

    @Override // c0.f, x.n1
    public float d() {
        return this.f5776d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            return Float.floatToIntBits(this.f5773a) == Float.floatToIntBits(fVar.c()) && Float.floatToIntBits(this.f5774b) == Float.floatToIntBits(fVar.a()) && Float.floatToIntBits(this.f5775c) == Float.floatToIntBits(fVar.b()) && Float.floatToIntBits(this.f5776d) == Float.floatToIntBits(fVar.d());
        }
        return false;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f5773a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f5774b)) * 1000003) ^ Float.floatToIntBits(this.f5775c)) * 1000003) ^ Float.floatToIntBits(this.f5776d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f5773a + ", maxZoomRatio=" + this.f5774b + ", minZoomRatio=" + this.f5775c + ", linearZoom=" + this.f5776d + "}";
    }
}
