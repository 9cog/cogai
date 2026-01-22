package c5;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
class s implements i5.d, i5.c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, ConcurrentHashMap<i5.b<Object>, Executor>> f5899a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private Queue<i5.a<?>> f5900b = new ArrayDeque();

    /* renamed from: c  reason: collision with root package name */
    private final Executor f5901c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(Executor executor) {
        this.f5901c = executor;
    }

    private synchronized Set<Map.Entry<i5.b<Object>, Executor>> b(i5.a<?> aVar) {
        ConcurrentHashMap<i5.b<Object>, Executor> concurrentHashMap;
        concurrentHashMap = this.f5899a.get(aVar.a());
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        Queue<i5.a<?>> queue;
        synchronized (this) {
            queue = this.f5900b;
            if (queue != null) {
                this.f5900b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            for (i5.a<?> aVar : queue) {
                d(aVar);
            }
        }
    }

    public void d(i5.a<?> aVar) {
        a0.b(aVar);
        synchronized (this) {
            Queue<i5.a<?>> queue = this.f5900b;
            if (queue != null) {
                queue.add(aVar);
                return;
            }
            for (Map.Entry<i5.b<Object>, Executor> entry : b(aVar)) {
                entry.getValue().execute(r.a(entry, aVar));
            }
        }
    }
}
