package defpackage;

import java.lang.ref.ReferenceQueue;
/* compiled from: PG */
/* renamed from: lke  reason: default package */
/* loaded from: classes.dex */
final class lke extends ljp {
    public final ReferenceQueue g;

    public lke(lkp lkpVar, int i) {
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
