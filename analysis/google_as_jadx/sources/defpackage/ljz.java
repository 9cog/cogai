package defpackage;

import java.lang.ref.ReferenceQueue;
/* compiled from: PG */
/* renamed from: ljz  reason: default package */
/* loaded from: classes.dex */
final class ljz extends ljp {
    public final ReferenceQueue g;

    public ljz(lkp lkpVar, int i) {
        super(lkpVar, i);
        this.g = new ReferenceQueue();
    }

    @Override // defpackage.ljp
    public final void g() {
        n(this.g);
    }

    @Override // defpackage.ljp
    public final void h() {
        f(this.g);
    }
}
