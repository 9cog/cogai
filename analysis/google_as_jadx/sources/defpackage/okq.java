package defpackage;
/* compiled from: PG */
/* renamed from: okq  reason: default package */
/* loaded from: classes.dex */
public final class okq extends oro {
    public final oja b;

    public okq(oeo oeoVar, oei oeiVar) {
        super(oeoVar, oeiVar);
        this.b = new oja(0, ojd.a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.oro, defpackage.oje
    public final void bL(Object obj) {
        do {
            int i = this.b.b;
            if (i != 0) {
                if (i == 1) {
                    oei oeiVar = this.e;
                    oqx.a(ogl.I(oeiVar), ogy.Z(obj, oeiVar));
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!this.b.c(0, 2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.oro, defpackage.olt
    public final void bR(Object obj) {
        bL(obj);
    }
}
