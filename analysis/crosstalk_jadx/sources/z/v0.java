package z;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.n;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public abstract class v0 {

    /* renamed from: a  reason: collision with root package name */
    private int f16631a = new f0.a().a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        void b(v0 v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(x.j0 j0Var) {
        boolean z9 = h() != null;
        boolean z10 = j() != null;
        if (z9 && !z10) {
            n.e h10 = h();
            Objects.requireNonNull(h10);
            h10.b(j0Var);
        } else if (!z10 || z9) {
            throw new IllegalStateException("One and only one callback is allowed.");
        } else {
            n.f j10 = j();
            Objects.requireNonNull(j10);
            j10.a(j0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(n.h hVar) {
        n.f j10 = j();
        Objects.requireNonNull(j10);
        Objects.requireNonNull(hVar);
        j10.b(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(androidx.camera.core.o oVar) {
        n.e h10 = h();
        Objects.requireNonNull(h10);
        Objects.requireNonNull(oVar);
        h10.a(oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        androidx.camera.core.impl.utils.q.a();
        int i10 = this.f16631a;
        if (i10 > 0) {
            this.f16631a = i10 - 1;
            return true;
        }
        return false;
    }

    abstract Executor e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int f();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Rect g();

    abstract n.e h();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int i();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract n.f j();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract n.g k();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int l();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Matrix m();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract List<androidx.camera.core.impl.k> n();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(final x.j0 j0Var) {
        e().execute(new Runnable() { // from class: z.s0
            @Override // java.lang.Runnable
            public final void run() {
                v0.this.o(j0Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(final n.h hVar) {
        e().execute(new Runnable() { // from class: z.t0
            @Override // java.lang.Runnable
            public final void run() {
                v0.this.p(hVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(final androidx.camera.core.o oVar) {
        e().execute(new Runnable() { // from class: z.u0
            @Override // java.lang.Runnable
            public final void run() {
                v0.this.q(oVar);
            }
        });
    }
}
