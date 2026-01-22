package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.camera.core.impl.h2;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public interface b0 extends x.j {

    /* renamed from: a  reason: collision with root package name */
    public static final b0 f2264a = new a();

    /* loaded from: classes.dex */
    class a implements b0 {
        a() {
        }

        @Override // androidx.camera.core.impl.b0
        public void a(h2.b bVar) {
        }

        @Override // x.j
        public b5.a<Void> b(float f10) {
            return b0.f.h(null);
        }

        @Override // androidx.camera.core.impl.b0
        public b5.a<List<Void>> c(List<q0> list, int i10, int i11) {
            return b0.f.h(Collections.emptyList());
        }

        @Override // androidx.camera.core.impl.b0
        public void d(t0 t0Var) {
        }

        @Override // x.j
        public b5.a<Void> e(float f10) {
            return b0.f.h(null);
        }

        @Override // androidx.camera.core.impl.b0
        public Rect f() {
            return new Rect();
        }

        @Override // androidx.camera.core.impl.b0
        public void g(int i10) {
        }

        @Override // x.j
        public b5.a<Void> h(boolean z9) {
            return b0.f.h(null);
        }

        @Override // androidx.camera.core.impl.b0
        public t0 i() {
            return null;
        }

        @Override // androidx.camera.core.impl.b0
        public void j() {
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends Exception {

        /* renamed from: e  reason: collision with root package name */
        private m f2265e;

        public b(m mVar) {
            this.f2265e = mVar;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a();

        void b(List<q0> list);
    }

    void a(h2.b bVar);

    b5.a<List<Void>> c(List<q0> list, int i10, int i11);

    void d(t0 t0Var);

    Rect f();

    void g(int i10);

    t0 i();

    void j();
}
