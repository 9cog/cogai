package defpackage;
/* compiled from: PG */
/* renamed from: fzj  reason: default package */
/* loaded from: classes.dex */
final class fzj extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final fzj b = new fzj(1);
    public static final fzj a = new fzj(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fzj(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            fxi fxiVar = (fxi) obj;
            ogo.e(fxiVar, "it");
            String h = fye.h(fxiVar);
            ogo.d(h, "name(...)");
            return h;
        }
        fxi fxiVar2 = (fxi) obj;
        ogo.e(fxiVar2, "it");
        String h2 = fye.h(fxiVar2);
        ogo.d(h2, "name(...)");
        return fye.f(h2);
    }
}
