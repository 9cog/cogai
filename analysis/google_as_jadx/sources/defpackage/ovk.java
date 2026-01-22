package defpackage;
/* compiled from: PG */
/* renamed from: ovk  reason: default package */
/* loaded from: classes.dex */
final class ovk implements ozg {
    final /* synthetic */ ovm a;
    private final oyp b;
    private boolean c;

    public ovk(ovm ovmVar) {
        this.a = ovmVar;
        this.b = new oyp(ovmVar.d.a());
    }

    @Override // defpackage.ozg
    public final ozk a() {
        return this.b;
    }

    @Override // defpackage.ozg
    public final void bV(oyj oyjVar, long j) {
        if (!this.c) {
            oty.B(oyjVar.b, j);
            this.a.d.bV(oyjVar, j);
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.ozg, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.c) {
            return;
        }
        this.c = true;
        ovm.l(this.b);
        this.a.e = 3;
    }

    @Override // defpackage.ozg, java.io.Flushable
    public final void flush() {
        if (this.c) {
            return;
        }
        this.a.d.flush();
    }
}
