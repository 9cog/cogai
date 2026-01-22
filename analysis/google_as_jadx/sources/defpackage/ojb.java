package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
/* compiled from: PG */
/* renamed from: ojb  reason: default package */
/* loaded from: classes.dex */
public final class ojb {
    public static final AtomicLongFieldUpdater a = AtomicLongFieldUpdater.newUpdater(ojb.class, "b");
    public volatile long b;
    public final ogl c;

    public ojb(long j, ogl oglVar) {
        this.c = oglVar;
        this.b = j;
    }

    public final long a(long j) {
        return a.addAndGet(this, j);
    }

    public final long b() {
        return a.getAndIncrement(this);
    }

    public final boolean c(long j, long j2) {
        boolean compareAndSet = a.compareAndSet(this, j, j2);
        if (compareAndSet && this.c != ojd.a) {
            return true;
        }
        return compareAndSet;
    }

    public final String toString() {
        return String.valueOf(this.b);
    }
}
