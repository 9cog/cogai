package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: lxz  reason: default package */
/* loaded from: classes.dex */
public abstract class lxz extends lzu implements Runnable {
    man a;
    Class b;
    Object c;

    public lxz(man manVar, Class cls, Object obj) {
        hgz.at(manVar);
        this.a = manVar;
        this.b = cls;
        this.c = obj;
    }

    public static man g(man manVar, Class cls, kza kzaVar, Executor executor) {
        lxy lxyVar = new lxy(manVar, cls, kzaVar);
        manVar.c(lxyVar, mgb.D(executor, lxyVar));
        return lxyVar;
    }

    public static man h(man manVar, Class cls, lzc lzcVar, Executor executor) {
        lxx lxxVar = new lxx(manVar, cls, lzcVar);
        manVar.c(lxxVar, mgb.D(executor, lxxVar));
        return lxxVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lyo
    public final String a() {
        String str;
        man manVar = this.a;
        Class cls = this.b;
        Object obj = this.c;
        String a = super.a();
        if (manVar != null) {
            str = bfn.c(manVar, "inputFuture=[", "], ");
        } else {
            str = "";
        }
        if (cls != null && obj != null) {
            String obj2 = cls.toString();
            String obj3 = obj.toString();
            return str + "exceptionType=[" + obj2 + "], fallback=[" + obj3 + "]";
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
        this.c = null;
    }

    public abstract Object e(Object obj, Throwable th);

    public abstract void f(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        Object obj;
        man manVar = this.a;
        Class cls = this.b;
        Object obj2 = this.c;
        boolean z3 = true;
        if (manVar == null) {
            z = true;
        } else {
            z = false;
        }
        if (cls == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = z | z2;
        if (obj2 != null) {
            z3 = false;
        }
        if (!(z3 | z4) && !isCancelled()) {
            this.a = null;
            try {
                if (manVar instanceof mbl) {
                    th = ((mbl) manVar).j();
                } else {
                    th = null;
                }
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = new NullPointerException("Future type " + String.valueOf(manVar.getClass()) + " threw " + String.valueOf(e.getClass()) + " without a cause");
                }
                th = cause;
            } catch (Throwable th) {
                th = th;
            }
            if (th == null) {
                obj = mgb.P(manVar);
                if (th != null) {
                    d(obj);
                    return;
                } else if (cls.isInstance(th)) {
                    try {
                        Object e2 = e(obj2, th);
                        this.b = null;
                        this.c = null;
                        f(e2);
                        return;
                    } catch (Throwable th2) {
                        try {
                            mgb.A(th2);
                            n(th2);
                            return;
                        } finally {
                            this.b = null;
                            this.c = null;
                        }
                    }
                } else {
                    p(manVar);
                    return;
                }
            }
            obj = null;
            if (th != null) {
            }
        }
    }
}
