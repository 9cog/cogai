package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.camera2.internal.t3;
import androidx.concurrent.futures.c;
import r.a;
import x.j;
/* loaded from: classes.dex */
final class a implements t3.b {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.f0 f1605a;

    /* renamed from: b  reason: collision with root package name */
    private final Range<Float> f1606b;

    /* renamed from: d  reason: collision with root package name */
    private c.a<Void> f1608d;

    /* renamed from: c  reason: collision with root package name */
    private float f1607c = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    private float f1609e = 1.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(androidx.camera.camera2.internal.compat.f0 f0Var) {
        this.f1605a = f0Var;
        this.f1606b = (Range) f0Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.f1608d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f10 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f10 == null) {
                return;
            }
            if (this.f1609e == f10.floatValue()) {
                this.f1608d.c(null);
                this.f1608d = null;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public void b(a.C0202a c0202a) {
        c0202a.e(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(this.f1607c));
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public void c(float f10, c.a<Void> aVar) {
        this.f1607c = f10;
        c.a<Void> aVar2 = this.f1608d;
        if (aVar2 != null) {
            aVar2.f(new j.a("There is a new zoomRatio being set"));
        }
        this.f1609e = this.f1607c;
        this.f1608d = aVar;
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public float d() {
        return this.f1606b.getUpper().floatValue();
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public float e() {
        return this.f1606b.getLower().floatValue();
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public void f() {
        this.f1607c = 1.0f;
        c.a<Void> aVar = this.f1608d;
        if (aVar != null) {
            aVar.f(new j.a("Camera is not active."));
            this.f1608d = null;
        }
    }
}
