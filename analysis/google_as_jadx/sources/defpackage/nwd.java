package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nwd  reason: default package */
/* loaded from: classes.dex */
public final class nwd extends nqz {
    static final nfr b = new nfr("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");
    public final nwa c;
    public final nkl d;

    public nwd(njj njjVar, nwa nwaVar, nkl nklVar) {
        super(njjVar);
        this.c = nwaVar;
        this.d = nklVar;
    }

    @Override // defpackage.nqz, defpackage.njj
    public final void b() {
        this.a.b();
        this.c.a();
    }

    @Override // defpackage.njj
    public final void c(njg njgVar) {
        this.a.c(new nwc(this, njgVar));
    }
}
