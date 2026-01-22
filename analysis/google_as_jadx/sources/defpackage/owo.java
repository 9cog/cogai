package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: owo  reason: default package */
/* loaded from: classes.dex */
public final class owo implements ozi {
    public final long a;
    public boolean b;
    public final oyj c = new oyj();
    public final oyj d = new oyj();
    public boolean e;
    final /* synthetic */ owq f;

    public owo(owq owqVar, long j, boolean z) {
        this.f = owqVar;
        this.a = j;
        this.b = z;
    }

    @Override // defpackage.ozi
    public final ozk a() {
        return this.f.i;
    }

    @Override // defpackage.ozi
    public final long b(oyj oyjVar, long j) {
        Throwable th;
        Throwable th2;
        boolean z;
        long j2;
        do {
            owq owqVar = this.f;
            synchronized (owqVar) {
                owqVar.i.e();
                th = null;
                if (owqVar.b() != null && !this.b) {
                    th2 = owqVar.k;
                    if (th2 == null) {
                        ovo b = owqVar.b();
                        ogo.b(b);
                        th2 = new oww(b);
                    }
                } else {
                    th2 = null;
                }
                if (!this.e) {
                    oyj oyjVar2 = this.d;
                    long j3 = oyjVar2.b;
                    z = false;
                    if (j3 > 0) {
                        j2 = oyjVar2.b(oyjVar, Math.min(8192L, j3));
                        long j4 = owqVar.c + j2;
                        owqVar.c = j4;
                        long j5 = j4 - owqVar.d;
                        if (th2 == null) {
                            owj owjVar = owqVar.b;
                            if (j5 >= owjVar.q.c() / 2) {
                                owjVar.l(owqVar.a, j5);
                                owqVar.d = owqVar.c;
                            }
                        } else {
                            th = th2;
                        }
                    } else {
                        if (!this.b && th2 == null) {
                            owqVar.k();
                            z = true;
                        } else {
                            th = th2;
                        }
                        j2 = -1;
                    }
                    owqVar.i.b();
                } else {
                    throw new IOException("stream closed");
                }
            }
        } while (z);
        if (j2 != -1) {
            return j2;
        }
        if (th == null) {
            return -1L;
        }
        throw th;
    }

    public final void c(long j) {
        byte[] bArr = oty.a;
        this.f.b.g(j);
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        owq owqVar = this.f;
        synchronized (owqVar) {
            this.e = true;
            oyj oyjVar = this.d;
            j = oyjVar.b;
            oyjVar.w();
            owqVar.notifyAll();
        }
        if (j > 0) {
            c(j);
        }
        this.f.e();
    }
}
