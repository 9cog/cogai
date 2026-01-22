package defpackage;
/* compiled from: PG */
/* renamed from: ns  reason: default package */
/* loaded from: classes.dex */
final class ns extends ogp implements ofi {
    final /* synthetic */ nx a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns(nx nxVar, int i) {
        super(0);
        this.b = i;
        this.a = nxVar;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        int i = this.b;
        nx nxVar = this.a;
        if (i != 0) {
            nxVar.c();
            return ocn.a;
        }
        nxVar.b();
        return ocn.a;
    }
}
