package defpackage;

import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: kxn  reason: default package */
/* loaded from: classes.dex */
public final class kxn extends kxo {
    public final mbc a = new mbc();
    public final AtomicReference b = new AtomicReference(kxm.NEW);
    final /* synthetic */ par c;

    public kxn(par parVar) {
        this.c = parVar;
    }

    @Override // defpackage.kxo
    public final man a() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.n(!a.s(this.b, kxm.NEW, kxm.EARLY_COMPLETED) ? 1 : 0, this);
    }
}
