package defpackage;
/* compiled from: PG */
/* renamed from: nwn  reason: default package */
/* loaded from: classes.dex */
final class nwn extends npp {
    final /* synthetic */ nkf a;
    final /* synthetic */ nwr b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nwn(nwr nwrVar, nkf nkfVar) {
        super(nwrVar.a);
        this.a = nkfVar;
        this.b = nwrVar;
    }

    @Override // defpackage.npp
    public final void a() {
        int i = obq.a;
        this.b.c().a(this.a);
    }
}
