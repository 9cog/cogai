package defpackage;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: kpi  reason: default package */
/* loaded from: classes.dex */
public final class kpi {
    public static final kpi a = new kpi(new ThreadPoolExecutor(1, 1, 0, TimeUnit.SECONDS, new ArrayBlockingQueue(50), new ThreadFactory() { // from class: kph
        public final /* synthetic */ String a = "SetupCompatServiceInvoker";

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            kpi kpiVar = kpi.a;
            return new Thread(runnable, this.a);
        }
    }));
    public final Executor b;

    private kpi(Executor executor) {
        this.b = executor;
    }
}
