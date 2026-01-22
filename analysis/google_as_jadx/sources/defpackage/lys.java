package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: lys  reason: default package */
/* loaded from: classes.dex */
public abstract class lys extends lzu implements Runnable {
    man a;
    Object b;

    public lys(man manVar, Object obj) {
        hgz.at(manVar);
        this.a = manVar;
        this.b = obj;
    }

    public static man g(man manVar, kza kzaVar, Executor executor) {
        lyr lyrVar = new lyr(manVar, kzaVar);
        manVar.c(lyrVar, mgb.D(executor, lyrVar));
        return lyrVar;
    }

    public static man h(man manVar, lzc lzcVar, Executor executor) {
        hgz.at(executor);
        lyq lyqVar = new lyq(manVar, lzcVar);
        manVar.c(lyqVar, mgb.D(executor, lyqVar));
        return lyqVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lyo
    public final String a() {
        String str;
        man manVar = this.a;
        Object obj = this.b;
        String a = super.a();
        if (manVar != null) {
            str = bfn.c(manVar, "inputFuture=[", "], ");
        } else {
            str = "";
        }
        if (obj != null) {
            String obj2 = obj.toString();
            return str + "function=[" + obj2 + "]";
        } else if (a != null) {
            return str.concat(a);
        } else {
            return null;
        }
    }

    @Override // defpackage.lyo
    protected final void b() {
        m(this.a);
        this.a = null;
        this.b = null;
    }

    public abstract Object e(Object obj, Object obj2);

    public abstract void f(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        man manVar = this.a;
        Object obj = this.b;
        boolean isCancelled = isCancelled();
        boolean z2 = true;
        if (manVar == null) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = isCancelled | z;
        if (obj != null) {
            z2 = false;
        }
        if (z3 | z2) {
            return;
        }
        this.a = null;
        if (!manVar.isCancelled()) {
            try {
                try {
                    Object e = e(obj, mgb.P(manVar));
                    this.b = null;
                    f(e);
                    return;
                } catch (Throwable th) {
                    try {
                        mgb.A(th);
                        n(th);
                        return;
                    } finally {
                        this.b = null;
                    }
                }
            } catch (Error e2) {
                n(e2);
                return;
            } catch (CancellationException unused) {
                cancel(false);
                return;
            } catch (ExecutionException e3) {
                n(e3.getCause());
                return;
            } catch (Exception e4) {
                n(e4);
                return;
            }
        }
        p(manVar);
    }
}
