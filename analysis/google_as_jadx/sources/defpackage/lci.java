package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: lci  reason: default package */
/* loaded from: classes.dex */
final class lci extends WeakReference implements lcd {
    final lcp a;

    public lci(ReferenceQueue referenceQueue, Object obj, lcp lcpVar) {
        super(obj, referenceQueue);
        this.a = lcpVar;
    }

    @Override // defpackage.lcd
    public final int a() {
        return 1;
    }

    @Override // defpackage.lcd
    public final lcd b(ReferenceQueue referenceQueue, Object obj, lcp lcpVar) {
        return new lci(referenceQueue, obj, lcpVar);
    }

    @Override // defpackage.lcd
    public final lcp c() {
        return this.a;
    }

    @Override // defpackage.lcd
    public final Object d() {
        return get();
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
    public final void e(Object obj) {
    }
}
