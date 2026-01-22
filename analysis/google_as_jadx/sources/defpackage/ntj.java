package defpackage;

import java.util.Collections;
/* compiled from: PG */
/* renamed from: ntj  reason: default package */
/* loaded from: classes.dex */
final class ntj extends njj {
    final /* synthetic */ ntk a;

    public ntj(ntk ntkVar) {
        this.a = ntkVar;
    }

    @Override // defpackage.njj
    public final String a() {
        return this.a.b;
    }

    @Override // defpackage.njj
    public final void c(njg njgVar) {
        nqj nqjVar = new nqj((byte[]) null);
        nqjVar.b(new nkh(null, Collections.singletonList(new ngy(this.a.a))));
        nqjVar.c = nfs.a;
        njgVar.a(nqjVar.a());
    }

    @Override // defpackage.njj
    public final void b() {
    }
}
