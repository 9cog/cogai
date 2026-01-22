package kotlinx.coroutines.scheduling;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class TaskImpl extends Task {
    public final Runnable a;

    public TaskImpl(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
    }

    public final String toString() {
        String str;
        Runnable runnable = this.a;
        String a = okl.a(runnable);
        String b = okl.b(runnable);
        long j = this.g;
        boolean z = this.h;
        String str2 = osf.a;
        if (true != z) {
            str = "Non-blocking";
        } else {
            str = "Blocking";
        }
        return "Task[" + a + "@" + b + ", " + j + ", " + str + "]";
    }
}
