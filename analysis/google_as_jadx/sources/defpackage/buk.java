package defpackage;
/* compiled from: PG */
/* renamed from: buk  reason: default package */
/* loaded from: classes.dex */
final class buk extends ogp implements ofi {
    final /* synthetic */ iys a;
    final /* synthetic */ bum b;
    final /* synthetic */ jay c;
    private final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public buk(iys iysVar, bum bumVar, jay jayVar, int i) {
        super(0);
        this.d = i;
        this.a = iysVar;
        this.b = bumVar;
        this.c = jayVar;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    iyx iyxVar = new iyx(jcd.class, this.b, this.c);
                    lph lphVar = bum.a;
                    ogo.d(lphVar, "access$getLogger$cp(...)");
                    return (jcd) this.a.b(iyxVar, doz.i(lphVar, "ObservedEntitySubscriber"));
                }
                iyx iyxVar2 = new iyx(jby.class, this.b, this.c);
                lph lphVar2 = bum.a;
                ogo.d(lphVar2, "access$getLogger$cp(...)");
                return (jby) this.a.b(iyxVar2, doz.i(lphVar2, "ObservedEntityPublisher"));
            }
            iyx iyxVar3 = new iyx(jbq.class, this.b, this.c);
            lph lphVar3 = bum.a;
            ogo.d(lphVar3, "access$getLogger$cp(...)");
            return (jbq) this.a.b(iyxVar3, doz.i(lphVar3, "ActivityResumeEventPublisher"));
        }
        iyx iyxVar4 = new iyx(jbv.class, this.b, this.c);
        lph lphVar4 = bum.a;
        ogo.d(lphVar4, "access$getLogger$cp(...)");
        return (jbv) this.a.b(iyxVar4, doz.i(lphVar4, "ActivityResumeEventSubscriber"));
    }
}
