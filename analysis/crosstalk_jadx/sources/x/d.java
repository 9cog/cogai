package x;

import android.graphics.Matrix;
import androidx.camera.core.impl.o2;
/* loaded from: classes.dex */
final class d extends p0 {

    /* renamed from: a  reason: collision with root package name */
    private final o2 f15921a;

    /* renamed from: b  reason: collision with root package name */
    private final long f15922b;

    /* renamed from: c  reason: collision with root package name */
    private final int f15923c;

    /* renamed from: d  reason: collision with root package name */
    private final Matrix f15924d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(o2 o2Var, long j10, int i10, Matrix matrix) {
        if (o2Var == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.f15921a = o2Var;
        this.f15922b = j10;
        this.f15923c = i10;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.f15924d = matrix;
    }

    @Override // x.p0, x.k0
    public o2 a() {
        return this.f15921a;
    }

    @Override // x.p0, x.k0
    public long c() {
        return this.f15922b;
    }

    @Override // x.p0, x.k0
    public int d() {
        return this.f15923c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p0) {
            p0 p0Var = (p0) obj;
            return this.f15921a.equals(p0Var.a()) && this.f15922b == p0Var.c() && this.f15923c == p0Var.d() && this.f15924d.equals(p0Var.f());
        }
        return false;
    }

    @Override // x.p0
    public Matrix f() {
        return this.f15924d;
    }

    public int hashCode() {
        long j10 = this.f15922b;
        return ((((((this.f15921a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f15923c) * 1000003) ^ this.f15924d.hashCode();
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f15921a + ", timestamp=" + this.f15922b + ", rotationDegrees=" + this.f15923c + ", sensorToBufferTransformMatrix=" + this.f15924d + "}";
    }
}
