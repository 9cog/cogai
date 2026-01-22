package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lcb  reason: default package */
/* loaded from: classes.dex */
public final class lcb extends lbz {
    volatile long a;
    lcp b;
    lcp c;

    public lcb(Object obj, int i, lcp lcpVar) {
        super(obj, i, lcpVar);
        this.a = Long.MAX_VALUE;
        int i2 = lco.x;
        lbs lbsVar = lbs.a;
        this.b = lbsVar;
        this.c = lbsVar;
    }

    @Override // defpackage.law, defpackage.lcp
    public final long c() {
        return this.a;
    }

    @Override // defpackage.law, defpackage.lcp
    public final lcp g() {
        return this.b;
    }

    @Override // defpackage.law, defpackage.lcp
    public final lcp i() {
        return this.c;
    }

    @Override // defpackage.law, defpackage.lcp
    public final void m(lcp lcpVar) {
        this.b = lcpVar;
    }

    @Override // defpackage.law, defpackage.lcp
    public final void o(lcp lcpVar) {
        this.c = lcpVar;
    }

    @Override // defpackage.law, defpackage.lcp
    public final void q(long j) {
        this.a = j;
    }
}
