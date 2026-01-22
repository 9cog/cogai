package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
/* compiled from: PG */
/* renamed from: lbv  reason: default package */
/* loaded from: classes.dex */
final class lbv extends SoftReference implements lcd {
    final lcp a;

    public lbv(ReferenceQueue referenceQueue, Object obj, lcp lcpVar) {
        super(obj, referenceQueue);
        this.a = lcpVar;
    }

    @Override // defpackage.lcd
    public final int a() {
        return 1;
    }

    @Override // defpackage.lcd
    public final lcd b(ReferenceQueue referenceQueue, Object obj, lcp lcpVar) {
        return new lbv(referenceQueue, obj, lcpVar);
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
