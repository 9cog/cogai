package defpackage;

import java.io.IOException;
import java.io.InputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oys  reason: default package */
/* loaded from: classes.dex */
public final class oys implements ozi {
    private final InputStream a;
    private final ozk b;

    public oys(InputStream inputStream, ozk ozkVar) {
        ogo.e(inputStream, "input");
        this.a = inputStream;
        this.b = ozkVar;
    }

    @Override // defpackage.ozi
    public final ozk a() {
        return this.b;
    }

    @Override // defpackage.ozi
    public final long b(oyj oyjVar, long j) {
        try {
            this.b.g();
            ozd t = oyjVar.t(1);
            int read = this.a.read(t.a, t.c, (int) Math.min(j, 8192 - t.c));
            if (read == -1) {
                if (t.b == t.c) {
                    oyjVar.a = t.a();
                    oze.b(t);
                    return -1L;
                }
                return -1L;
            }
            t.c += read;
            long j2 = read;
            oyjVar.b += j2;
            return j2;
        } catch (AssertionError e) {
            if (oyt.e(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final String toString() {
        return "source(" + this.a + ")";
    }
}
