package defpackage;

import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: oac  reason: default package */
/* loaded from: classes.dex */
final class oac implements ozi {
    int a;
    byte b;
    int c;
    int d;
    short e;
    private final oyl f;

    public oac(oyl oylVar) {
        this.f = oylVar;
    }

    @Override // defpackage.ozi
    public final ozk a() {
        return this.f.a();
    }

    @Override // defpackage.ozi
    public final long b(oyj oyjVar, long j) {
        int i;
        int f;
        do {
            int i2 = this.d;
            if (i2 == 0) {
                this.f.y(this.e);
                this.e = (short) 0;
                if ((this.b & 4) == 0) {
                    i = this.c;
                    int b = oag.b(this.f);
                    this.d = b;
                    this.a = b;
                    this.b = (byte) (this.f.d() & 255);
                    boolean isLoggable = oag.a.isLoggable(Level.FINE);
                    byte d = (byte) (this.f.d() & 255);
                    if (isLoggable) {
                        oag.a.logp(Level.FINE, "io.grpc.okhttp.internal.framed.Http2$ContinuationSource", "readContinuationHeader", oad.a(true, this.c, this.a, d, this.b));
                    }
                    f = this.f.f() & Integer.MAX_VALUE;
                    this.c = f;
                    if (d != 9) {
                        throw oag.c("%s != TYPE_CONTINUATION", Byte.valueOf(d));
                    }
                }
            } else {
                long b2 = this.f.b(oyjVar, Math.min(8192L, i2));
                if (b2 != -1) {
                    this.d -= (int) b2;
                    return b2;
                }
            }
            return -1L;
        } while (f == i);
        throw oag.c("TYPE_CONTINUATION streamId changed", new Object[0]);
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
