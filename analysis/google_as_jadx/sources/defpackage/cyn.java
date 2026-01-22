package defpackage;

import android.os.RemoteException;
/* compiled from: PG */
/* renamed from: cyn  reason: default package */
/* loaded from: classes.dex */
public final class cyn implements maa {
    final /* synthetic */ cyq a;
    final /* synthetic */ pac b;

    public cyn(cyq cyqVar, pac pacVar) {
        this.b = pacVar;
        this.a = cyqVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cyq.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/settingsui/data/ForegroundDownloadViewModel$2", "onFailure", 'n', "ForegroundDownloadViewModel.java")).s("downloadResourceInForeground(): Remote error downloading resources in foreground");
        this.a.b.i(cyp.DOWNLOAD_FAILED);
        this.b.y();
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        try {
            ((cky) obj).b.h();
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) cyq.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/settingsui/data/ForegroundDownloadViewModel$2", "onSuccess", 'd', "ForegroundDownloadViewModel.java")).s("downloadResourceInForeground(): Remote error downloading resources in foreground");
            this.a.b.i(cyp.DOWNLOAD_FAILED);
            this.b.y();
        }
    }
}
