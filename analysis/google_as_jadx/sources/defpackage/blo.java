package defpackage;
/* compiled from: PG */
/* renamed from: blo  reason: default package */
/* loaded from: classes.dex */
final class blo extends ogp implements oft {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public blo(int i) {
        super(1);
        this.c = i;
        this.b = "SELECT * FROM action_invocation_meta WHERE table_name == ?";
        this.a = "action_invocations";
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        blk blkVar;
        if (this.c != 0) {
            bdx bdxVar = (bdx) obj;
            ogo.e(bdxVar, "_connection");
            aih l = bdxVar.l((String) this.b);
            try {
                l.i(1, (String) this.a);
                int w = wn.w(l, "table_name");
                int w2 = wn.w(l, "last_updated_time_in_millis");
                if (l.m()) {
                    blkVar = new blk(l.e(w), l.c(w2));
                } else {
                    blkVar = null;
                }
                return blkVar;
            } finally {
                l.j();
            }
        }
        bdx bdxVar2 = (bdx) obj;
        ogo.e(bdxVar2, "_connection");
        ((blp) this.a).a.d(bdxVar2, this.b);
        return ocn.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public blo(blp blpVar, blk blkVar, int i) {
        super(1);
        this.c = i;
        this.a = blpVar;
        this.b = blkVar;
    }
}
