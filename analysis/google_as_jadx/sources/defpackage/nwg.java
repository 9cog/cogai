package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* compiled from: PG */
/* renamed from: nwg  reason: default package */
/* loaded from: classes.dex */
final class nwg extends nwf {
    private final AtomicIntegerFieldUpdater a;

    public nwg(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.a = atomicIntegerFieldUpdater;
    }

    @Override // defpackage.nwf
    public final boolean a(nwi nwiVar) {
        return this.a.compareAndSet(nwiVar, 0, -1);
    }

    @Override // defpackage.nwf
    public final void b(nwi nwiVar) {
        this.a.set(nwiVar, 0);
    }
}
