package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oas  reason: default package */
/* loaded from: classes.dex */
public final class oas extends lyo {
    public final nfz a;

    public oas(nfz nfzVar) {
        this.a = nfzVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lyo
    public final String a() {
        kzh aA = hgz.aA(this);
        aA.b("clientCall", this.a);
        return aA.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lyo
    public final boolean d(Object obj) {
        return super.d(obj);
    }

    @Override // defpackage.lyo
    protected final void l() {
        this.a.a("GrpcFuture was cancelled", null);
    }
}
