package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oka  reason: default package */
/* loaded from: classes.dex */
public final class oka extends ogp implements ofx {
    private final /* synthetic */ int c;
    public static final oka b = new oka(1);
    public static final oka a = new oka(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oka(int i) {
        super(2);
        this.c = i;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.c != 0) {
            oeo oeoVar = (oeo) obj;
            oel oelVar = (oel) obj2;
            if (oelVar instanceof ojx) {
                return oeoVar.plus(((ojx) oelVar).a());
            }
            return oeoVar.plus(oelVar);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        oel oelVar2 = (oel) obj2;
        boolean z = true;
        if (!booleanValue && !(oelVar2 instanceof ojx)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
