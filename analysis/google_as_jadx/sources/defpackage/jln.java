package defpackage;
/* compiled from: PG */
/* renamed from: jln  reason: default package */
/* loaded from: classes.dex */
public final class jln extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final jln b = new jln(1);
    public static final jln a = new jln(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jln(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            lgq lgqVar = (lgq) obj;
            ogo.b(lgqVar);
            return hgz.D(lgqVar);
        }
        jkw jkwVar = (jkw) obj;
        ogo.e(jkwVar, "it");
        return mgb.I(jkwVar);
    }
}
