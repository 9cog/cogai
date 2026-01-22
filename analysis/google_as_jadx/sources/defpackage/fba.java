package defpackage;
/* compiled from: PG */
/* renamed from: fba  reason: default package */
/* loaded from: classes.dex */
public final class fba extends ogp implements oft {
    private final /* synthetic */ int d;
    public static final fba c = new fba(3);
    public static final fba b = new fba(2);
    public static final fba a = new fba(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fba(int i) {
        super(1);
        this.d = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ogo.e((ewo) obj, "it");
                    return true;
                }
                hdy hdyVar = (hdy) obj;
                ogo.e(hdyVar, "it");
                return Boolean.valueOf(((gaa) hdyVar.f()).a);
            }
            fzz fzzVar = (fzz) obj;
            ogo.e(fzzVar, "it");
            return fzzVar.a();
        }
        fzy fzyVar = (fzy) obj;
        ogo.e(fzyVar, "it");
        return Boolean.valueOf(fzyVar.a());
    }
}
