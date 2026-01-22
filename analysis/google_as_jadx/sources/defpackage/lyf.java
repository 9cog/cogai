package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: PG */
/* renamed from: lyf  reason: default package */
/* loaded from: classes.dex */
final class lyf extends lya {
    final AtomicReferenceFieldUpdater a;
    final AtomicReferenceFieldUpdater b;
    final AtomicReferenceFieldUpdater c;
    final AtomicReferenceFieldUpdater d;
    final AtomicReferenceFieldUpdater e;

    public lyf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.lya
    public final lye a(lyo lyoVar, lye lyeVar) {
        return (lye) this.d.getAndSet(lyoVar, lyeVar);
    }

    @Override // defpackage.lya
    public final lyn b(lyo lyoVar, lyn lynVar) {
        return (lyn) this.c.getAndSet(lyoVar, lynVar);
    }

    @Override // defpackage.lya
    public final void c(lyn lynVar, lyn lynVar2) {
        this.b.lazySet(lynVar, lynVar2);
    }

    @Override // defpackage.lya
    public final void d(lyn lynVar, Thread thread) {
        this.a.lazySet(lynVar, thread);
    }

    @Override // defpackage.lya
    public final boolean e(lyo lyoVar, lye lyeVar, lye lyeVar2) {
        return a.h(this.d, lyoVar, lyeVar, lyeVar2);
    }

    @Override // defpackage.lya
    public final boolean f(lyo lyoVar, Object obj, Object obj2) {
        return a.h(this.e, lyoVar, obj, obj2);
    }

    @Override // defpackage.lya
    public final boolean g(lyo lyoVar, lyn lynVar, lyn lynVar2) {
        return a.h(this.c, lyoVar, lynVar, lynVar2);
    }
}
