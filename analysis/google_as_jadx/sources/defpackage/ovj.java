package defpackage;

import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ovj  reason: default package */
/* loaded from: classes.dex */
public final class ovj extends ovg {
    final /* synthetic */ ovm c;
    private long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ovj(ovm ovmVar, long j) {
        super(ovmVar);
        this.c = ovmVar;
        this.d = j;
        if (j == 0) {
            c();
        }
    }

    @Override // defpackage.ovg, defpackage.ozi
    public final long b(oyj oyjVar, long j) {
        if (!this.a) {
            long j2 = this.d;
            if (j2 == 0) {
                return -1L;
            }
            long b = super.b(oyjVar, Math.min(j2, 8192L));
            if (b != -1) {
                long j3 = this.d - b;
                this.d = j3;
                if (j3 == 0) {
                    c();
                }
                return b;
            }
            this.c.b.e();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            c();
            throw protocolException;
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a) {
            return;
        }
        if (this.d != 0 && !oty.D(this, TimeUnit.MILLISECONDS)) {
            this.c.b.e();
            c();
        }
        d();
    }
}
