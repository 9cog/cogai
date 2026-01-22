package defpackage;

import java.lang.ref.ReferenceQueue;
/* compiled from: PG */
/* renamed from: lkh  reason: default package */
/* loaded from: classes.dex */
final class lkh extends ljp {
    public final ReferenceQueue g;

    public lkh(lkp lkpVar, int i) {
        super(lkpVar, i);
        this.g = new ReferenceQueue();
    }

    @Override // defpackage.ljp
    public final void g() {
        n(this.g);
    }

    @Override // defpackage.ljp
    public final void h() {
        e(this.g);
    }
}
