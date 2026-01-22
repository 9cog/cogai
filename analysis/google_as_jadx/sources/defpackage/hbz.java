package defpackage;
/* compiled from: PG */
/* renamed from: hbz  reason: default package */
/* loaded from: classes.dex */
final class hbz extends ogp implements ofi {
    final /* synthetic */ iys a;
    final /* synthetic */ hcb b;
    final /* synthetic */ jay c;
    private final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hbz(iys iysVar, hcb hcbVar, jay jayVar, int i) {
        super(0);
        this.d = i;
        this.a = iysVar;
        this.b = hcbVar;
        this.c = jayVar;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        if (this.d != 0) {
            iyx iyxVar = new iyx(jea.class, this.b, this.c);
            lph lphVar = hcb.a;
            ogo.d(lphVar, "access$getLogger$cp(...)");
            return (jea) this.a.b(iyxVar, doz.i(lphVar, "StreamProcessorResponsePublisher"));
        }
        iyx iyxVar2 = new iyx(jef.class, this.b, this.c);
        lph lphVar2 = hcb.a;
        ogo.d(lphVar2, "access$getLogger$cp(...)");
        return (jef) this.a.b(iyxVar2, doz.i(lphVar2, "StreamProcessorResponseSubscriber"));
    }
}
