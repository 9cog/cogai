package defpackage;
/* compiled from: PG */
/* renamed from: noy  reason: default package */
/* loaded from: classes.dex */
final class noy extends npp {
    final /* synthetic */ noz a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public noy(noz nozVar) {
        super(nozVar.b.e);
        this.a = nozVar;
    }

    @Override // defpackage.npp
    public final void a() {
        int i = obq.a;
        noz nozVar = this.a;
        if (nozVar.a != null) {
            return;
        }
        try {
            nozVar.c.ag();
        } catch (Throwable th) {
            this.a.b(nkf.c.e(th).f("Failed to call onReady."));
        }
    }
}
