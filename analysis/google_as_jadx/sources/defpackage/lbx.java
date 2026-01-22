package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lbx  reason: default package */
/* loaded from: classes.dex */
public final class lbx extends lbz {
    volatile long a;
    lcp b;
    lcp c;

    public lbx(Object obj, int i, lcp lcpVar) {
        super(obj, i, lcpVar);
        this.a = Long.MAX_VALUE;
        int i2 = lco.x;
        lbs lbsVar = lbs.a;
        this.b = lbsVar;
        this.c = lbsVar;
    }

    @Override // defpackage.law, defpackage.lcp
    public final long b() {
        return this.a;
    }

    @Override // defpackage.law, defpackage.lcp
    public final lcp f() {
        return this.b;
    }

    @Override // defpackage.law, defpackage.lcp
    public final lcp h() {
        return this.c;
    }

    @Override // defpackage.law, defpackage.lcp
    public final void k(long j) {
        this.a = j;
    }

    @Override // defpackage.law, defpackage.lcp
    public final void l(lcp lcpVar) {
        this.b = lcpVar;
    }

    @Override // defpackage.law, defpackage.lcp
    public final void n(lcp lcpVar) {
        this.c = lcpVar;
    }
}
