package defpackage;

import java.lang.ref.ReferenceQueue;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lcf  reason: default package */
/* loaded from: classes.dex */
public final class lcf extends lch {
    volatile long a;
    lcp b;
    lcp c;

    public lcf(ReferenceQueue referenceQueue, Object obj, int i, lcp lcpVar) {
        super(referenceQueue, obj, i, lcpVar);
        this.a = Long.MAX_VALUE;
        int i2 = lco.x;
        lbs lbsVar = lbs.a;
        this.b = lbsVar;
        this.c = lbsVar;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final long b() {
        return this.a;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final lcp f() {
        return this.b;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final lcp h() {
        return this.c;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final void k(long j) {
        this.a = j;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final void l(lcp lcpVar) {
        this.b = lcpVar;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final void n(lcp lcpVar) {
        this.c = lcpVar;
    }
}
