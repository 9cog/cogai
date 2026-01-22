package k2;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
class m implements Executor {

    /* renamed from: e  reason: collision with root package name */
    private final Executor f11156e;

    /* loaded from: classes.dex */
    static class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private final Runnable f11157e;

        a(Runnable runnable) {
            this.f11157e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f11157e.run();
            } catch (Exception e10) {
                o2.a.d("Executor", "Background execution failure.", e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(Executor executor) {
        this.f11156e = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f11156e.execute(new a(runnable));
    }
}
