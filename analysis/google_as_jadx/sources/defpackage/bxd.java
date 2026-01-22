package defpackage;
/* compiled from: PG */
/* renamed from: bxd  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bxd implements Runnable {
    public final /* synthetic */ bxf a;
    public final /* synthetic */ boa b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    private final /* synthetic */ int e;

    public /* synthetic */ bxd(bxf bxfVar, bdy bdyVar, abs absVar, boa boaVar, int i) {
        this.e = i;
        this.a = bxfVar;
        this.c = bdyVar;
        this.d = absVar;
        this.b = boaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                String b = ((bqi) ((abs) this.c).a).b();
                bxf bxfVar = this.a;
                bxfVar.c.f((boq) this.d, b, this.b);
                return;
            }
            String b2 = ((bqi) this.c).b();
            bxf bxfVar2 = this.a;
            bxfVar2.c.g((boq) this.d, b2, this.b);
            return;
        }
        ((bdy) this.c).c();
        Object obj = this.d;
        boq c = boq.c(((abs) obj).s());
        boa boaVar = this.b;
        bxf bxfVar3 = this.a;
        bxfVar3.d.execute(new bxd(bxfVar3, c, obj, boaVar, 2));
    }

    public /* synthetic */ bxd(bxf bxfVar, boq boqVar, Object obj, boa boaVar, int i) {
        this.e = i;
        this.a = bxfVar;
        this.d = boqVar;
        this.c = obj;
        this.b = boaVar;
    }
}
