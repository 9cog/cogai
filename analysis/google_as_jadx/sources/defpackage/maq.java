package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: maq  reason: default package */
/* loaded from: classes.dex */
public interface maq extends ExecutorService {
    man a(Runnable runnable);

    man b(Callable callable);

    man c(Runnable runnable, Object obj);

    @Override // defpackage.maq
    List invokeAll(Collection collection);

    @Override // defpackage.maq
    List invokeAll(Collection collection, long j, TimeUnit timeUnit);
}
