package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: clb  reason: default package */
/* loaded from: classes.dex */
public final class clb implements ctn {
    final /* synthetic */ cld a;

    public clb(cld cldVar) {
        this.a = cldVar;
    }

    @Override // defpackage.ctn
    public final void a(int i, boolean z, cre creVar, boolean z2) {
        if (!z2) {
            ((lpe) ((lpe) cld.a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator$1", "onDownloadTriggerFinished", 82, "CaptionsActivationOrchestrator.java")).s("CaptionsActivationOrchestrator::onDownloadTriggerFinished(): Components update is not required.");
        } else if (i == 1) {
            this.a.b.ak();
            if (z) {
                this.a.g(1);
            } else {
                this.a.g(3);
            }
        } else if (i == 2) {
            this.a.g(1);
        }
    }
}
