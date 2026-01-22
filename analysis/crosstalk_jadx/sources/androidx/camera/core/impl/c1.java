package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.impl.x0;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements b0.c<List<Surface>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f2274a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c.a f2275b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ScheduledFuture f2276c;

        a(boolean z9, c.a aVar, ScheduledFuture scheduledFuture) {
            this.f2274a = z9;
            this.f2275b = aVar;
            this.f2276c = scheduledFuture;
        }

        @Override // b0.c
        public void b(Throwable th) {
            this.f2275b.c(Collections.unmodifiableList(Collections.emptyList()));
            this.f2276c.cancel(true);
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(List<Surface> list) {
            ArrayList arrayList = new ArrayList(list);
            if (this.f2274a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.f2275b.c(arrayList);
            this.f2276c.cancel(true);
        }
    }

    public static void e(List<x0> list) {
        for (x0 x0Var : list) {
            x0Var.e();
        }
    }

    public static void f(List<x0> list) {
        if (list.isEmpty()) {
            return;
        }
        int i10 = 0;
        do {
            try {
                list.get(i10).l();
                i10++;
            } catch (x0.a e10) {
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    list.get(i11).e();
                }
                throw e10;
            }
        } while (i10 < list.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(b5.a aVar, c.a aVar2, long j10) {
        if (aVar.isDone()) {
            return;
        }
        aVar2.f(new TimeoutException("Cannot complete surfaceList within " + j10));
        aVar.cancel(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Executor executor, final b5.a aVar, final c.a aVar2, final long j10) {
        executor.execute(new Runnable() { // from class: androidx.camera.core.impl.a1
            @Override // java.lang.Runnable
            public final void run() {
                c1.g(b5.a.this, aVar2, j10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object j(List list, ScheduledExecutorService scheduledExecutorService, final Executor executor, final long j10, boolean z9, final c.a aVar) {
        final b5.a n10 = b0.f.n(list);
        ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new Runnable() { // from class: androidx.camera.core.impl.y0
            @Override // java.lang.Runnable
            public final void run() {
                c1.h(executor, n10, aVar, j10);
            }
        }, j10, TimeUnit.MILLISECONDS);
        aVar.a(new Runnable() { // from class: androidx.camera.core.impl.z0
            @Override // java.lang.Runnable
            public final void run() {
                b5.a.this.cancel(true);
            }
        }, executor);
        b0.f.b(n10, new a(z9, aVar, schedule), executor);
        return "surfaceList";
    }

    public static b5.a<List<Surface>> k(Collection<x0> collection, final boolean z9, final long j10, final Executor executor, final ScheduledExecutorService scheduledExecutorService) {
        final ArrayList arrayList = new ArrayList();
        for (x0 x0Var : collection) {
            arrayList.add(b0.f.j(x0Var.j()));
        }
        return androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.core.impl.b1
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object j11;
                j11 = c1.j(arrayList, scheduledExecutorService, executor, j10, z9, aVar);
                return j11;
            }
        });
    }
}
