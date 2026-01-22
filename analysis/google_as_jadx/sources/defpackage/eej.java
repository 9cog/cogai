package defpackage;

import com.google.android.apps.miphone.aiai.common.executors.bounded.OverflowException;
import j$.util.Map;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: eej  reason: default package */
/* loaded from: classes.dex */
public final class eej implements eem {
    public final Executor a;
    public final AtomicInteger b;
    public final AtomicInteger c;
    public final AtomicBoolean d;
    private final String e;
    private final Map f;
    private final AtomicInteger g;

    public eej(int i, int i2, boolean z, Executor executor, String str) {
        ogo.e(executor, "processingExecutor");
        this.a = executor;
        this.e = str;
        this.b = new AtomicInteger(i);
        this.c = new AtomicInteger(i2);
        this.d = new AtomicBoolean(z);
        this.f = new ConcurrentHashMap();
        this.g = new AtomicInteger(0);
    }

    private static final boolean i(String str) {
        if (ogy.Q(str, "kotlinx.coroutines")) {
            return true;
        }
        return false;
    }

    public final synchronized void a(String str) {
        if (i(str)) {
            return;
        }
        Object obj = this.f.get(str);
        ogo.b(obj);
        int intValue = ((Number) obj).intValue();
        if (intValue == 1) {
            this.f.remove(str);
        } else {
            this.f.put(str, Integer.valueOf(intValue - 1));
        }
        this.g.decrementAndGet();
    }

    @Override // defpackage.eem
    public final void b(Callable callable) {
        throw null;
    }

    public final void c() {
        AtomicInteger atomicInteger = this.g;
        int i = this.b.get();
        if (atomicInteger.get() <= i) {
            return;
        }
        Map map = this.f;
        AtomicInteger atomicInteger2 = this.c;
        throw new OverflowException(i, map, atomicInteger2.get(), this.e);
    }

    public final synchronized boolean d(String str) {
        if (this.d.get() && !i(str)) {
            this.f.put(str, Integer.valueOf(((Number) Map.EL.getOrDefault(this.f, str, 0)).intValue() + 1));
            this.g.incrementAndGet();
            c();
            return true;
        }
        return false;
    }

    @Override // defpackage.eem
    public final boolean e(Callable callable) {
        throw null;
    }

    public final void f(final String str, final man manVar) {
        if (!this.d.get()) {
            return;
        }
        this.a.execute(new Runnable() { // from class: eei
            @Override // java.lang.Runnable
            public final void run() {
                final eej eejVar = eej.this;
                final String str2 = str;
                if (eejVar.d(str2)) {
                    manVar.c(new Runnable() { // from class: eeh
                        @Override // java.lang.Runnable
                        public final void run() {
                            eej.this.a(str2);
                        }
                    }, eejVar.a);
                }
            }
        });
    }

    @Override // defpackage.eem
    public final void g(Runnable runnable, man manVar) {
        throw null;
    }

    @Override // defpackage.eem
    public final void h(Callable callable, man manVar) {
        throw null;
    }
}
