package defpackage;
/* compiled from: PG */
/* renamed from: blf  reason: default package */
/* loaded from: classes.dex */
final class blf extends ogp implements oft {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public blf(blg blgVar, bla blaVar, int i) {
        super(1);
        this.c = i;
        this.a = blgVar;
        this.b = blaVar;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            bdx bdxVar = (bdx) obj;
            ogo.e(bdxVar, "_connection");
            aih l = bdxVar.l((String) this.b);
            try {
                l.i(1, (String) this.a);
                l.m();
                l.j();
                return ocn.a;
            } catch (Throwable th) {
                l.j();
                throw th;
            }
        }
        bdx bdxVar2 = (bdx) obj;
        ogo.e(bdxVar2, "_connection");
        ((blg) this.a).a.d(bdxVar2, this.b);
        return ocn.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public blf(String str, int i) {
        super(1);
        this.c = i;
        this.b = "DELETE FROM action_invocations WHERE app_key == ?";
        this.a = str;
    }
}
