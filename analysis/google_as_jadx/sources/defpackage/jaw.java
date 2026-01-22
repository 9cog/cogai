package defpackage;
/* compiled from: PG */
/* renamed from: jaw  reason: default package */
/* loaded from: classes.dex */
public final class jaw implements iys {
    private final boolean a;

    public jaw(boolean z) {
        this.a = z;
    }

    @Override // defpackage.iys
    public final /* synthetic */ iyt a(iyx iyxVar) {
        return hgz.i(this, iyxVar);
    }

    @Override // defpackage.iys
    public final /* synthetic */ iyt b(iyx iyxVar, oft oftVar) {
        return hgz.j(this, iyxVar, oftVar);
    }

    @Override // defpackage.iys
    public final hie c(iyx iyxVar) {
        if (this.a) {
            return new iyy(new jao("Chronicle disabled via startup flags."));
        }
        return new iyy(new jao("Chronicle not present in build."));
    }

    public jaw() {
        this(false);
    }
}
