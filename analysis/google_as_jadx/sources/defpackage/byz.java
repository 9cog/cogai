package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: byz  reason: default package */
/* loaded from: classes.dex */
public final class byz extends ogp implements ofi {
    final /* synthetic */ iys a;
    final /* synthetic */ bzb b;
    final /* synthetic */ jay c;
    private final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public byz(iys iysVar, bzb bzbVar, jay jayVar, int i) {
        super(0);
        this.d = i;
        this.a = iysVar;
        this.b = bzbVar;
        this.c = jayVar;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        if (this.d != 0) {
            iyx iyxVar = new iyx(jch.class, this.b, this.c);
            lph lphVar = bzb.a;
            ogo.d(lphVar, "access$getLogger$cp(...)");
            return (jch) this.a.b(iyxVar, doz.i(lphVar, "ScreenContextEventPublisher"));
        }
        iyx iyxVar2 = new iyx(jcm.class, this.b, this.c);
        lph lphVar2 = bzb.a;
        ogo.d(lphVar2, "access$getLogger$cp(...)");
        return (jcm) this.a.b(iyxVar2, doz.i(lphVar2, "ScreenContextEventSubscriber"));
    }
}
