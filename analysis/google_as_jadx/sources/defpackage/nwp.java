package defpackage;
/* compiled from: PG */
/* renamed from: nwp  reason: default package */
/* loaded from: classes.dex */
final class nwp extends npp {
    final /* synthetic */ nxt a;
    final /* synthetic */ nwr b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nwp(nwr nwrVar, nxt nxtVar) {
        super(nwrVar.a);
        this.a = nxtVar;
        this.b = nwrVar;
    }

    @Override // defpackage.npp
    public final void a() {
        try {
            int i = obq.a;
            this.b.c().d(this.a);
        } catch (Throwable th) {
            this.b.f(th);
            throw th;
        }
    }
}
