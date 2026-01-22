package defpackage;
/* compiled from: PG */
/* renamed from: blp  reason: default package */
/* loaded from: classes.dex */
public final class blp implements bll {
    public final afr a = new blm();
    private final agp b;

    public blp(agp agpVar) {
        this.b = agpVar;
    }

    @Override // defpackage.bll
    public final void a() {
        wl.n(this.b, false, true, new bln());
    }

    @Override // defpackage.bll
    public final void b(blk blkVar) {
        wl.n(this.b, false, true, new blo(this, blkVar, 0));
    }

    @Override // defpackage.bll
    public final blk c() {
        return (blk) wl.n(this.b, true, false, new blo(1));
    }
}
