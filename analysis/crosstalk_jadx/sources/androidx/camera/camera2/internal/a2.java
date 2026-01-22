package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.t3;
import androidx.concurrent.futures.c;
import r.a;
import x.j;
/* loaded from: classes.dex */
final class a2 implements t3.b {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.f0 f1613a;

    /* renamed from: c  reason: collision with root package name */
    private c.a<Void> f1615c;

    /* renamed from: b  reason: collision with root package name */
    private Rect f1614b = null;

    /* renamed from: d  reason: collision with root package name */
    private Rect f1616d = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a2(androidx.camera.camera2.internal.compat.f0 f0Var) {
        this.f1613a = f0Var;
    }

    private static Rect g(Rect rect, float f10) {
        float width = rect.width() / f10;
        float height = rect.height() / f10;
        float width2 = (rect.width() - width) / 2.0f;
        float height2 = (rect.height() - height) / 2.0f;
        return new Rect((int) width2, (int) height2, (int) (width2 + width), (int) (height2 + height));
    }

    private Rect h() {
        return (Rect) w0.h.k((Rect) this.f1613a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.f1615c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f1616d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.f1615c.c(null);
            this.f1615c = null;
            this.f1616d = null;
        }
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public void b(a.C0202a c0202a) {
        Rect rect = this.f1614b;
        if (rect != null) {
            c0202a.e(CaptureRequest.SCALER_CROP_REGION, rect);
        }
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public void c(float f10, c.a<Void> aVar) {
        this.f1614b = g(h(), f10);
        c.a<Void> aVar2 = this.f1615c;
        if (aVar2 != null) {
            aVar2.f(new j.a("There is a new zoomRatio being set"));
        }
        this.f1616d = this.f1614b;
        this.f1615c = aVar;
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public float d() {
        Float f10 = (Float) this.f1613a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 == null) {
            return 1.0f;
        }
        return f10.floatValue() < e() ? e() : f10.floatValue();
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public float e() {
        return 1.0f;
    }

    @Override // androidx.camera.camera2.internal.t3.b
    public void f() {
        this.f1616d = null;
        this.f1614b = null;
        c.a<Void> aVar = this.f1615c;
        if (aVar != null) {
            aVar.f(new j.a("Camera is not active."));
            this.f1615c = null;
        }
    }
}
