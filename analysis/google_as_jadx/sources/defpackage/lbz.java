package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lbz  reason: default package */
/* loaded from: classes.dex */
public class lbz extends law {
    final Object g;
    final int h;
    final lcp i;
    volatile lcd j = lco.b;

    public lbz(Object obj, int i, lcp lcpVar) {
        this.g = obj;
        this.h = i;
        this.i = lcpVar;
    }

    @Override // defpackage.law, defpackage.lcp
    public final int a() {
        return this.h;
    }

    @Override // defpackage.law, defpackage.lcp
    public final lcd d() {
        return this.j;
    }

    @Override // defpackage.law, defpackage.lcp
    public final lcp e() {
        return this.i;
    }

    @Override // defpackage.law, defpackage.lcp
    public final Object j() {
        return this.g;
    }

    @Override // defpackage.law, defpackage.lcp
    public final void p(lcd lcdVar) {
        this.j = lcdVar;
    }
}
