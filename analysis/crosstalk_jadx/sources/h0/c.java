package h0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c<T> extends c0<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f9412a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.camera.core.impl.utils.h f9413b;

    /* renamed from: c  reason: collision with root package name */
    private final int f9414c;

    /* renamed from: d  reason: collision with root package name */
    private final Size f9415d;

    /* renamed from: e  reason: collision with root package name */
    private final Rect f9416e;

    /* renamed from: f  reason: collision with root package name */
    private final int f9417f;

    /* renamed from: g  reason: collision with root package name */
    private final Matrix f9418g;

    /* renamed from: h  reason: collision with root package name */
    private final androidx.camera.core.impl.t f9419h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(T t9, androidx.camera.core.impl.utils.h hVar, int i10, Size size, Rect rect, int i11, Matrix matrix, androidx.camera.core.impl.t tVar) {
        if (t9 == null) {
            throw new NullPointerException("Null data");
        }
        this.f9412a = t9;
        this.f9413b = hVar;
        this.f9414c = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f9415d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f9416e = rect;
        this.f9417f = i11;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f9418g = matrix;
        if (tVar == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f9419h = tVar;
    }

    @Override // h0.c0
    public androidx.camera.core.impl.t a() {
        return this.f9419h;
    }

    @Override // h0.c0
    public Rect b() {
        return this.f9416e;
    }

    @Override // h0.c0
    public T c() {
        return this.f9412a;
    }

    @Override // h0.c0
    public androidx.camera.core.impl.utils.h d() {
        return this.f9413b;
    }

    @Override // h0.c0
    public int e() {
        return this.f9414c;
    }

    public boolean equals(Object obj) {
        androidx.camera.core.impl.utils.h hVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            return this.f9412a.equals(c0Var.c()) && ((hVar = this.f9413b) != null ? hVar.equals(c0Var.d()) : c0Var.d() == null) && this.f9414c == c0Var.e() && this.f9415d.equals(c0Var.h()) && this.f9416e.equals(c0Var.b()) && this.f9417f == c0Var.f() && this.f9418g.equals(c0Var.g()) && this.f9419h.equals(c0Var.a());
        }
        return false;
    }

    @Override // h0.c0
    public int f() {
        return this.f9417f;
    }

    @Override // h0.c0
    public Matrix g() {
        return this.f9418g;
    }

    @Override // h0.c0
    public Size h() {
        return this.f9415d;
    }

    public int hashCode() {
        int hashCode = (this.f9412a.hashCode() ^ 1000003) * 1000003;
        androidx.camera.core.impl.utils.h hVar = this.f9413b;
        return ((((((((((((hashCode ^ (hVar == null ? 0 : hVar.hashCode())) * 1000003) ^ this.f9414c) * 1000003) ^ this.f9415d.hashCode()) * 1000003) ^ this.f9416e.hashCode()) * 1000003) ^ this.f9417f) * 1000003) ^ this.f9418g.hashCode()) * 1000003) ^ this.f9419h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f9412a + ", exif=" + this.f9413b + ", format=" + this.f9414c + ", size=" + this.f9415d + ", cropRect=" + this.f9416e + ", rotationDegrees=" + this.f9417f + ", sensorToBufferTransform=" + this.f9418g + ", cameraCaptureResult=" + this.f9419h + "}";
    }
}
