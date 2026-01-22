package defpackage;
/* compiled from: PG */
/* renamed from: ort  reason: default package */
/* loaded from: classes.dex */
final class ort extends ogp implements ofx {
    private final /* synthetic */ int d;
    public static final ort c = new ort(2);
    public static final ort b = new ort(1);
    public static final ort a = new ort(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ort(int i) {
        super(2);
        this.d = i;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i;
        int i2 = this.d;
        Integer num = null;
        if (i2 != 0) {
            if (i2 != 1) {
                orz orzVar = (orz) obj;
                oel oelVar = (oel) obj2;
                if (oelVar instanceof omg) {
                    omg omgVar = (omg) oelVar;
                    Object bG = omgVar.bG(orzVar.a);
                    Object[] objArr = orzVar.b;
                    int i3 = orzVar.d;
                    objArr[i3] = bG;
                    omg[] omgVarArr = orzVar.c;
                    orzVar.d = i3 + 1;
                    ogo.c(omgVar, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
                    omgVarArr[i3] = omgVar;
                }
                return orzVar;
            }
            oel oelVar2 = (oel) obj2;
            if (oelVar2 instanceof omg) {
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                }
                if (num != null) {
                    i = num.intValue();
                } else {
                    i = 1;
                }
                if (i == 0) {
                    return oelVar2;
                }
                return Integer.valueOf(i + 1);
            }
            return obj;
        }
        omg omgVar2 = (omg) obj;
        oel oelVar3 = (oel) obj2;
        if (omgVar2 == null) {
            if (!(oelVar3 instanceof omg)) {
                return null;
            }
            return (omg) oelVar3;
        }
        return omgVar2;
    }
}
