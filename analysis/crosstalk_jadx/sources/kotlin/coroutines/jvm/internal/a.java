package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import o7.k;
import o7.l;
import o7.r;
/* loaded from: classes.dex */
public abstract class a implements q7.d<Object>, e, Serializable {
    private final q7.d<Object> completion;

    public a(q7.d<Object> dVar) {
        this.completion = dVar;
    }

    public q7.d<r> create(Object obj, q7.d<?> completion) {
        kotlin.jvm.internal.k.e(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public q7.d<r> create(q7.d<?> completion) {
        kotlin.jvm.internal.k.e(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public e getCallerFrame() {
        q7.d<Object> dVar = this.completion;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    public final q7.d<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return g.d(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    protected void releaseIntercepted() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q7.d
    public final void resumeWith(Object obj) {
        Object invokeSuspend;
        Object c10;
        q7.d dVar = this;
        while (true) {
            h.b(dVar);
            a aVar = (a) dVar;
            q7.d dVar2 = aVar.completion;
            kotlin.jvm.internal.k.b(dVar2);
            try {
                invokeSuspend = aVar.invokeSuspend(obj);
                c10 = r7.d.c();
            } catch (Throwable th) {
                k.a aVar2 = o7.k.f12370e;
                obj = o7.k.a(l.a(th));
            }
            if (invokeSuspend == c10) {
                return;
            }
            obj = o7.k.a(invokeSuspend);
            aVar.releaseIntercepted();
            if (!(dVar2 instanceof a)) {
                dVar2.resumeWith(obj);
                return;
            }
            dVar = dVar2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }
}
