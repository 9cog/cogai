package defpackage;

import java.lang.ref.ReferenceQueue;
/* compiled from: PG */
/* renamed from: lca  reason: default package */
/* loaded from: classes.dex */
final class lca implements lcd {
    final Object a;

    public lca(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.lcd
    public final int a() {
        return 1;
    }

    @Override // defpackage.lcd
    public final lcp c() {
        return null;
    }

    @Override // defpackage.lcd
    public final Object d() {
        return this.a;
    }

    @Override // defpackage.lcd
    public final boolean f() {
        return true;
    }

    @Override // defpackage.lcd
    public final boolean g() {
        return false;
    }

    @Override // defpackage.lcd
    public final Object get() {
        return this.a;
    }

    @Override // defpackage.lcd
    public final void e(Object obj) {
    }

    @Override // defpackage.lcd
    public final lcd b(ReferenceQueue referenceQueue, Object obj, lcp lcpVar) {
        return this;
    }
}
