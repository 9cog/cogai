package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: oyp  reason: default package */
/* loaded from: classes.dex */
public final class oyp extends ozk {
    public ozk a;

    public oyp(ozk ozkVar) {
        ogo.e(ozkVar, "delegate");
        this.a = ozkVar;
    }

    @Override // defpackage.ozk
    public final void g() {
        this.a.g();
    }

    @Override // defpackage.ozk
    public final boolean h() {
        return this.a.h();
    }

    @Override // defpackage.ozk
    public final long j() {
        return this.a.j();
    }

    @Override // defpackage.ozk
    public final ozk k() {
        return this.a.k();
    }

    @Override // defpackage.ozk
    public final ozk l() {
        return this.a.l();
    }

    @Override // defpackage.ozk
    public final ozk m(long j) {
        return this.a.m(j);
    }

    @Override // defpackage.ozk
    public final ozk n(long j, TimeUnit timeUnit) {
        ogo.e(timeUnit, "unit");
        return this.a.n(j, timeUnit);
    }

    @Override // defpackage.ozk
    public final long o() {
        return this.a.o();
    }
}
