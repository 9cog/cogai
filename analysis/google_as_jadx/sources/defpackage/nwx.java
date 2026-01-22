package defpackage;
/* compiled from: PG */
/* renamed from: nwx  reason: default package */
/* loaded from: classes.dex */
final class nwx extends npp {
    final /* synthetic */ ngm a;
    final /* synthetic */ String b;
    final /* synthetic */ nxf c;
    final /* synthetic */ nwr d;
    final /* synthetic */ mbc e;
    final /* synthetic */ nxr f;
    final /* synthetic */ niy g;
    final /* synthetic */ nwz h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nwx(nwz nwzVar, ngm ngmVar, String str, nxf nxfVar, nwr nwrVar, mbc mbcVar, nxr nxrVar, niy niyVar) {
        super(ngmVar);
        this.a = ngmVar;
        this.b = str;
        this.c = nxfVar;
        this.d = nwrVar;
        this.e = mbcVar;
        this.f = nxrVar;
        this.g = niyVar;
        this.h = nwzVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v6, types: [njw, java.lang.Object] */
    @Override // defpackage.npp
    public final void a() {
        int i = obq.a;
        try {
            par a = this.h.c.e.a(this.b);
            if (a == null) {
                nhf nhfVar = this.h.c.f;
                String str = this.b;
                this.c.m();
                a = nhfVar.a(str);
            }
            if (a == null) {
                nkf f = nkf.i.f("Method not found: " + this.b);
                this.d.g(nxa.c);
                this.c.e(f, new niy());
                this.a.j(null);
                this.e.cancel(false);
                return;
            }
            nwz nwzVar = this.h;
            nxf nxfVar = this.c;
            nxr nxrVar = this.f;
            nxfVar.a();
            nxfVar.m();
            nxl[] nxlVarArr = nxrVar.b;
            if (nxlVarArr.length <= 0) {
                Object obj = a.a;
                nxl[] nxlVarArr2 = nwzVar.c.r;
                int length = nxlVarArr2.length;
                int i2 = 0;
                njx njxVar = obj;
                while (i2 < length) {
                    i2++;
                    njxVar = new njx(nxlVarArr2[i2], njxVar);
                }
                par parVar = new par(a.b, (Object) njxVar, (byte[]) null);
                nxf nxfVar2 = this.c;
                niy niyVar = this.g;
                ngm ngmVar = this.a;
                Object obj2 = parVar.b;
                nxa nxaVar = this.h.c;
                this.e.d(new par(new nwl(nxfVar2, (njc) obj2, niyVar, ngmVar, nxaVar.o, nxaVar.q), parVar.a));
                return;
            }
            nxl nxlVar = nxlVarArr[0];
            throw null;
        } catch (Throwable th) {
            this.d.g(nxa.c);
            this.c.e(nkf.d(th), new niy());
            this.a.j(null);
            this.e.cancel(false);
            throw th;
        }
    }
}
