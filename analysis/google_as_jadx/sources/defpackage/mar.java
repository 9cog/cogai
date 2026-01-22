package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: mar  reason: default package */
/* loaded from: classes.dex */
public interface mar extends ScheduledExecutorService, maq {
    map d(Runnable runnable, long j, TimeUnit timeUnit);

    map e(Callable callable, long j, TimeUnit timeUnit);

    map f(Runnable runnable, long j, long j2, TimeUnit timeUnit);

    map g(Runnable runnable, long j, long j2, TimeUnit timeUnit);
}
