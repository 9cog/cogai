package defpackage;
/* compiled from: PG */
/* renamed from: nwo  reason: default package */
/* loaded from: classes.dex */
final class nwo extends npp {
    final /* synthetic */ nwr a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nwo(nwr nwrVar) {
        super(nwrVar.a);
        this.a = nwrVar;
    }

    @Override // defpackage.npp
    public final void a() {
        try {
            int i = obq.a;
            this.a.c().b();
        } catch (Throwable th) {
            this.a.f(th);
            throw th;
        }
    }
}
