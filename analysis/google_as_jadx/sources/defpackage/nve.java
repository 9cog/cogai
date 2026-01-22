package defpackage;

import java.lang.Thread;
/* compiled from: PG */
/* renamed from: nve  reason: default package */
/* loaded from: classes.dex */
final class nve implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        throw new nki(nkf.d(th).f("Uncaught exception in the SynchronizationContext. Re-thrown."));
    }
}
