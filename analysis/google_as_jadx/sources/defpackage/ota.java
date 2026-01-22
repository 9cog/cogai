package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ota  reason: default package */
/* loaded from: classes.dex */
public final class ota {
    public final ArrayDeque a;
    public final ArrayDeque b;
    private int c;
    private int d;
    private ExecutorService e;
    private final ArrayDeque f;

    public ota() {
        this.c = 64;
        this.d = 5;
        this.a = new ArrayDeque();
        this.b = new ArrayDeque();
        this.f = new ArrayDeque();
    }

    private final void g(Deque deque, Object obj) {
        synchronized (this) {
            if (!deque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        e();
    }

    public final synchronized ExecutorService a() {
        ExecutorService executorService;
        if (this.e == null) {
            this.e = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new otx(String.valueOf(oty.e).concat(" Dispatcher"), false));
        }
        executorService = this.e;
        ogo.b(executorService);
        return executorService;
    }

    public final synchronized void b(oum oumVar) {
        this.f.add(oumVar);
    }

    public final void c(ouj oujVar) {
        oujVar.a.decrementAndGet();
        g(this.b, oujVar);
    }

    public final void d(oum oumVar) {
        g(this.f, oumVar);
    }

    public final void e() {
        byte[] bArr = oty.a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.a.iterator();
            ogo.d(it, "iterator(...)");
            while (it.hasNext()) {
                ouj oujVar = (ouj) it.next();
                if (this.b.size() >= this.c) {
                    break;
                } else if (oujVar.a.get() < this.d) {
                    it.remove();
                    oujVar.a.incrementAndGet();
                    ogo.b(oujVar);
                    arrayList.add(oujVar);
                    this.b.add(oujVar);
                }
            }
            f();
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ouj) arrayList.get(i)).b(a());
        }
    }

    public final synchronized void f() {
        this.b.size();
        this.f.size();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ota(ExecutorService executorService) {
        this();
        ogo.e(executorService, "executorService");
        this.e = executorService;
    }
}
