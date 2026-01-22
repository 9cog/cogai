package defpackage;
/* compiled from: PG */
/* renamed from: nov  reason: default package */
/* loaded from: classes.dex */
final class nov extends npp {
    final /* synthetic */ niy a;
    final /* synthetic */ noz b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nov(noz nozVar, niy niyVar) {
        super(nozVar.b.e);
        this.a = niyVar;
        this.b = nozVar;
    }

    @Override // defpackage.npp
    public final void a() {
        int i = obq.a;
        noz nozVar = this.b;
        if (nozVar.a != null) {
            return;
        }
        try {
            nozVar.c.ae(this.a);
        } catch (Throwable th) {
            this.b.b(nkf.c.e(th).f("Failed to read headers"));
        }
    }
}
