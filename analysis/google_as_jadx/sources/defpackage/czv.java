package defpackage;
/* compiled from: PG */
/* renamed from: czv  reason: default package */
/* loaded from: classes.dex */
public final class czv extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final czv b = new czv(1);
    public static final czv a = new czv(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czv(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            dah dahVar = (dah) obj;
            ogo.e(dahVar, "attacher");
            dahVar.b();
            return ocn.a;
        }
        dau dauVar = (dau) obj;
        ogo.e(dauVar, "attacher");
        dauVar.h();
        return ocn.a;
    }
}
