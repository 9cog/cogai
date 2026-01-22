package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
/* compiled from: PG */
/* renamed from: oug  reason: default package */
/* loaded from: classes.dex */
public final class oug extends oyn {
    final /* synthetic */ oyz a;
    private final long c;
    private boolean d;
    private long e;
    private boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oug(oyz oyzVar, ozg ozgVar, long j) {
        super(ozgVar);
        ogo.e(ozgVar, "delegate");
        this.a = oyzVar;
        this.c = j;
    }

    private final IOException c(IOException iOException) {
        if (this.d) {
            return iOException;
        }
        this.d = true;
        return this.a.e(false, true, iOException);
    }

    @Override // defpackage.oyn, defpackage.ozg
    public final void bV(oyj oyjVar, long j) {
        if (!this.f) {
            long j2 = this.c;
            if (j2 != -1 && this.e + j > j2) {
                throw new ProtocolException("expected " + j2 + " bytes but received " + (this.e + j));
            }
            try {
                this.b.bV(oyjVar, j);
                this.e += j;
                return;
            } catch (IOException e) {
                throw c(e);
            }
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.oyn, defpackage.ozg, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f) {
            return;
        }
        this.f = true;
        long j = this.c;
        if (j != -1 && this.e != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            this.b.close();
            Void r0 = (Void) c(null);
        } catch (IOException e) {
            throw c(e);
        }
    }

    @Override // defpackage.oyn, defpackage.ozg, java.io.Flushable
    public final void flush() {
        try {
            this.b.flush();
        } catch (IOException e) {
            throw c(e);
        }
    }
}
