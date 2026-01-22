package defpackage;

import java.io.IOException;
import java.net.Socket;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nyc  reason: default package */
/* loaded from: classes.dex */
public final class nyc implements ozg {
    public final nyd c;
    public ozg f;
    public Socket g;
    public int h;
    public int i;
    private final nwi j;
    private boolean l;
    public final Object a = new Object();
    public final oyj b = new oyj();
    public boolean d = false;
    public boolean e = false;
    private boolean k = false;

    public nyc(nwi nwiVar, nyd nydVar) {
        a.x(nwiVar, "executor");
        this.j = nwiVar;
        this.c = nydVar;
    }

    @Override // defpackage.ozg
    public final ozk a() {
        return ozk.j;
    }

    @Override // defpackage.ozg
    public final void bV(oyj oyjVar, long j) {
        if (!this.k) {
            int i = obq.a;
            synchronized (this.a) {
                this.b.bV(oyjVar, j);
                int i2 = this.i + this.h;
                this.i = i2;
                boolean z = false;
                this.h = 0;
                if (!this.l && i2 > 10000) {
                    this.l = true;
                    z = true;
                } else {
                    if (!this.d && !this.e && this.b.g() > 0) {
                        this.d = true;
                    }
                    return;
                }
                if (z) {
                    try {
                        this.g.close();
                        return;
                    } catch (IOException e) {
                        this.c.a(e);
                        return;
                    }
                }
                this.j.execute(new nxy(this));
                return;
            }
        }
        throw new IOException("closed");
    }

    @Override // defpackage.ozg, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.k) {
            return;
        }
        this.k = true;
        this.j.execute(new nya(this));
    }

    @Override // defpackage.ozg, java.io.Flushable
    public final void flush() {
        if (!this.k) {
            int i = obq.a;
            synchronized (this.a) {
                if (this.e) {
                    return;
                }
                this.e = true;
                this.j.execute(new nxz(this));
                return;
            }
        }
        throw new IOException("closed");
    }
}
