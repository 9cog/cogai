package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: dmb  reason: default package */
/* loaded from: classes.dex */
public final class dmb extends div {
    private final mar b;
    private final int c;
    private final int d;
    private map e;
    private volatile boolean f;
    private volatile boolean g;

    public dmb(diu diuVar, mar marVar, int i, int i2) {
        super(diuVar);
        this.f = false;
        this.g = false;
        this.b = marVar;
        this.c = i;
        this.d = i2;
    }

    private final synchronized void k() {
        map mapVar = this.e;
        if (mapVar != null) {
            mapVar.cancel(false);
            this.e = null;
        }
    }

    private final synchronized void l(long j) {
        k();
        if (this.a && !this.g) {
            this.e = this.b.d(new Runnable() { // from class: dma
                @Override // java.lang.Runnable
                public final void run() {
                    dmb.this.b();
                }
            }, j, TimeUnit.MILLISECONDS);
        }
    }

    private final synchronized void m() {
        if (this.f) {
            l(this.c);
        } else {
            l(this.d);
        }
    }

    @Override // defpackage.div
    public final void a() {
        super.a();
        k();
    }

    @Override // defpackage.div
    public final synchronized void c() {
        k();
        this.g = true;
    }

    @Override // defpackage.div
    public final synchronized void d() {
        this.g = false;
        m();
    }

    @Override // defpackage.div
    public final synchronized void e() {
        this.f = true;
        l(this.c);
    }

    @Override // defpackage.div
    public final synchronized void f() {
        this.f = false;
        l(this.d);
    }

    @Override // defpackage.div
    public final void h() {
        super.h();
        m();
    }

    @Override // defpackage.div
    public final void i(int i) {
        g();
        m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void j() {
        map mapVar = this.e;
        if (mapVar != null) {
            mapVar.cancel(true);
        }
    }
}
