package defpackage;

import java.lang.ref.ReferenceQueue;
/* compiled from: PG */
/* renamed from: lkk  reason: default package */
/* loaded from: classes.dex */
final class lkk extends ljp {
    public final ReferenceQueue g;
    public final ReferenceQueue h;

    public lkk(lkp lkpVar, int i) {
        super(lkpVar, i);
        this.g = new ReferenceQueue();
        this.h = new ReferenceQueue();
    }

    @Override // defpackage.ljp
    public final void g() {
        n(this.g);
    }

    @Override // defpackage.ljp
    public final void h() {
        e(this.g);
        f(this.h);
    }
}
