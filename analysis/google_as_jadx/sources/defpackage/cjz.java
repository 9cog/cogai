package defpackage;

import android.os.RemoteException;
import com.google.android.apps.miphone.aiai.captions.downloadservice.CaptionsDownloadService;
/* compiled from: PG */
/* renamed from: cjz  reason: default package */
/* loaded from: classes.dex */
public final class cjz implements ctn {
    final /* synthetic */ CaptionsDownloadService a;

    public cjz(CaptionsDownloadService captionsDownloadService) {
        this.a = captionsDownloadService;
    }

    @Override // defpackage.ctn
    public final void a(int i, boolean z, cre creVar, boolean z2) {
        boolean z3;
        if (!cre.FOREGROUND.equals(creVar)) {
            return;
        }
        this.a.b.set(false);
        if (i != 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        for (ckd ckdVar : this.a.j.values()) {
            try {
                ckdVar.a.f(z3);
            } catch (RemoteException unused) {
                ((lpe) ((lpe) CaptionsDownloadService.a.f()).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService", "notifyListenersOnDownloadCompletedEvent", 431, "CaptionsDownloadService.java")).s("notifyListenersOnDownloadCompletedEvent() Failed to notify listener.");
            }
        }
        if (!z3) {
            CaptionsDownloadService captionsDownloadService = this.a;
            ((lpe) ((lpe) CaptionsDownloadService.a.f()).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService", "fallbackToBackgroundDownload", 413, "CaptionsDownloadService.java")).s("downloadResourceInForeground(): Foreground download not completed successfully, falling back to background download");
            captionsDownloadService.f.b();
            captionsDownloadService.d.b(cre.BACKGROUND, false, false, true);
        }
        this.a.stopSelf();
    }
}
