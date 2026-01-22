package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: oqj  reason: default package */
/* loaded from: classes.dex */
public final class oqj implements man {
    private final olm a;
    private final mbc b = new mbc();
    private boolean c;

    public oqj(olm olmVar) {
        this.a = olmVar;
    }

    private static final void d(Object obj) {
        if (!(obj instanceof oqi)) {
            return;
        }
        throw new CancellationException().initCause(((oqi) obj).a);
    }

    public final void a(Object obj) {
        this.b.d(obj);
    }

    public final void b(Throwable th) {
        if (th instanceof CancellationException) {
            this.b.d(new oqi((CancellationException) th));
        } else if (this.b.n(th)) {
            this.c = true;
        }
    }

    @Override // defpackage.man
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        if (this.b.cancel(z)) {
            this.a.s(null);
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj = this.b.get();
        d(obj);
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        if (this.b.isCancelled()) {
            return true;
        }
        if (isDone() && !this.c) {
            try {
            } catch (CancellationException unused) {
                return true;
            } catch (ExecutionException unused2) {
                this.c = true;
            }
            if (a.i(this.b) instanceof oqi) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isDone()) {
            try {
                Object i = a.i(this.b);
                if (i instanceof oqi) {
                    CancellationException cancellationException = ((oqi) i).a;
                    sb.append("CANCELLED, cause=[" + cancellationException + "]");
                } else {
                    sb.append(a.al(i, "SUCCESS, result=[", "]"));
                }
            } catch (CancellationException unused) {
                sb.append("CANCELLED");
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                sb.append("FAILURE, cause=[" + cause + "]");
            } catch (Throwable th) {
                sb.append("UNKNOWN, cause=[" + th.getClass() + " thrown from get()]");
            }
        } else {
            mbc mbcVar = this.b;
            sb.append("PENDING, delegate=[" + mbcVar + "]");
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        Object obj = this.b.get(j, timeUnit);
        d(obj);
        return obj;
    }
}
