package u;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.m0;
import androidx.camera.camera2.internal.w2;
import androidx.camera.core.impl.b2;
import androidx.camera.core.impl.x0;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.List;
import u.x;
/* loaded from: classes.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f15636a;

    /* renamed from: c  reason: collision with root package name */
    private final b5.a<Void> f15638c;

    /* renamed from: d  reason: collision with root package name */
    c.a<Void> f15639d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f15640e;

    /* renamed from: b  reason: collision with root package name */
    private final Object f15637b = new Object();

    /* renamed from: f  reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f15641f = new a();

    /* loaded from: classes.dex */
    class a extends CameraCaptureSession.CaptureCallback {
        a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            c.a<Void> aVar = x.this.f15639d;
            if (aVar != null) {
                aVar.d();
                x.this.f15639d = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            c.a<Void> aVar = x.this.f15639d;
            if (aVar != null) {
                aVar.c(null);
                x.this.f15639d = null;
            }
        }
    }

    @FunctionalInterface
    /* loaded from: classes.dex */
    public interface b {
        b5.a<Void> a(CameraDevice cameraDevice, s.p pVar, List<x0> list);
    }

    @FunctionalInterface
    /* loaded from: classes.dex */
    public interface c {
        int a(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);
    }

    public x(b2 b2Var) {
        this.f15636a = b2Var.a(t.i.class);
        this.f15638c = i() ? androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: u.w
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object d10;
                d10 = x.this.d(aVar);
                return d10;
            }
        }) : b0.f.h(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d(c.a aVar) {
        this.f15639d = aVar;
        return "WaitForRepeatingRequestStart[" + this + "]";
    }

    public b5.a<Void> c() {
        return b0.f.j(this.f15638c);
    }

    public void f() {
        synchronized (this.f15637b) {
            if (i() && !this.f15640e) {
                this.f15638c.cancel(true);
            }
        }
    }

    public b5.a<Void> g(final CameraDevice cameraDevice, final s.p pVar, final List<x0> list, List<w2> list2, final b bVar) {
        ArrayList arrayList = new ArrayList();
        for (w2 w2Var : list2) {
            arrayList.add(w2Var.m());
        }
        return b0.d.a(b0.f.n(arrayList)).e(new b0.a() { // from class: u.v
            @Override // b0.a
            public final b5.a apply(Object obj) {
                b5.a a10;
                List list3 = (List) obj;
                a10 = x.b.this.a(cameraDevice, pVar, list);
                return a10;
            }
        }, a0.a.a());
    }

    public int h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback, c cVar) {
        int a10;
        synchronized (this.f15637b) {
            if (i()) {
                captureCallback = m0.b(this.f15641f, captureCallback);
                this.f15640e = true;
            }
            a10 = cVar.a(captureRequest, captureCallback);
        }
        return a10;
    }

    public boolean i() {
        return this.f15636a;
    }
}
