package x;

import android.graphics.Matrix;
import android.graphics.Rect;
import x.l1;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class h extends l1.h {

    /* renamed from: a  reason: collision with root package name */
    private final Rect f15948a;

    /* renamed from: b  reason: collision with root package name */
    private final int f15949b;

    /* renamed from: c  reason: collision with root package name */
    private final int f15950c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f15951d;

    /* renamed from: e  reason: collision with root package name */
    private final Matrix f15952e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f15953f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Rect rect, int i10, int i11, boolean z9, Matrix matrix, boolean z10) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f15948a = rect;
        this.f15949b = i10;
        this.f15950c = i11;
        this.f15951d = z9;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.f15952e = matrix;
        this.f15953f = z10;
    }

    @Override // x.l1.h
    public Rect a() {
        return this.f15948a;
    }

    @Override // x.l1.h
    public boolean b() {
        return this.f15953f;
    }

    @Override // x.l1.h
    public int c() {
        return this.f15949b;
    }

    @Override // x.l1.h
    public Matrix d() {
        return this.f15952e;
    }

    @Override // x.l1.h
    public int e() {
        return this.f15950c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l1.h) {
            l1.h hVar = (l1.h) obj;
            return this.f15948a.equals(hVar.a()) && this.f15949b == hVar.c() && this.f15950c == hVar.e() && this.f15951d == hVar.f() && this.f15952e.equals(hVar.d()) && this.f15953f == hVar.b();
        }
        return false;
    }

    @Override // x.l1.h
    public boolean f() {
        return this.f15951d;
    }

    public int hashCode() {
        return ((((((((((this.f15948a.hashCode() ^ 1000003) * 1000003) ^ this.f15949b) * 1000003) ^ this.f15950c) * 1000003) ^ (this.f15951d ? 1231 : 1237)) * 1000003) ^ this.f15952e.hashCode()) * 1000003) ^ (this.f15953f ? 1231 : 1237);
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.f15948a + ", getRotationDegrees=" + this.f15949b + ", getTargetRotation=" + this.f15950c + ", hasCameraTransform=" + this.f15951d + ", getSensorToBufferTransform=" + this.f15952e + ", getMirroring=" + this.f15953f + "}";
    }
}
