package defpackage;

import java.lang.ref.ReferenceQueue;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lcg  reason: default package */
/* loaded from: classes.dex */
public final class lcg extends lch {
    volatile long a;
    lcp b;
    lcp c;
    volatile long d;
    lcp e;
    lcp f;

    public lcg(ReferenceQueue referenceQueue, Object obj, int i, lcp lcpVar) {
        super(referenceQueue, obj, i, lcpVar);
        this.a = Long.MAX_VALUE;
        int i2 = lco.x;
        lbs lbsVar = lbs.a;
        this.b = lbsVar;
        this.c = lbsVar;
        this.d = Long.MAX_VALUE;
        lbs lbsVar2 = lbs.a;
        this.e = lbsVar2;
        this.f = lbsVar2;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final long b() {
        return this.a;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final long c() {
        return this.d;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final lcp f() {
        return this.b;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final lcp g() {
        return this.e;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final lcp h() {
        return this.c;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final lcp i() {
        return this.f;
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
    public final void m(lcp lcpVar) {
        this.e = lcpVar;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final void n(lcp lcpVar) {
        this.c = lcpVar;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final void o(lcp lcpVar) {
        this.f = lcpVar;
    }

    @Override // defpackage.lch, defpackage.lcp
    public final void q(long j) {
        this.d = j;
    }
}
