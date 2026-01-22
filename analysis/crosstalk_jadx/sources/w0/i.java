package w0;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final float f15831a;

    /* renamed from: b  reason: collision with root package name */
    private final float f15832b;

    public i(float f10, float f11) {
        this.f15831a = h.d(f10, "width");
        this.f15832b = h.d(f11, "height");
    }

    public float a() {
        return this.f15832b;
    }

    public float b() {
        return this.f15831a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            return iVar.f15831a == this.f15831a && iVar.f15832b == this.f15832b;
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f15831a) ^ Float.floatToIntBits(this.f15832b);
    }

    public String toString() {
        return this.f15831a + "x" + this.f15832b;
    }
}
