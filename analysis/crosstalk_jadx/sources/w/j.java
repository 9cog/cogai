package w;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.c2;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.t1;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.x1;
import java.util.Set;
import w.j;
import x.a0;
/* loaded from: classes.dex */
public class j implements d2 {
    private final t0 G;

    /* loaded from: classes.dex */
    public static final class a implements a0<j> {

        /* renamed from: a  reason: collision with root package name */
        private final u1 f15825a = u1.V();

        public static a e(final t0 t0Var) {
            final a aVar = new a();
            t0Var.p("camera2.captureRequest.option.", new t0.b() { // from class: w.i
                @Override // androidx.camera.core.impl.t0.b
                public final boolean a(t0.a aVar2) {
                    boolean f10;
                    f10 = j.a.f(j.a.this, t0Var, aVar2);
                    return f10;
                }
            });
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean f(a aVar, t0 t0Var, t0.a aVar2) {
            aVar.a().o(aVar2, t0Var.B(aVar2), t0Var.a(aVar2));
            return true;
        }

        @Override // x.a0
        public t1 a() {
            return this.f15825a;
        }

        public j d() {
            return new j(x1.T(this.f15825a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> a g(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f15825a.v(r.a.R(key), valuet);
            return this;
        }
    }

    public j(t0 t0Var) {
        this.G = t0Var;
    }

    @Override // androidx.camera.core.impl.t0
    public /* synthetic */ t0.c B(t0.a aVar) {
        return c2.c(this, aVar);
    }

    @Override // androidx.camera.core.impl.t0
    public /* synthetic */ Set C(t0.a aVar) {
        return c2.d(this, aVar);
    }

    @Override // androidx.camera.core.impl.d2, androidx.camera.core.impl.t0
    public /* synthetic */ Object a(t0.a aVar) {
        return c2.f(this, aVar);
    }

    @Override // androidx.camera.core.impl.d2, androidx.camera.core.impl.t0
    public /* synthetic */ boolean b(t0.a aVar) {
        return c2.a(this, aVar);
    }

    @Override // androidx.camera.core.impl.d2, androidx.camera.core.impl.t0
    public /* synthetic */ Set c() {
        return c2.e(this);
    }

    @Override // androidx.camera.core.impl.d2, androidx.camera.core.impl.t0
    public /* synthetic */ Object d(t0.a aVar, Object obj) {
        return c2.g(this, aVar, obj);
    }

    @Override // androidx.camera.core.impl.d2
    public t0 j() {
        return this.G;
    }

    @Override // androidx.camera.core.impl.t0
    public /* synthetic */ void p(String str, t0.b bVar) {
        c2.b(this, str, bVar);
    }

    @Override // androidx.camera.core.impl.t0
    public /* synthetic */ Object q(t0.a aVar, t0.c cVar) {
        return c2.h(this, aVar, cVar);
    }
}
