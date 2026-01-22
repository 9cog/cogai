package defpackage;

import java.lang.ref.ReferenceQueue;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lcj  reason: default package */
/* loaded from: classes.dex */
public final class lcj extends lch {
    volatile long a;
    lcp b;
    lcp c;

    public lcj(ReferenceQueue referenceQueue, Object obj, int i, lcp lcpVar) {
        super(referenceQueue, obj, i, lcpVar);
        this.a = Long.MAX_VALUE;
        int i2 = lco.x;
        lbs lbsVar = lbs.a;
        this.b = lbsVar;
        this.c = lbsVar;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final long c() {
        return this.a;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final lcp g() {
        return this.b;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final lcp i() {
        return this.c;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final void m(lcp lcpVar) {
        this.b = lcpVar;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final void o(lcp lcpVar) {
        this.c = lcpVar;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final void q(long j) {
        this.a = j;
    }
}
