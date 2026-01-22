package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lza  reason: default package */
/* loaded from: classes.dex */
abstract class lza extends lyj {
    public static final lyx a;
    private static final mam b = new mam(lza.class);
    public volatile int remaining;
    public volatile Set seenExceptions = null;

    static {
        Throwable th;
        lyx lyzVar;
        try {
            lyzVar = new lyy(AtomicReferenceFieldUpdater.newUpdater(lza.class, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(lza.class, "remaining"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            lyzVar = new lyz();
        }
        Throwable th3 = th;
        a = lyzVar;
        if (th3 != null) {
            b.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th3);
        }
    }

    public lza(int i) {
        this.remaining = i;
    }

    public abstract void e(Set set);
}
