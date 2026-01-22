package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: dui  reason: default package */
/* loaded from: classes.dex */
public final class dui implements ekd {
    final /* synthetic */ okh a;
    final /* synthetic */ jes b;

    public dui(okh okhVar, jes jesVar) {
        this.a = okhVar;
        this.b = jesVar;
    }

    @Override // defpackage.ekd
    public final man d(int i) {
        return ogy.ak(this.a, new dug(this.b, null));
    }

    @Override // defpackage.ekd
    public final man e(int i, long j, long j2) {
        return ogy.ak(this.a, new duh(this.b, j, j2, null));
    }

    @Override // defpackage.ekd
    public final /* synthetic */ Optional f() {
        return Optional.empty();
    }

    @Override // defpackage.ekd
    public final boolean i(int i) {
        return a.j(i);
    }
}
