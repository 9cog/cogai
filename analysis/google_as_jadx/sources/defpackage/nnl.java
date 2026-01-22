package defpackage;

import java.lang.Thread;
/* compiled from: PG */
/* renamed from: nnl  reason: default package */
/* loaded from: classes.dex */
final class nnl implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th instanceof Error) {
            throw new Error(th);
        }
        throw new RuntimeException(th);
    }
}
