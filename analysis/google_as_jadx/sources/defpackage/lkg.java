package defpackage;

import java.lang.ref.ReferenceQueue;
/* compiled from: PG */
/* renamed from: lkg  reason: default package */
/* loaded from: classes.dex */
class lkg extends ljg implements ljl {
    public volatile Object b;

    public lkg(ReferenceQueue referenceQueue, Object obj, int i) {
        super(referenceQueue, obj, i);
        this.b = null;
    }

    @Override // defpackage.ljl
    public final Object d() {
        return this.b;
    }
}
