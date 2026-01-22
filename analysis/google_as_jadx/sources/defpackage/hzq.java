package defpackage;
/* compiled from: PG */
/* renamed from: hzq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hzq implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ mnz b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ hzq(hzv hzvVar, hvs hvsVar, hvj hvjVar, int i) {
        this.d = i;
        this.c = hzvVar;
        this.a = hvsVar;
        this.b = hvjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [lzc, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                kzi kziVar = (kzi) obj;
                return ((hzv) this.c).c.l((hvs) this.a, (hvj) this.b);
            }
            icc iccVar = (icc) obj;
            iey.d("%s: Missing file. Logging and deleting file group.", "FileGroupManager");
            mnz mnzVar = this.b;
            hzv hzvVar = (hzv) this.a;
            hzv.A(1062, hzvVar.b, (hvj) mnzVar);
            hzvVar.h.h();
            return hzvVar.q(hzvVar.c.i(((icm) this.c).a), new hze(1));
        }
        hvj hvjVar = (hvj) obj;
        if (hvjVar == null) {
            return mgb.I(hzu.PENDING);
        }
        ?? r0 = this.c;
        mnz mnzVar2 = this.b;
        hzv hzvVar2 = (hzv) this.a;
        return hzvVar2.C((hvs) mnzVar2, hvjVar, r0, new ggp(hzvVar2.b, (byte[]) null));
    }

    public /* synthetic */ hzq(hzv hzvVar, mnz mnzVar, Object obj, int i) {
        this.d = i;
        this.a = hzvVar;
        this.b = mnzVar;
        this.c = obj;
    }
}
