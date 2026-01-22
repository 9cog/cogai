package defpackage;

import android.os.RemoteException;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cni  reason: default package */
/* loaded from: classes.dex */
final class cni implements maa {
    final /* synthetic */ Locale a;
    final /* synthetic */ cre b;
    final /* synthetic */ Optional c;
    final /* synthetic */ Optional d;

    public cni(Locale locale, cre creVar, Optional optional, Optional optional2) {
        this.a = locale;
        this.b = creVar;
        this.c = optional;
        this.d = optional2;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cnq.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$2", "onFailure", (char) 460, "RemoteLanguageManagerImpl.java")).s("triggerLanguageResourcesDownload(): Failed to initialize remote language manager");
        this.d.ifPresent(new cnd(3));
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        cre creVar = this.b;
        cky ckyVar = (cky) obj;
        String languageTag = this.a.toLanguageTag();
        String name = creVar.name();
        try {
            ckn cknVar = ckyVar.b;
            Optional optional = this.c;
            lph lphVar = cnq.a;
            cknVar.m(languageTag, name, (ckk) optional.map(new cmz(0)).orElse(null), (ckh) this.d.map(new cmz(1)).orElse(null));
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) cnq.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$2", "onSuccess", (char) 452, "RemoteLanguageManagerImpl.java")).s("triggerLanguageResourcesDownload(): Remote error while triggering");
            this.d.ifPresent(new cnd(4));
        }
    }
}
