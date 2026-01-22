package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: lkn  reason: default package */
/* loaded from: classes.dex */
final class lkn extends WeakReference implements lkm {
    final ljl a;

    public lkn(ReferenceQueue referenceQueue, Object obj, ljl ljlVar) {
        super(obj, referenceQueue);
        this.a = ljlVar;
    }

    @Override // defpackage.lkm
    public final ljl a() {
        return this.a;
    }

    @Override // defpackage.lkm
    public final lkm b(ReferenceQueue referenceQueue, ljl ljlVar) {
        return new lkn(referenceQueue, get(), ljlVar);
    }
}
