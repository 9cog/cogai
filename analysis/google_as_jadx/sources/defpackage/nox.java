package defpackage;
/* compiled from: PG */
/* renamed from: nox  reason: default package */
/* loaded from: classes.dex */
final class nox extends npp {
    final /* synthetic */ nkf a;
    final /* synthetic */ niy b;
    final /* synthetic */ noz c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nox(noz nozVar, nkf nkfVar, niy niyVar) {
        super(nozVar.b.e);
        this.a = nkfVar;
        this.b = niyVar;
        this.c = nozVar;
    }

    @Override // defpackage.npp
    public final void a() {
        int i = obq.a;
        this.c.b.f.c();
        nkf nkfVar = this.a;
        niy niyVar = this.b;
        nkf nkfVar2 = this.c.a;
        if (nkfVar2 != null) {
            niyVar = new niy();
            nkfVar = nkfVar2;
        }
        try {
            this.c.c.ad(nkfVar, niyVar);
        } finally {
            this.c.b.d.a(nkfVar.h());
        }
    }
}
