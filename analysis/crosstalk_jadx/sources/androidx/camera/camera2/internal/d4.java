package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.o1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class d4 implements v3 {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.f0 f1770a;

    /* renamed from: b  reason: collision with root package name */
    final g0.e f1771b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f1772c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1773d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1774e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f1775f;

    /* renamed from: g  reason: collision with root package name */
    androidx.camera.core.t f1776g;

    /* renamed from: h  reason: collision with root package name */
    private androidx.camera.core.impl.k f1777h;

    /* renamed from: i  reason: collision with root package name */
    private androidx.camera.core.impl.x0 f1778i;

    /* renamed from: j  reason: collision with root package name */
    ImageWriter f1779j;

    /* loaded from: classes.dex */
    class a extends CameraCaptureSession.StateCallback {
        a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface;
            inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                d4.this.f1779j = d0.a.c(inputSurface, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d4(androidx.camera.camera2.internal.compat.f0 f0Var) {
        this.f1774e = false;
        this.f1775f = false;
        this.f1770a = f0Var;
        this.f1774e = f4.a(f0Var, 4);
        this.f1775f = t.l.a(t.k0.class) != null;
        this.f1771b = new g0.e(3, new g0.c() { // from class: androidx.camera.camera2.internal.b4
            @Override // g0.c
            public final void a(Object obj) {
                ((androidx.camera.core.o) obj).close();
            }
        });
    }

    private void j() {
        g0.e eVar = this.f1771b;
        while (!eVar.c()) {
            eVar.a().close();
        }
        androidx.camera.core.impl.x0 x0Var = this.f1778i;
        if (x0Var != null) {
            androidx.camera.core.t tVar = this.f1776g;
            if (tVar != null) {
                x0Var.k().g(new z3(tVar), a0.a.d());
                this.f1776g = null;
            }
            x0Var.d();
            this.f1778i = null;
        }
        ImageWriter imageWriter = this.f1779j;
        if (imageWriter != null) {
            imageWriter.close();
            this.f1779j = null;
        }
    }

    private Map<Integer, Size> k(androidx.camera.camera2.internal.compat.f0 f0Var) {
        StreamConfigurationMap streamConfigurationMap;
        int[] inputFormats;
        int[] inputFormats2;
        Size[] inputSizes;
        try {
            streamConfigurationMap = (StreamConfigurationMap) f0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e10) {
            x.r0.c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e10.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap != null) {
            inputFormats = streamConfigurationMap.getInputFormats();
            if (inputFormats != null) {
                HashMap hashMap = new HashMap();
                inputFormats2 = streamConfigurationMap.getInputFormats();
                for (int i10 : inputFormats2) {
                    inputSizes = streamConfigurationMap.getInputSizes(i10);
                    if (inputSizes != null) {
                        Arrays.sort(inputSizes, new androidx.camera.core.impl.utils.d(true));
                        hashMap.put(Integer.valueOf(i10), inputSizes[0]);
                    }
                }
                return hashMap;
            }
        }
        return new HashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
        r5 = r5.getValidOutputFormatsForInput(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean l(androidx.camera.camera2.internal.compat.f0 f0Var, int i10) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) f0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || validOutputFormatsForInput == null) {
            return false;
        }
        for (int i11 : validOutputFormatsForInput) {
            if (i11 == 256) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(androidx.camera.core.impl.o1 o1Var) {
        try {
            androidx.camera.core.o acquireLatestImage = o1Var.acquireLatestImage();
            if (acquireLatestImage != null) {
                this.f1771b.d(acquireLatestImage);
            }
        } catch (IllegalStateException e10) {
            x.r0.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e10.getMessage());
        }
    }

    @Override // androidx.camera.camera2.internal.v3
    public void a(h2.b bVar) {
        j();
        if (this.f1772c || this.f1775f) {
            return;
        }
        Map<Integer, Size> k10 = k(this.f1770a);
        if (this.f1774e && !k10.isEmpty() && k10.containsKey(34) && l(this.f1770a, 34)) {
            Size size = k10.get(34);
            androidx.camera.core.q qVar = new androidx.camera.core.q(size.getWidth(), size.getHeight(), 34, 9);
            this.f1777h = qVar.l();
            this.f1776g = new androidx.camera.core.t(qVar);
            qVar.f(new o1.a() { // from class: androidx.camera.camera2.internal.a4
                @Override // androidx.camera.core.impl.o1.a
                public final void a(androidx.camera.core.impl.o1 o1Var) {
                    d4.this.m(o1Var);
                }
            }, a0.a.c());
            androidx.camera.core.impl.p1 p1Var = new androidx.camera.core.impl.p1(this.f1776g.getSurface(), new Size(this.f1776g.getWidth(), this.f1776g.getHeight()), 34);
            this.f1778i = p1Var;
            androidx.camera.core.t tVar = this.f1776g;
            b5.a<Void> k11 = p1Var.k();
            Objects.requireNonNull(tVar);
            k11.g(new z3(tVar), a0.a.d());
            bVar.l(this.f1778i);
            bVar.d(this.f1777h);
            bVar.k(new a());
            bVar.s(new InputConfiguration(this.f1776g.getWidth(), this.f1776g.getHeight(), this.f1776g.b()));
        }
    }

    @Override // androidx.camera.camera2.internal.v3
    public boolean b() {
        return this.f1772c;
    }

    @Override // androidx.camera.camera2.internal.v3
    public boolean c() {
        return this.f1773d;
    }

    @Override // androidx.camera.camera2.internal.v3
    public void d(boolean z9) {
        this.f1773d = z9;
    }

    @Override // androidx.camera.camera2.internal.v3
    public void e(boolean z9) {
        this.f1772c = z9;
    }

    @Override // androidx.camera.camera2.internal.v3
    public androidx.camera.core.o f() {
        try {
            return this.f1771b.a();
        } catch (NoSuchElementException unused) {
            x.r0.c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // androidx.camera.camera2.internal.v3
    public boolean g(androidx.camera.core.o oVar) {
        ImageWriter imageWriter;
        Image E = oVar.E();
        if (Build.VERSION.SDK_INT >= 23 && (imageWriter = this.f1779j) != null && E != null) {
            try {
                d0.a.d(imageWriter, E);
                return true;
            } catch (IllegalStateException e10) {
                x.r0.c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e10.getMessage());
            }
        }
        return false;
    }
}
