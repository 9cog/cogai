package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: isb  reason: default package */
/* loaded from: classes.dex */
public final class isb implements iye {
    final /* synthetic */ isc a;

    public isb(isc iscVar) {
        this.a = iscVar;
    }

    @Override // defpackage.iye
    public final void d() {
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/HttpDownloadProtocol$LifecycleCallbackImpl", "downloadEnqueued", 316, "HttpDownloadProtocol.java")).s("A download has been enqueued.");
        if (this.a.b.compareAndSet(true, false)) {
            isc iscVar = this.a;
            iscVar.a.c(new isa());
        }
    }

    @Override // defpackage.iye
    public final void e() {
        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/packs/HttpDownloadProtocol$LifecycleCallbackImpl", "pausedForConnectivity", 305, "HttpDownloadProtocol.java")).s("All downloads are paused waiting for connectivity.");
        if (this.a.b.compareAndSet(false, true)) {
            isc iscVar = this.a;
            iscVar.a.c(new isa());
        }
    }

    @Override // defpackage.iye
    public final void c() {
    }
}
