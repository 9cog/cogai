package defpackage;
/* compiled from: PG */
/* renamed from: ovh  reason: default package */
/* loaded from: classes.dex */
final class ovh implements ozg {
    final /* synthetic */ ovm a;
    private final oyp b;
    private boolean c;

    public ovh(ovm ovmVar) {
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
            oza ozaVar = (oza) this.a.d;
            if (!ozaVar.c) {
                ozaVar.b.Q(j);
                ozaVar.c();
                this.a.d.S("\r\n");
                this.a.d.bV(oyjVar, j);
                this.a.d.S("\r\n");
                return;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.ozg, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.d.S("0\r\n\r\n");
        ovm.l(this.b);
        this.a.e = 3;
    }

    @Override // defpackage.ozg, java.io.Flushable
    public final synchronized void flush() {
        if (this.c) {
            return;
        }
        this.a.d.flush();
    }
}
