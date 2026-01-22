package defpackage;
/* compiled from: PG */
/* renamed from: ffi  reason: default package */
/* loaded from: classes.dex */
final class ffi extends ogp implements oft {
    final /* synthetic */ ewx a;
    final /* synthetic */ ffj b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffi(ewx ewxVar, ffj ffjVar) {
        super(1);
        this.a = ewxVar;
        this.b = ffjVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ewi ewiVar = (ewi) obj;
        ogo.e(ewiVar, "it");
        return Boolean.valueOf(!obr.aq(this.a.b, ((Number) this.b.b.a()).intValue()).contains(ewiVar));
    }
}
