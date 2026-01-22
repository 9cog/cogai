package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: eyz  reason: default package */
/* loaded from: classes.dex */
public final class eyz extends ogp implements oft {
    private final /* synthetic */ int e;
    public static final eyz d = new eyz(3);
    public static final eyz c = new eyz(2);
    public static final eyz b = new eyz(1);
    public static final eyz a = new eyz(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyz(int i) {
        super(1);
        this.e = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    eyt eytVar = (eyt) obj;
                    ogo.e(eytVar, "it");
                    eytVar.p();
                    return ocn.a;
                }
                eyt eytVar2 = (eyt) obj;
                ogo.e(eytVar2, "it");
                eytVar2.n();
                return ocn.a;
            }
            eyt eytVar3 = (eyt) obj;
            ogo.e(eytVar3, "it");
            eytVar3.q();
            return ocn.a;
        }
        eyt eytVar4 = (eyt) obj;
        ogo.e(eytVar4, "it");
        eytVar4.q();
        return ocn.a;
    }
}
