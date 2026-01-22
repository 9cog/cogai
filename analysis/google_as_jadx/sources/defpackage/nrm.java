package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nrm  reason: default package */
/* loaded from: classes.dex */
public final class nrm implements Runnable {
    final /* synthetic */ pac a;

    public nrm(pac pacVar) {
        this.a = pacVar;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, npn] */
    @Override // java.lang.Runnable
    public final void run() {
        ((nzl) this.a.a).a.p(nkf.k.f("Keepalive failed. The connection is likely gone"));
    }
}
