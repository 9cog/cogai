package defpackage;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nye  reason: default package */
/* loaded from: classes.dex */
public final class nye implements nzx {
    private static final Logger d = Logger.getLogger(nyu.class.getName());
    public final nyd a;
    public final nzx b;
    public final par c = new par(Level.FINE, nyu.class);

    public nye(nyd nydVar, nzx nzxVar) {
        this.a = nydVar;
        this.b = nzxVar;
    }

    @Override // defpackage.nzx
    public final void a() {
        throw null;
    }

    @Override // defpackage.nzx
    public final void b(boolean z, int i, oyj oyjVar, int i2) {
        throw null;
    }

    @Override // defpackage.nzx
    public final void c() {
        try {
            this.b.c();
        } catch (IOException e) {
            this.a.a(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Level level;
        try {
            this.b.close();
        } catch (IOException e) {
            Class<?> cls = e.getClass();
            Logger logger = d;
            if (cls.equals(IOException.class)) {
                level = Level.FINE;
            } else {
                level = Level.INFO;
            }
            logger.logp(level, "io.grpc.okhttp.ExceptionHandlingFrameWriter", "close", "Failed closing connection", (Throwable) e);
        }
    }

    @Override // defpackage.nzx
    public final void d(boolean z, int i, int i2) {
        long j = i << 32;
        long j2 = i2 & 4294967295L;
        if (z) {
            par parVar = this.c;
            if (parVar.a()) {
                long j3 = j | j2;
                Object obj = parVar.b;
                Logger logger = (Logger) obj;
                logger.logp((Level) parVar.a, "io.grpc.okhttp.OkHttpFrameLogger", "logPingAck", nxl.h(2) + " PING: ack=true bytes=" + j3);
            }
        } else {
            this.c.d(2, j | j2);
        }
        try {
            nzx nzxVar = this.b;
            if (z) {
                ((nyf) nzxVar).b.h++;
            }
            ((nyf) nzxVar).a.d(z, i, i2);
        } catch (IOException e) {
            this.a.a(e);
        }
    }

    @Override // defpackage.nzx
    public final void e(int i, nzw nzwVar) {
        this.c.e(2, i, nzwVar);
        try {
            nzx nzxVar = this.b;
            ((nyf) nzxVar).b.h++;
            ((nyf) nzxVar).a.e(i, nzwVar);
        } catch (IOException e) {
            this.a.a(e);
        }
    }

    @Override // defpackage.nzx
    public final void f(int i, long j) {
        this.c.f(2, i, j);
        try {
            ((nyf) this.b).a.f(i, j);
        } catch (IOException e) {
            this.a.a(e);
        }
    }

    @Override // defpackage.nzx
    public final void g(nzw nzwVar, byte[] bArr) {
        this.c.c(2, 0, nzwVar, oym.f(bArr));
        try {
            ((nyf) this.b).a.g(nzwVar, bArr);
            this.b.c();
        } catch (IOException e) {
            this.a.a(e);
        }
    }

    @Override // defpackage.nzx
    public final void h(int i, List list) {
        throw null;
    }

    @Override // defpackage.nzx
    public final void i(out outVar) {
        throw null;
    }

    @Override // defpackage.nzx
    public final void j(out outVar) {
        throw null;
    }
}
