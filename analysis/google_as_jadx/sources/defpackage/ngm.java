package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
/* compiled from: PG */
/* renamed from: ngm  reason: default package */
/* loaded from: classes.dex */
public final class ngm extends ngt implements Closeable {
    public final ngu a;
    public ScheduledFuture b;
    private final ngt h;
    private ArrayList i;
    private ngn j;
    private Throwable k;
    private boolean l;

    public ngm(ngt ngtVar) {
        super(ngtVar, ngtVar.f);
        this.a = ngtVar.b();
        this.h = new ngt(this, this.f);
    }

    @Override // defpackage.ngt
    public final ngt a() {
        return this.h.a();
    }

    @Override // defpackage.ngt
    public final ngu b() {
        return this.a;
    }

    @Override // defpackage.ngt
    public final Throwable c() {
        if (i()) {
            return this.k;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        j(null);
    }

    @Override // defpackage.ngt
    public final void d(ngn ngnVar, Executor executor) {
        a.x(executor, "executor");
        e(new ngp(executor, ngnVar, this));
    }

    public final void e(ngp ngpVar) {
        synchronized (this) {
            if (i()) {
                ngpVar.a();
            } else {
                ArrayList arrayList = this.i;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList();
                    this.i = arrayList2;
                    arrayList2.add(ngpVar);
                    ngm ngmVar = this.e;
                    if (ngmVar != null) {
                        this.j = new ngk(this);
                        ngmVar.e(new ngp(ngo.a, this.j, this));
                    }
                } else {
                    arrayList.add(ngpVar);
                }
            }
        }
    }

    @Override // defpackage.ngt
    public final void f(ngt ngtVar) {
        this.h.f(ngtVar);
    }

    @Override // defpackage.ngt
    public final void g(ngn ngnVar) {
        h(ngnVar, this);
    }

    public final void h(ngn ngnVar, ngt ngtVar) {
        synchronized (this) {
            ArrayList arrayList = this.i;
            if (arrayList != null) {
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    ngp ngpVar = (ngp) this.i.get(size);
                    if (ngpVar.a == ngnVar && ngpVar.b == ngtVar) {
                        this.i.remove(size);
                        break;
                    }
                }
                if (this.i.isEmpty()) {
                    ngm ngmVar = this.e;
                    if (ngmVar != null) {
                        ngmVar.h(this.j, ngmVar);
                    }
                    this.j = null;
                    this.i = null;
                }
            }
        }
    }

    @Override // defpackage.ngt
    public final boolean i() {
        synchronized (this) {
            if (this.l) {
                return true;
            }
            if (super.i()) {
                j(super.c());
                return true;
            }
            return false;
        }
    }

    public final void j(Throwable th) {
        int i;
        boolean z;
        ScheduledFuture scheduledFuture;
        synchronized (this) {
            if (!this.l) {
                z = true;
                this.l = true;
                scheduledFuture = this.b;
                if (scheduledFuture != null) {
                    this.b = null;
                } else {
                    scheduledFuture = null;
                }
                this.k = th;
            } else {
                z = false;
                scheduledFuture = null;
            }
        }
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        if (z) {
            synchronized (this) {
                ArrayList arrayList = this.i;
                if (arrayList == null) {
                    return;
                }
                ngn ngnVar = this.j;
                this.j = null;
                this.i = null;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ngp ngpVar = (ngp) arrayList.get(i2);
                    if (ngpVar.b == this) {
                        ngpVar.a();
                    }
                }
                int size2 = arrayList.size();
                for (i = 0; i < size2; i++) {
                    ngp ngpVar2 = (ngp) arrayList.get(i);
                    if (ngpVar2.b != this) {
                        ngpVar2.a();
                    }
                }
                ngm ngmVar = this.e;
                if (ngmVar != null) {
                    ngmVar.h(ngnVar, ngmVar);
                }
            }
        }
    }

    public ngm(ngt ngtVar, ngu nguVar) {
        super(ngtVar, ngtVar.f);
        this.a = nguVar;
        this.h = new ngt(this, this.f);
    }
}
