package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ojz  reason: default package */
/* loaded from: classes.dex */
public final class ojz extends ogp implements ofx {
    final /* synthetic */ ogw a;
    final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ojz(ogw ogwVar, boolean z) {
        super(2);
        this.a = ogwVar;
        this.b = z;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        ojx ojxVar;
        oeo oeoVar = (oeo) obj;
        oel oelVar = (oel) obj2;
        if (!(oelVar instanceof ojx)) {
            return oeoVar.plus(oelVar);
        }
        if (((oeo) this.a.a).get(oelVar.getKey()) == null) {
            if (this.b) {
                ojxVar = ((ojx) oelVar).a();
            } else {
                ojxVar = (ojx) oelVar;
            }
            return oeoVar.plus(ojxVar);
        }
        ogw ogwVar = this.a;
        ogwVar.a = ((oeo) ogwVar.a).minusKey(oelVar.getKey());
        return oeoVar.plus(((ojx) oelVar).b());
    }
}
