package kotlinx.coroutines.internal;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class LimitedDispatcher$Worker implements Runnable {
    final /* synthetic */ ore a;
    private Runnable b;

    public LimitedDispatcher$Worker(ore oreVar, Runnable runnable) {
        this.a = oreVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        do {
            try {
                this.b.run();
            } catch (Throwable th) {
                ogy.Y(oep.a, th);
            }
            Runnable e = this.a.e();
            if (e == null) {
                return;
            }
            this.b = e;
            i++;
        } while (i < 16);
        ore oreVar = this.a;
        oreVar.a.a(oreVar, this);
    }
}
