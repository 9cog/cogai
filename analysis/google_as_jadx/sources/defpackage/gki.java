package defpackage;
/* compiled from: PG */
/* renamed from: gki  reason: default package */
/* loaded from: classes.dex */
final class gki implements maa {
    final /* synthetic */ obe a;
    private final /* synthetic */ int b;

    public gki(obe obeVar, int i) {
        this.b = i;
        this.a = obeVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ((lpe) ((lpe) ((lpe) gkj.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$5", "onFailure", (char) 294, "LanguagePackDownloaderServiceImpl.java")).s("LanguagePack auto-update setting write request failed. Ignoring request.");
                        mns createBuilder = gko.a.createBuilder();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        obe obeVar = this.a;
                        gko gkoVar = (gko) createBuilder.b;
                        gkoVar.c = 1;
                        gkoVar.b = 1 | gkoVar.b;
                        obeVar.d((gko) createBuilder.m());
                        this.a.b();
                        return;
                    }
                    ((lpe) ((lpe) ((lpe) gkj.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$4", "onFailure", (char) 265, "LanguagePackDownloaderServiceImpl.java")).s("LanguagePack auto-update setting read request failed. Ignoring request.");
                    this.a.c(th);
                    return;
                }
                ((lpe) ((lpe) ((lpe) gkj.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$3", "onFailure", (char) 202, "LanguagePackDownloaderServiceImpl.java")).s("LanguagePack list request failed. Ignoring request.");
                this.a.c(th);
                return;
            }
            ((lpe) ((lpe) ((lpe) gkj.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$1", "onFailure", 'k', "LanguagePackDownloaderServiceImpl.java")).s("LanguagePack download failed. Ignoring download request.");
            mns createBuilder2 = gjt.a.createBuilder();
            gjv gjvVar = gjv.DOWNLOAD_FAILED;
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            obe obeVar2 = this.a;
            gjt gjtVar = (gjt) createBuilder2.b;
            gjtVar.c = gjvVar.f;
            gjtVar.b |= 1;
            obeVar2.d((gjt) createBuilder2.m());
            this.a.b();
            return;
        }
        ((lpe) ((lpe) ((lpe) gkj.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$2", "onFailure", (char) 155, "LanguagePackDownloaderServiceImpl.java")).s("LanguagePack uninstall failed. Ignoring download request.");
        mns createBuilder3 = gkq.a.createBuilder();
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        obe obeVar3 = this.a;
        gkq gkqVar = (gkq) createBuilder3.b;
        gkqVar.c = 2;
        gkqVar.b |= 1;
        obeVar3.d((gkq) createBuilder3.m());
        this.a.b();
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        Void r8 = (Void) obj;
                        mns createBuilder = gko.a.createBuilder();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        obe obeVar = this.a;
                        gko gkoVar = (gko) createBuilder.b;
                        gkoVar.c = 2;
                        gkoVar.b = 1 | gkoVar.b;
                        obeVar.d((gko) createBuilder.m());
                        this.a.b();
                        ((lpe) ((lpe) gkj.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$5", "onSuccess", 289, "LanguagePackDownloaderServiceImpl.java")).s("Set Auto-update setting request completed.");
                        return;
                    }
                    jnl jnlVar = (jnl) obj;
                    mns createBuilder2 = gjx.a.createBuilder();
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    obe obeVar2 = this.a;
                    gjx gjxVar = (gjx) createBuilder2.b;
                    gjxVar.c = jnlVar.e;
                    gjxVar.b |= 1;
                    obeVar2.d((gjx) createBuilder2.m());
                    this.a.b();
                    ((lpe) ((lpe) gkj.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$4", "onSuccess", 260, "LanguagePackDownloaderServiceImpl.java")).s("Get Auto-update setting request completed");
                    return;
                }
                this.a.d((gkm) obj);
                this.a.b();
                ((lpe) ((lpe) gkj.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$3", "onSuccess", 197, "LanguagePackDownloaderServiceImpl.java")).s("QueryLanguagePacks request completed.");
                return;
            }
            gjv gjvVar = (gjv) obj;
            mns createBuilder3 = gjt.a.createBuilder();
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            obe obeVar3 = this.a;
            gjt gjtVar = (gjt) createBuilder3.b;
            gjtVar.c = gjvVar.f;
            gjtVar.b = 1 | gjtVar.b;
            obeVar3.d((gjt) createBuilder3.m());
            this.a.b();
            ((lpe) ((lpe) gkj.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$1", "onSuccess", 102, "LanguagePackDownloaderServiceImpl.java")).t("Download request completed: %d", gjvVar.f);
            return;
        }
        Void r82 = (Void) obj;
        mns createBuilder4 = gkq.a.createBuilder();
        if (!createBuilder4.b.isMutable()) {
            createBuilder4.o();
        }
        obe obeVar4 = this.a;
        gkq gkqVar = (gkq) createBuilder4.b;
        gkqVar.c = 3;
        gkqVar.b |= 1;
        obeVar4.d((gkq) createBuilder4.m());
        this.a.b();
        ((lpe) ((lpe) gkj.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl$2", "onSuccess", 150, "LanguagePackDownloaderServiceImpl.java")).s("Uninstall request completed.");
    }
}
