package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: hph  reason: default package */
/* loaded from: classes.dex */
public final class hph extends hpd {
    public boolean b;
    public volatile boolean c;
    public Object d;
    public Exception e;
    public final Object a = new Object();
    public final nvp f = new nvp();

    private final void h() {
        boolean z;
        String str;
        if (this.b) {
            synchronized (this.a) {
                z = this.b;
            }
            if (z) {
                Exception a = a();
                if (a == null) {
                    if (!c()) {
                        if (this.c) {
                            str = "cancellation";
                        } else {
                            str = "unknown issue";
                        }
                    } else {
                        str = "result ".concat(String.valueOf(String.valueOf(b())));
                    }
                } else {
                    str = "failure";
                }
                throw new hoy("Complete with: ".concat(str), a);
            }
            throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
    }

    @Override // defpackage.hpd
    public final Exception a() {
        Exception exc;
        synchronized (this.a) {
            exc = this.e;
        }
        return exc;
    }

    @Override // defpackage.hpd
    public final Object b() {
        Object obj;
        synchronized (this.a) {
            grx.l(this.b, "Task is not yet complete");
            if (!this.c) {
                Exception exc = this.e;
                if (exc == null) {
                    obj = this.d;
                } else {
                    throw new hpc(exc);
                }
            } else {
                throw new CancellationException("Task is already canceled.");
            }
        }
        return obj;
    }

    @Override // defpackage.hpd
    public final boolean c() {
        boolean z;
        synchronized (this.a) {
            z = false;
            if (this.b && !this.c && this.e == null) {
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.hpd
    public final void d(Executor executor, hpb hpbVar) {
        this.f.c(new hpa(executor, hpbVar));
        e();
    }

    public final void e() {
        synchronized (this.a) {
            if (!this.b) {
                return;
            }
            this.f.d(this);
        }
    }

    public final void f(Exception exc) {
        a.x(exc, "Exception must not be null");
        synchronized (this.a) {
            h();
            this.b = true;
            this.e = exc;
        }
        this.f.d(this);
    }

    public final void g(Object obj) {
        synchronized (this.a) {
            h();
            this.b = true;
            this.d = obj;
        }
        this.f.d(this);
    }
}
