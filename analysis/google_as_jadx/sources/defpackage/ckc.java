package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.apps.miphone.aiai.captions.downloadservice.CaptionsDownloadService;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: ckc  reason: default package */
/* loaded from: classes.dex */
public final class ckc implements clo {
    public final /* synthetic */ ckq a;

    public ckc(ckq ckqVar) {
        this.a = ckqVar;
    }

    public final void a(Optional optional) {
        try {
            this.a.g((String) optional.map(new cjx(3)).orElse(null));
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3", "onLanguageActivityResult", (char) 501, "CaptionsDownloadService.java")).s("onLanguageActivityResult(): Remote error while updating listener.");
        }
    }

    @Override // defpackage.clo
    public final void aY(lgy lgyVar) {
        try {
            ckq ckqVar = this.a;
            lph lphVar = CaptionsDownloadService.a;
            Bundle bundle = new Bundle();
            lnq it = lgyVar.keySet().iterator();
            while (it.hasNext()) {
                Locale locale = (Locale) it.next();
                cll cllVar = (cll) lgyVar.get(locale);
                if (cllVar != null) {
                    bundle.putInt(locale.toLanguageTag(), cllVar.e);
                }
            }
            ckqVar.h(bundle);
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3", "onLanguageStatesChanged", (char) 490, "CaptionsDownloadService.java")).s("onLanguageStatesChanged(): Remote error while updating listener.");
        }
    }

    @Override // defpackage.clo
    public final void c(boolean z) {
        try {
            this.a.j(z);
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3", "onShouldShowTranslateChipChanged", (char) 511, "CaptionsDownloadService.java")).s("onLanguageActivityResult(): Remote error while updating listener.");
        }
    }

    public final void d() {
        try {
            this.a.k();
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3", "onTranslateActivated", (char) 468, "CaptionsDownloadService.java")).s("onTranslateActivated(): Remote error while updating listener.");
        }
    }

    public final void e() {
        try {
            this.a.l();
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3", "onTranslateDeactivated", (char) 479, "CaptionsDownloadService.java")).s("onTranslateDeactivated(): Remote error while updating listener.");
        }
    }

    public final void f(Locale locale) {
        try {
            this.a.e(locale.toLanguageTag());
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3", "onUserSelectedAudioLanguageChanged", (char) 446, "CaptionsDownloadService.java")).s("onUserSelectedAudioLanguageChanged(): Remote error while updating listener.");
        }
    }
}
