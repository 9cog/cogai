package defpackage;
/* compiled from: PG */
/* renamed from: lck  reason: default package */
/* loaded from: classes.dex */
final class lck extends law {
    lcp a = this;
    lcp b = this;

    @Override // defpackage.law, defpackage.lcp
    public final long c() {
        return Long.MAX_VALUE;
    }

    @Override // defpackage.law, defpackage.lcp
    public final lcp g() {
        return this.a;
    }

    @Override // defpackage.law, defpackage.lcp
    public final lcp i() {
        return this.b;
    }

    @Override // defpackage.law, defpackage.lcp
    public final void m(lcp lcpVar) {
        this.a = lcpVar;
    }

    @Override // defpackage.law, defpackage.lcp
    public final void o(lcp lcpVar) {
        this.b = lcpVar;
    }

    @Override // defpackage.law, defpackage.lcp
    public final void q(long j) {
    }
}
