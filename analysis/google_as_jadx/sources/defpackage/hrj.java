package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hrj  reason: default package */
/* loaded from: classes.dex */
final class hrj extends lzy implements map {
    private final long a;

    public hrj(man manVar, long j) {
        super(manVar);
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        Delayed delayed2 = delayed;
        if (delayed2 == this) {
            return 0;
        }
        return Long.compare(getDelay(TimeUnit.NANOSECONDS), delayed2.getDelay(TimeUnit.NANOSECONDS));
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(this.a - System.nanoTime(), TimeUnit.NANOSECONDS);
    }
}
