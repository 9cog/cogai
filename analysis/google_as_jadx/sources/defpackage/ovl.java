package defpackage;
/* compiled from: PG */
/* renamed from: ovl  reason: default package */
/* loaded from: classes.dex */
final class ovl extends ovg {
    private boolean c;

    public ovl(ovm ovmVar) {
        super(ovmVar);
    }

    @Override // defpackage.ovg, defpackage.ozi
    public final long b(oyj oyjVar, long j) {
        if (!this.a) {
            if (this.c) {
                return -1L;
            }
            long b = super.b(oyjVar, 8192L);
            if (b == -1) {
                this.c = true;
                c();
                return -1L;
            }
            return b;
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a) {
            return;
        }
        if (!this.c) {
            c();
        }
        d();
    }
}
