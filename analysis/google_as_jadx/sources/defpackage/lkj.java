package defpackage;

import java.lang.ref.ReferenceQueue;
/* compiled from: PG */
/* renamed from: lkj  reason: default package */
/* loaded from: classes.dex */
class lkj extends ljg implements lkl {
    public volatile lkm b;

    public lkj(ReferenceQueue referenceQueue, Object obj, int i) {
        super(referenceQueue, obj, i);
        this.b = lkp.a;
    }

    @Override // defpackage.ljl
    public final Object d() {
        return this.b.get();
    }

    @Override // defpackage.lkl
    public final lkm e() {
        return this.b;
    }
}
