package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: PG */
/* renamed from: qj  reason: default package */
/* loaded from: classes.dex */
final class qj extends qe {
    final AtomicReferenceFieldUpdater a;
    final AtomicReferenceFieldUpdater b;
    final AtomicReferenceFieldUpdater c;
    final AtomicReferenceFieldUpdater d;
    final AtomicReferenceFieldUpdater e;

    public qj(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.qe
    public final void a(qm qmVar, qm qmVar2) {
        this.b.lazySet(qmVar, qmVar2);
    }

    @Override // defpackage.qe
    public final void b(qm qmVar, Thread thread) {
        this.a.lazySet(qmVar, thread);
    }

    @Override // defpackage.qe
    public final boolean c(qn qnVar, qi qiVar, qi qiVar2) {
        return a.h(this.d, qnVar, qiVar, qiVar2);
    }

    @Override // defpackage.qe
    public final boolean d(qn qnVar, Object obj, Object obj2) {
        return a.h(this.e, qnVar, obj, obj2);
    }

    @Override // defpackage.qe
    public final boolean e(qn qnVar, qm qmVar, qm qmVar2) {
        return a.h(this.c, qnVar, qmVar, qmVar2);
    }
}
