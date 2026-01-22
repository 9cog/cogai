package androidx.lifecycle;

import androidx.lifecycle.g;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: k  reason: collision with root package name */
    static final Object f4551k = new Object();

    /* renamed from: a  reason: collision with root package name */
    final Object f4552a;

    /* renamed from: b  reason: collision with root package name */
    private m.b<s<? super T>, LiveData<T>.c> f4553b;

    /* renamed from: c  reason: collision with root package name */
    int f4554c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f4555d;

    /* renamed from: e  reason: collision with root package name */
    private volatile Object f4556e;

    /* renamed from: f  reason: collision with root package name */
    volatile Object f4557f;

    /* renamed from: g  reason: collision with root package name */
    private int f4558g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f4559h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f4560i;

    /* renamed from: j  reason: collision with root package name */
    private final Runnable f4561j;

    /* loaded from: classes.dex */
    class LifecycleBoundObserver extends LiveData<T>.c implements j {

        /* renamed from: i  reason: collision with root package name */
        final l f4562i;

        LifecycleBoundObserver(l lVar, s<? super T> sVar) {
            super(sVar);
            this.f4562i = lVar;
        }

        @Override // androidx.lifecycle.LiveData.c
        void c() {
            this.f4562i.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean d(l lVar) {
            return this.f4562i == lVar;
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean e() {
            return this.f4562i.getLifecycle().b().i(g.b.STARTED);
        }

        @Override // androidx.lifecycle.j
        public void g(l lVar, g.a aVar) {
            g.b b10 = this.f4562i.getLifecycle().b();
            if (b10 == g.b.DESTROYED) {
                LiveData.this.m(this.f4566e);
                return;
            }
            g.b bVar = null;
            while (bVar != b10) {
                a(e());
                bVar = b10;
                b10 = this.f4562i.getLifecycle().b();
            }
        }
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f4552a) {
                obj = LiveData.this.f4557f;
                LiveData.this.f4557f = LiveData.f4551k;
            }
            LiveData.this.o(obj);
        }
    }

    /* loaded from: classes.dex */
    private class b extends LiveData<T>.c {
        b(s<? super T> sVar) {
            super(sVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean e() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class c {

        /* renamed from: e  reason: collision with root package name */
        final s<? super T> f4566e;

        /* renamed from: f  reason: collision with root package name */
        boolean f4567f;

        /* renamed from: g  reason: collision with root package name */
        int f4568g = -1;

        c(s<? super T> sVar) {
            this.f4566e = sVar;
        }

        void a(boolean z9) {
            if (z9 == this.f4567f) {
                return;
            }
            this.f4567f = z9;
            LiveData.this.b(z9 ? 1 : -1);
            if (this.f4567f) {
                LiveData.this.d(this);
            }
        }

        void c() {
        }

        boolean d(l lVar) {
            return false;
        }

        abstract boolean e();
    }

    public LiveData() {
        this.f4552a = new Object();
        this.f4553b = new m.b<>();
        this.f4554c = 0;
        Object obj = f4551k;
        this.f4557f = obj;
        this.f4561j = new a();
        this.f4556e = obj;
        this.f4558g = -1;
    }

    public LiveData(T t9) {
        this.f4552a = new Object();
        this.f4553b = new m.b<>();
        this.f4554c = 0;
        this.f4557f = f4551k;
        this.f4561j = new a();
        this.f4556e = t9;
        this.f4558g = 0;
    }

    static void a(String str) {
        if (l.c.f().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void c(LiveData<T>.c cVar) {
        if (cVar.f4567f) {
            if (!cVar.e()) {
                cVar.a(false);
                return;
            }
            int i10 = cVar.f4568g;
            int i11 = this.f4558g;
            if (i10 >= i11) {
                return;
            }
            cVar.f4568g = i11;
            cVar.f4566e.a((Object) this.f4556e);
        }
    }

    void b(int i10) {
        int i11 = this.f4554c;
        this.f4554c = i10 + i11;
        if (this.f4555d) {
            return;
        }
        this.f4555d = true;
        while (true) {
            try {
                int i12 = this.f4554c;
                if (i11 == i12) {
                    return;
                }
                boolean z9 = i11 == 0 && i12 > 0;
                boolean z10 = i11 > 0 && i12 == 0;
                if (z9) {
                    j();
                } else if (z10) {
                    k();
                }
                i11 = i12;
            } finally {
                this.f4555d = false;
            }
        }
    }

    void d(LiveData<T>.c cVar) {
        if (this.f4559h) {
            this.f4560i = true;
            return;
        }
        this.f4559h = true;
        do {
            this.f4560i = false;
            if (cVar == null) {
                m.b<s<? super T>, LiveData<T>.c>.d o10 = this.f4553b.o();
                while (o10.hasNext()) {
                    c((c) o10.next().getValue());
                    if (this.f4560i) {
                        break;
                    }
                }
            } else {
                c(cVar);
                cVar = null;
            }
        } while (this.f4560i);
        this.f4559h = false;
    }

    public T e() {
        T t9 = (T) this.f4556e;
        if (t9 != f4551k) {
            return t9;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f4558g;
    }

    public boolean g() {
        return this.f4554c > 0;
    }

    public void h(l lVar, s<? super T> sVar) {
        a("observe");
        if (lVar.getLifecycle().b() == g.b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(lVar, sVar);
        LiveData<T>.c v9 = this.f4553b.v(sVar, lifecycleBoundObserver);
        if (v9 != null && !v9.d(lVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (v9 != null) {
            return;
        }
        lVar.getLifecycle().a(lifecycleBoundObserver);
    }

    public void i(s<? super T> sVar) {
        a("observeForever");
        b bVar = new b(sVar);
        LiveData<T>.c v9 = this.f4553b.v(sVar, bVar);
        if (v9 instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (v9 != null) {
            return;
        }
        bVar.a(true);
    }

    protected void j() {
    }

    protected void k() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l(T t9) {
        boolean z9;
        synchronized (this.f4552a) {
            z9 = this.f4557f == f4551k;
            this.f4557f = t9;
        }
        if (z9) {
            l.c.f().c(this.f4561j);
        }
    }

    public void m(s<? super T> sVar) {
        a("removeObserver");
        LiveData<T>.c w9 = this.f4553b.w(sVar);
        if (w9 == null) {
            return;
        }
        w9.c();
        w9.a(false);
    }

    public void n(l lVar) {
        a("removeObservers");
        Iterator<Map.Entry<s<? super T>, LiveData<T>.c>> it = this.f4553b.iterator();
        while (it.hasNext()) {
            Map.Entry<s<? super T>, LiveData<T>.c> next = it.next();
            if (next.getValue().d(lVar)) {
                m(next.getKey());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o(T t9) {
        a("setValue");
        this.f4558g++;
        this.f4556e = t9;
        d(null);
    }
}
