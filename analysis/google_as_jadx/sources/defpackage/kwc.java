package defpackage;
/* compiled from: PG */
/* renamed from: kwc  reason: default package */
/* loaded from: classes.dex */
public final class kwc implements Runnable, kwm {
    private kwl a;
    private kwl b;
    private final boolean c = jxe.c(Thread.currentThread());
    private boolean d;
    private boolean e;
    private boolean f;

    public kwc(kwl kwlVar, boolean z) {
        this.f = false;
        this.a = kwlVar;
        this.b = kwlVar;
        this.f = z;
    }

    private final void b() {
        this.d = true;
        boolean z = this.c;
        kwl kwlVar = this.a;
        if (z && !this.e) {
            jxe.b();
        }
        kwlVar.j();
        this.a = null;
    }

    public final void a(man manVar) {
        if (!this.d) {
            if (!this.e) {
                this.e = true;
                this.a.k();
                manVar.c(this, lzj.a);
                return;
            }
            throw new IllegalStateException("Signal is already attached to future");
        }
        throw new IllegalStateException("Span was already closed. Did you attach it to a future after calling Tracer.endSpan()?");
    }

    @Override // defpackage.kwm, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        kwl kwlVar = this.b;
        try {
            this.b = null;
            if (!this.e) {
                if (!this.d) {
                    b();
                } else {
                    throw new IllegalStateException("Span was already closed!");
                }
            }
            if (kwlVar != null) {
                kwlVar.close();
            }
            if (this.f) {
                kvr.d(kwa.a);
            }
        } catch (Throwable th) {
            if (kwlVar != null) {
                try {
                    kwlVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.d && this.e) {
            b();
            return;
        }
        jxe.a().post(new Runnable() { // from class: kwb
            @Override // java.lang.Runnable
            public final void run() {
                throw new IllegalStateException("Span was closed by an invalid call to SpanEndSignal.run()");
            }
        });
    }
}
