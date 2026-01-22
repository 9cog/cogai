package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* compiled from: PG */
/* renamed from: oiz  reason: default package */
/* loaded from: classes.dex */
public final class oiz {
    private static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(oiz.class, "a");
    public volatile int a;
    private final ogl c;

    public oiz(boolean z, ogl oglVar) {
        this.c = oglVar;
        this.a = z ? 1 : 0;
    }

    public final boolean a(boolean z, boolean z2) {
        boolean compareAndSet = b.compareAndSet(this, z ? 1 : 0, z2 ? 1 : 0);
        if (compareAndSet && this.c != ojd.a) {
            return true;
        }
        return compareAndSet;
    }

    public final boolean b() {
        if (this.a != 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return String.valueOf(b());
    }
}
