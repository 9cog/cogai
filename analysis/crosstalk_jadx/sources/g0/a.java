package g0;

import java.util.ArrayDeque;
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f8950a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayDeque<T> f8951b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f8952c = new Object();

    /* renamed from: d  reason: collision with root package name */
    final c<T> f8953d;

    public a(int i10, c<T> cVar) {
        this.f8950a = i10;
        this.f8951b = new ArrayDeque<>(i10);
        this.f8953d = cVar;
    }

    public T a() {
        T removeLast;
        synchronized (this.f8952c) {
            removeLast = this.f8951b.removeLast();
        }
        return removeLast;
    }

    public void b(T t9) {
        T a10;
        synchronized (this.f8952c) {
            a10 = this.f8951b.size() >= this.f8950a ? a() : null;
            this.f8951b.addFirst(t9);
        }
        c<T> cVar = this.f8953d;
        if (cVar == null || a10 == null) {
            return;
        }
        cVar.a(a10);
    }

    public boolean c() {
        boolean isEmpty;
        synchronized (this.f8952c) {
            isEmpty = this.f8951b.isEmpty();
        }
        return isEmpty;
    }
}
