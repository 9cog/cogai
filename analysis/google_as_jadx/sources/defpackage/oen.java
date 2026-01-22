package defpackage;
/* compiled from: PG */
/* renamed from: oen  reason: default package */
/* loaded from: classes.dex */
public final class oen extends ogp implements ofx {
    public static final oen a = new oen();

    public oen() {
        super(2);
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        oeo oeoVar = (oeo) obj;
        oel oelVar = (oel) obj2;
        ogo.e(oeoVar, "acc");
        ogo.e(oelVar, "element");
        oeo minusKey = oeoVar.minusKey(oelVar.getKey());
        if (minusKey != oep.a) {
            oek oekVar = (oek) minusKey.get(oek.b);
            if (oekVar == null) {
                return new oeh(minusKey, oelVar);
            }
            oeo minusKey2 = minusKey.minusKey(oek.b);
            if (minusKey2 == oep.a) {
                return new oeh(oelVar, oekVar);
            }
            return new oeh(new oeh(minusKey2, oelVar), oekVar);
        }
        return oelVar;
    }
}
