package defpackage;
/* compiled from: PG */
/* renamed from: nww  reason: default package */
/* loaded from: classes.dex */
final class nww extends npp {
    final /* synthetic */ ngm a;
    final /* synthetic */ mbc b;
    final /* synthetic */ niy c;
    final /* synthetic */ nxf d;
    final /* synthetic */ nwr e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nww(ngm ngmVar, mbc mbcVar, niy niyVar, nxf nxfVar, nwr nwrVar) {
        super(ngmVar);
        this.a = ngmVar;
        this.b = mbcVar;
        this.c = niyVar;
        this.d = nxfVar;
        this.e = nwrVar;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, njw] */
    @Override // defpackage.npp
    public final void a() {
        int i = obq.a;
        nxg nxgVar = nxa.c;
        if (this.b.isCancelled()) {
            return;
        }
        try {
            par parVar = (par) mgb.P(this.b);
            nxl a = parVar.b.a((njv) parVar.a, this.c);
            Object obj = parVar.a;
            this.e.g(new nwk((nwl) obj, a, ((nwl) obj).c));
            this.a.d(new nwv(this.d), lzj.a);
        } finally {
        }
    }
}
