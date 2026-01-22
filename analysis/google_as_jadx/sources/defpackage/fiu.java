package defpackage;
/* compiled from: PG */
/* renamed from: fiu  reason: default package */
/* loaded from: classes.dex */
public final class fiu extends ogp implements oft {
    private final /* synthetic */ int d;
    public static final fiu c = new fiu(2);
    public static final fiu b = new fiu(1);
    public static final fiu a = new fiu(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fiu(int i) {
        super(1);
        this.d = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                fip fipVar = (fip) obj;
                ogo.e(fipVar, "it");
                return Integer.valueOf(fipVar.d);
            }
            fip fipVar2 = (fip) obj;
            ogo.e(fipVar2, "it");
            return Boolean.valueOf(!fipVar2.f);
        }
        fip fipVar3 = (fip) obj;
        ogo.e(fipVar3, "it");
        return fipVar3.a.toString();
    }
}
