package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: osc  reason: default package */
/* loaded from: classes.dex */
public final class osc extends old implements Executor {
    public static final osc a = new osc();
    private static final okd d;

    static {
        okd okdVar = osg.a;
        int B = okl.B("kotlinx.coroutines.io.parallelism", ogl.i(64, ors.a), 0, 0, 12);
        ogy.ae(B);
        if (B < osf.d) {
            ogy.ae(B);
            okdVar = new ore(okdVar, B);
        }
        d = okdVar;
    }

    private osc() {
    }

    @Override // defpackage.okd
    public final void a(oeo oeoVar, Runnable runnable) {
        d.a(oeoVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        a(oep.a, runnable);
    }

    @Override // defpackage.okd
    public final void f(oeo oeoVar, Runnable runnable) {
        d.f(oeoVar, runnable);
    }

    @Override // defpackage.okd
    public final String toString() {
        return "Dispatchers.IO";
    }
}
