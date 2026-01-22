package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: PG */
/* renamed from: lyy  reason: default package */
/* loaded from: classes.dex */
final class lyy extends lyx {
    final AtomicReferenceFieldUpdater a;
    final AtomicIntegerFieldUpdater b;

    public lyy(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicIntegerFieldUpdater;
    }

    @Override // defpackage.lyx
    public final int a(lza lzaVar) {
        return this.b.decrementAndGet(lzaVar);
    }

    @Override // defpackage.lyx
    public final void b(lza lzaVar, Set set) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.a;
            if (atomicReferenceFieldUpdater.compareAndSet(lzaVar, null, set)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(lzaVar) == null);
    }
}
