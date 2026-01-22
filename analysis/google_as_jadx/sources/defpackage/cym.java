package defpackage;
/* compiled from: PG */
/* renamed from: cym  reason: default package */
/* loaded from: classes.dex */
public final class cym implements maa {
    final /* synthetic */ cyq a;

    public cym(cyq cyqVar) {
        this.a = cyqVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cyq.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/settingsui/data/ForegroundDownloadViewModel$1", "onFailure", 'J', "ForegroundDownloadViewModel.java")).s("loadInitialDownloadState(): error checking if download is in progress.");
        this.a.b.i(cyp.IDLE);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        cyp cypVar;
        if (((Boolean) obj).booleanValue()) {
            cypVar = cyp.DOWNLOAD_IN_PROGRESS;
        } else {
            cypVar = cyp.IDLE;
        }
        this.a.b.i(cypVar);
    }
}
