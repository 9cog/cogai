package w3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
final class e0 implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ l f15850e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ f0 f15851f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e0(f0 f0Var, l lVar) {
        this.f15851f = f0Var;
        this.f15850e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar;
        try {
            kVar = this.f15851f.f15853b;
            l a10 = kVar.a(this.f15850e.j());
            if (a10 == null) {
                this.f15851f.d(new NullPointerException("Continuation returned null"));
                return;
            }
            f0 f0Var = this.f15851f;
            Executor executor = n.f15868b;
            a10.f(executor, f0Var);
            a10.d(executor, this.f15851f);
            a10.a(executor, this.f15851f);
        } catch (CancellationException unused) {
            this.f15851f.b();
        } catch (j e10) {
            if (e10.getCause() instanceof Exception) {
                this.f15851f.d((Exception) e10.getCause());
            } else {
                this.f15851f.d(e10);
            }
        } catch (Exception e11) {
            this.f15851f.d(e11);
        }
    }
}
