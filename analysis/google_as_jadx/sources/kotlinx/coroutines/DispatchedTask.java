package kotlinx.coroutines;

import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.scheduling.Task;
/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class DispatchedTask extends Task {
    public int e;

    public DispatchedTask(int i) {
        super(0L, false);
        this.e = i;
    }

    public final void F(Throwable th) {
        ogy.Y(l().e(), new okj(a.al(this, "Fatal exception in coroutines machinery for ", ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers"), th));
    }

    public abstract Object g();

    public Throwable k(Object obj) {
        ojv ojvVar;
        if (obj instanceof ojv) {
            ojvVar = (ojv) obj;
        } else {
            ojvVar = null;
        }
        if (ojvVar == null) {
            return null;
        }
        return ojvVar.b;
    }

    public abstract oei l();

    /* JADX WARN: Type inference failed for: r1v1, types: [oei, oey] */
    @Override // java.lang.Runnable
    public final void run() {
        omk omkVar;
        boolean z = okk.a;
        try {
            oei l = l();
            ogo.c(l, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) l;
            ?? r1 = dispatchedContinuation.b;
            Object obj = dispatchedContinuation.d;
            oeo e = r1.e();
            Object b = oru.b(e, obj);
            olm olmVar = null;
            if (b != oru.a) {
                omkVar = okb.c(r1, e, b);
            } else {
                omkVar = null;
            }
            oeo e2 = r1.e();
            Object g = g();
            Throwable k = k(g);
            if (k == null && okl.i(this.e)) {
                olmVar = (olm) e2.get(olm.c);
            }
            if (olmVar != null && !olmVar.t()) {
                Throwable p = olmVar.p();
                y(p);
                if (okk.b) {
                    p = orq.a(p, r1);
                }
                r1.bN(obr.j(p));
            } else if (k != null) {
                r1.bN(obr.j(k));
            } else {
                r1.bN(c(g));
            }
            if (omkVar != null && !omkVar.S()) {
                return;
            }
            oru.c(e, b);
        } catch (Throwable th) {
            F(th);
        }
    }

    public Object c(Object obj) {
        return obj;
    }

    public void y(Throwable th) {
    }
}
