package defpackage;
/* compiled from: PG */
/* renamed from: own  reason: default package */
/* loaded from: classes.dex */
public final class own implements ozg {
    public final boolean a;
    public boolean b;
    final /* synthetic */ owq c;
    private final oyj d = new oyj();

    public own(owq owqVar, boolean z) {
        this.c = owqVar;
        this.a = z;
    }

    private final void c(boolean z) {
        long min;
        boolean z2;
        owq owqVar = this.c;
        synchronized (owqVar) {
            owqVar.j.e();
            while (owqVar.e >= owqVar.f && !this.a && !this.b && owqVar.b() == null) {
                owqVar.k();
            }
            owqVar.j.b();
            owqVar.f();
            min = Math.min(owqVar.f - owqVar.e, this.d.b);
            owqVar.e += min;
            if (z) {
                if (min == this.d.b) {
                    z2 = true;
                }
            }
            z2 = false;
        }
        this.c.j.e();
        try {
            owq owqVar2 = this.c;
            owqVar2.b.h(owqVar2.a, z2, this.d, min);
        } finally {
            this.c.j.b();
        }
    }

    @Override // defpackage.ozg
    public final ozk a() {
        return this.c.j;
    }

    @Override // defpackage.ozg
    public final void bV(oyj oyjVar, long j) {
        byte[] bArr = oty.a;
        this.d.bV(oyjVar, j);
        while (this.d.b >= 16384) {
            c(false);
        }
    }

    @Override // defpackage.ozg, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte[] bArr = oty.a;
        owq owqVar = this.c;
        synchronized (owqVar) {
            if (this.b) {
                return;
            }
            ovo b = owqVar.b();
            owq owqVar2 = this.c;
            if (!owqVar2.h.a) {
                if (this.d.b > 0) {
                    while (this.d.b > 0) {
                        c(true);
                    }
                } else if (b == null) {
                    owqVar2.b.h(owqVar2.a, true, null, 0L);
                }
            }
            synchronized (this.c) {
                this.b = true;
            }
            this.c.b.e();
            this.c.e();
        }
    }

    @Override // defpackage.ozg, java.io.Flushable
    public final void flush() {
        byte[] bArr = oty.a;
        owq owqVar = this.c;
        synchronized (owqVar) {
            owqVar.f();
        }
        while (this.d.b > 0) {
            c(false);
            this.c.b.e();
        }
    }
}
