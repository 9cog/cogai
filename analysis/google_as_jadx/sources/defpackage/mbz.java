package defpackage;

import java.net.SocketAddress;
/* compiled from: PG */
/* renamed from: mbz  reason: default package */
/* loaded from: classes.dex */
final class mbz extends njj {
    final /* synthetic */ mca a;
    private volatile boolean b;

    public mbz(mca mcaVar) {
        this.a = mcaVar;
    }

    @Override // defpackage.njj
    public final String a() {
        return "";
    }

    @Override // defpackage.njj
    public final void b() {
        this.b = true;
    }

    @Override // defpackage.njj
    public final void c(njg njgVar) {
        if (this.b) {
            njgVar.b(nkf.h.f("Resolver is shutdown"));
            return;
        }
        nqj nqjVar = new nqj((byte[]) null);
        nqjVar.b(new nkh(null, lgq.m(new ngy((SocketAddress) ((nju) this.a.a.a()).a().get(0)))));
        njgVar.c(nqjVar.a());
    }
}
