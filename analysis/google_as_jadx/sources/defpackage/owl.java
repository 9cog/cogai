package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: owl  reason: default package */
/* loaded from: classes.dex */
public final class owl implements ozi {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    private final oyl f;

    public owl(oyl oylVar) {
        ogo.e(oylVar, "source");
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
                this.e = 0;
                if ((this.b & 4) == 0) {
                    i = this.c;
                    int g = oty.g(this.f);
                    this.d = g;
                    this.a = g;
                    int z = oty.z(this.f.d());
                    this.b = oty.z(this.f.d());
                    if (owm.a.isLoggable(Level.FINE)) {
                        Logger logger = owm.a;
                        oym oymVar = ovt.a;
                        logger.fine(ovt.b(true, this.c, this.a, z, this.b));
                    }
                    f = this.f.f() & Integer.MAX_VALUE;
                    this.c = f;
                    if (z != 9) {
                        throw new IOException(z + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long b = this.f.b(oyjVar, Math.min(8192L, i2));
                if (b != -1) {
                    this.d -= (int) b;
                    return b;
                }
            }
            return -1L;
        } while (f == i);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
