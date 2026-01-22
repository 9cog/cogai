package kotlinx.coroutines.scheduling;
/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class Task implements Runnable {
    public long g;
    public boolean h;

    public Task(long j, boolean z) {
        this.g = j;
        this.h = z;
    }

    public Task() {
        this(0L, false);
    }
}
