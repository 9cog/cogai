package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lch  reason: default package */
/* loaded from: classes.dex */
public class lch extends WeakReference implements lcp {
    final int g;
    final lcp h;
    volatile lcd i;

    public lch(ReferenceQueue referenceQueue, Object obj, int i, lcp lcpVar) {
        super(obj, referenceQueue);
        this.i = lco.b;
        this.g = i;
        this.h = lcpVar;
    }

    @Override // defpackage.lcp
    public final int a() {
        return this.g;
    }

    public long b() {
        throw new UnsupportedOperationException();
    }

    public long c() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lcp
    public final lcd d() {
        return this.i;
    }

    @Override // defpackage.lcp
    public final lcp e() {
        return this.h;
    }

    public lcp f() {
        throw new UnsupportedOperationException();
    }

    public lcp g() {
        throw new UnsupportedOperationException();
    }

    public lcp h() {
        throw new UnsupportedOperationException();
    }

    public lcp i() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lcp
    public final Object j() {
        return get();
    }

    public void k(long j) {
        throw new UnsupportedOperationException();
    }

    public void l(lcp lcpVar) {
        throw new UnsupportedOperationException();
    }

    public void m(lcp lcpVar) {
        throw new UnsupportedOperationException();
    }

    public void n(lcp lcpVar) {
        throw new UnsupportedOperationException();
    }

    public void o(lcp lcpVar) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lcp
    public final void p(lcd lcdVar) {
        this.i = lcdVar;
    }

    public void q(long j) {
        throw new UnsupportedOperationException();
    }
}
