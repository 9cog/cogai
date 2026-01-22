package defpackage;

import java.io.OutputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oyv  reason: default package */
/* loaded from: classes.dex */
public final class oyv implements ozg {
    private final OutputStream a;
    private final ozk b;

    public oyv(OutputStream outputStream, ozk ozkVar) {
        ogo.e(outputStream, "out");
        this.a = outputStream;
        this.b = ozkVar;
    }

    @Override // defpackage.ozg
    public final ozk a() {
        return this.b;
    }

    @Override // defpackage.ozg
    public final void bV(oyj oyjVar, long j) {
        nxl.v(oyjVar.b, 0L, j);
        while (j > 0) {
            this.b.g();
            ozd ozdVar = oyjVar.a;
            ogo.b(ozdVar);
            int min = (int) Math.min(j, ozdVar.c - ozdVar.b);
            this.a.write(ozdVar.a, ozdVar.b, min);
            int i = ozdVar.b + min;
            ozdVar.b = i;
            long j2 = min;
            oyjVar.b -= j2;
            j -= j2;
            if (i == ozdVar.c) {
                oyjVar.a = ozdVar.a();
                oze.b(ozdVar);
            }
        }
    }

    @Override // defpackage.ozg, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.ozg, java.io.Flushable
    public final void flush() {
        this.a.flush();
    }

    public final String toString() {
        return "sink(" + this.a + ")";
    }
}
