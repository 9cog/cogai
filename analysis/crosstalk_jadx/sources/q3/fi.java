package q3;
/* loaded from: classes.dex */
final class fi extends hi {

    /* renamed from: a  reason: collision with root package name */
    private final float f13058a;

    /* renamed from: b  reason: collision with root package name */
    private final float f13059b;

    /* renamed from: c  reason: collision with root package name */
    private final float f13060c;

    /* renamed from: d  reason: collision with root package name */
    private final float f13061d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public fi(float f10, float f11, float f12, float f13, float f14) {
        this.f13058a = f10;
        this.f13059b = f11;
        this.f13060c = f12;
        this.f13061d = f13;
    }

    @Override // q3.hi
    final float a() {
        return 0.0f;
    }

    @Override // q3.hi
    final float b() {
        return this.f13060c;
    }

    @Override // q3.hi
    final float c() {
        return this.f13058a;
    }

    @Override // q3.hi
    final float d() {
        return this.f13061d;
    }

    @Override // q3.hi
    final float e() {
        return this.f13059b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hi) {
            hi hiVar = (hi) obj;
            if (Float.floatToIntBits(this.f13058a) == Float.floatToIntBits(hiVar.c()) && Float.floatToIntBits(this.f13059b) == Float.floatToIntBits(hiVar.e()) && Float.floatToIntBits(this.f13060c) == Float.floatToIntBits(hiVar.b()) && Float.floatToIntBits(this.f13061d) == Float.floatToIntBits(hiVar.d())) {
                int floatToIntBits = Float.floatToIntBits(0.0f);
                hiVar.a();
                if (floatToIntBits == Float.floatToIntBits(0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((Float.floatToIntBits(this.f13058a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f13059b)) * 1000003) ^ Float.floatToIntBits(this.f13060c)) * 1000003) ^ Float.floatToIntBits(this.f13061d)) * 1000003) ^ Float.floatToIntBits(0.0f);
    }

    public final String toString() {
        float f10 = this.f13058a;
        float f11 = this.f13059b;
        float f12 = this.f13060c;
        float f13 = this.f13061d;
        return "PredictedArea{xMin=" + f10 + ", yMin=" + f11 + ", xMax=" + f12 + ", yMax=" + f13 + ", confidenceScore=0.0}";
    }
}
