package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: qo  reason: default package */
/* loaded from: classes.dex */
public final class qo {
    public Object a;
    public qs b;
    public qv c = new qv();
    public boolean d;

    public final void a(Runnable runnable, Executor executor) {
        qv qvVar = this.c;
        if (qvVar != null) {
            qvVar.c(runnable, executor);
        }
    }

    public final void b() {
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void c(Object obj) {
        this.d = true;
        qs qsVar = this.b;
        if (qsVar != null && qsVar.b.e(obj)) {
            b();
        }
    }

    public final void d(Throwable th) {
        this.d = true;
        qs qsVar = this.b;
        if (qsVar != null && qsVar.a(th)) {
            b();
        }
    }

    protected final void finalize() {
        qv qvVar;
        qs qsVar = this.b;
        if (qsVar != null && !qsVar.isDone()) {
            Object obj = this.a;
            Objects.toString(obj);
            qsVar.a(new qp("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(obj))));
        }
        if (!this.d && (qvVar = this.c) != null) {
            qvVar.e(null);
        }
    }
}
