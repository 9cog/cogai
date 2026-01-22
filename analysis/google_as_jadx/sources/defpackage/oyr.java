package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
/* compiled from: PG */
/* renamed from: oyr  reason: default package */
/* loaded from: classes.dex */
public final class oyr implements ozi {
    private final oyl a;
    private final Inflater b;
    private int c;
    private boolean d;

    public oyr(oyl oylVar, Inflater inflater) {
        this.a = oylVar;
        this.b = inflater;
    }

    @Override // defpackage.ozi
    public final ozk a() {
        return this.a.a();
    }

    @Override // defpackage.ozi
    public final long b(oyj oyjVar, long j) {
        do {
            long c = c(oyjVar);
            if (c > 0) {
                return c;
            }
            if (this.b.finished() || this.b.needsDictionary()) {
                return -1L;
            }
        } while (!this.a.z());
        throw new EOFException("source exhausted prematurely");
    }

    public final long c(oyj oyjVar) {
        if (!this.d) {
            try {
                ozd t = oyjVar.t(1);
                int min = (int) Math.min(8192L, 8192 - t.c);
                if (this.b.needsInput() && !this.a.z()) {
                    ozd ozdVar = ((ozc) this.a).b.a;
                    ogo.b(ozdVar);
                    int i = ozdVar.c;
                    int i2 = ozdVar.b;
                    int i3 = i - i2;
                    this.c = i3;
                    this.b.setInput(ozdVar.a, i2, i3);
                }
                int inflate = this.b.inflate(t.a, t.c, min);
                int i4 = this.c;
                if (i4 != 0) {
                    int remaining = i4 - this.b.getRemaining();
                    this.c -= remaining;
                    this.a.y(remaining);
                }
                if (inflate > 0) {
                    t.c += inflate;
                    long j = inflate;
                    oyjVar.b += j;
                    return j;
                } else if (t.b == t.c) {
                    oyjVar.a = t.a();
                    oze.b(t);
                    return 0L;
                } else {
                    return 0L;
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        this.a.close();
    }
}
