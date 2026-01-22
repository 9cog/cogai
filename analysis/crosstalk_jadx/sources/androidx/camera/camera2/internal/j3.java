package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.camera.camera2.internal.w2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
final class j3 extends w2.a {

    /* renamed from: a  reason: collision with root package name */
    private final List<w2.a> f1902a;

    /* loaded from: classes.dex */
    static class a extends w2.a {

        /* renamed from: a  reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f1903a;

        a(CameraCaptureSession.StateCallback stateCallback) {
            this.f1903a = stateCallback;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(List<CameraCaptureSession.StateCallback> list) {
            this(l1.a(list));
        }

        @Override // androidx.camera.camera2.internal.w2.a
        public void a(w2 w2Var) {
            this.f1903a.onActive(w2Var.g().c());
        }

        @Override // androidx.camera.camera2.internal.w2.a
        public void o(w2 w2Var) {
            androidx.camera.camera2.internal.compat.g.b(this.f1903a, w2Var.g().c());
        }

        @Override // androidx.camera.camera2.internal.w2.a
        public void p(w2 w2Var) {
            this.f1903a.onClosed(w2Var.g().c());
        }

        @Override // androidx.camera.camera2.internal.w2.a
        public void q(w2 w2Var) {
            this.f1903a.onConfigureFailed(w2Var.g().c());
        }

        @Override // androidx.camera.camera2.internal.w2.a
        public void r(w2 w2Var) {
            this.f1903a.onConfigured(w2Var.g().c());
        }

        @Override // androidx.camera.camera2.internal.w2.a
        public void s(w2 w2Var) {
            this.f1903a.onReady(w2Var.g().c());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.camera.camera2.internal.w2.a
        public void t(w2 w2Var) {
        }

        @Override // androidx.camera.camera2.internal.w2.a
        public void u(w2 w2Var, Surface surface) {
            androidx.camera.camera2.internal.compat.c.a(this.f1903a, w2Var.g().c(), surface);
        }
    }

    j3(List<w2.a> list) {
        ArrayList arrayList = new ArrayList();
        this.f1902a = arrayList;
        arrayList.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w2.a v(w2.a... aVarArr) {
        return new j3(Arrays.asList(aVarArr));
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void a(w2 w2Var) {
        for (w2.a aVar : this.f1902a) {
            aVar.a(w2Var);
        }
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void o(w2 w2Var) {
        for (w2.a aVar : this.f1902a) {
            aVar.o(w2Var);
        }
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void p(w2 w2Var) {
        for (w2.a aVar : this.f1902a) {
            aVar.p(w2Var);
        }
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void q(w2 w2Var) {
        for (w2.a aVar : this.f1902a) {
            aVar.q(w2Var);
        }
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void r(w2 w2Var) {
        for (w2.a aVar : this.f1902a) {
            aVar.r(w2Var);
        }
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void s(w2 w2Var) {
        for (w2.a aVar : this.f1902a) {
            aVar.s(w2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.w2.a
    public void t(w2 w2Var) {
        for (w2.a aVar : this.f1902a) {
            aVar.t(w2Var);
        }
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void u(w2 w2Var, Surface surface) {
        for (w2.a aVar : this.f1902a) {
            aVar.u(w2Var, surface);
        }
    }
}
