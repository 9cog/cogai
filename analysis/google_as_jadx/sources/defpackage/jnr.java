package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jnr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jnr implements Consumer {
    public final /* synthetic */ jnt a;
    public final /* synthetic */ jkw b;
    private final /* synthetic */ int c;

    public /* synthetic */ jnr(jnt jntVar, jkw jkwVar, int i) {
        this.c = i;
        this.a = jntVar;
        this.b = jkwVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                final jnv jnvVar = (jnv) obj;
                final jkw jkwVar = this.b;
                this.a.a(new Runnable() { // from class: jnq
                    /* JADX WARN: Type inference failed for: r5v1, types: [jnw, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r5v2, types: [jnu, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r5v3, types: [jnv, java.lang.Object] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i2 = r3;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                jkw jkwVar2 = jkwVar;
                                ?? r5 = jnvVar;
                                ((lnz) ((lnz) jnt.a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onInstallRequest", 104, "DownloaderCallbacksTrigger.java")).G("Triggering callback on request of [%s]: %s", jkwVar2.b(), r5.getClass().getName());
                                r5.a();
                                return;
                            }
                            jkw jkwVar3 = jkwVar;
                            ?? r52 = jnvVar;
                            ((lnz) ((lnz) jnt.a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onInstallComplete", 54, "DownloaderCallbacksTrigger.java")).G("Triggering callback on installation of [%s]: %s", jkwVar3.b(), r52.getClass().getName());
                            r52.a();
                            return;
                        }
                        jkw jkwVar4 = jkwVar;
                        ?? r53 = jnvVar;
                        ((lnz) ((lnz) jnt.a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onUninstallComplete", 79, "DownloaderCallbacksTrigger.java")).G("Triggering callback on uninstall of [%s]: %s", jkwVar4.b(), r53.getClass().getName());
                        r53.a();
                    }
                }, "request_".concat(String.valueOf(jkwVar.b())));
                return;
            }
            final jnu jnuVar = (jnu) obj;
            final jkw jkwVar2 = this.b;
            this.a.a(new Runnable() { // from class: jnq
                /* JADX WARN: Type inference failed for: r5v1, types: [jnw, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r5v2, types: [jnu, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r5v3, types: [jnv, java.lang.Object] */
                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = r3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            jkw jkwVar22 = jkwVar2;
                            ?? r5 = jnuVar;
                            ((lnz) ((lnz) jnt.a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onInstallRequest", 104, "DownloaderCallbacksTrigger.java")).G("Triggering callback on request of [%s]: %s", jkwVar22.b(), r5.getClass().getName());
                            r5.a();
                            return;
                        }
                        jkw jkwVar3 = jkwVar2;
                        ?? r52 = jnuVar;
                        ((lnz) ((lnz) jnt.a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onInstallComplete", 54, "DownloaderCallbacksTrigger.java")).G("Triggering callback on installation of [%s]: %s", jkwVar3.b(), r52.getClass().getName());
                        r52.a();
                        return;
                    }
                    jkw jkwVar4 = jkwVar2;
                    ?? r53 = jnuVar;
                    ((lnz) ((lnz) jnt.a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onUninstallComplete", 79, "DownloaderCallbacksTrigger.java")).G("Triggering callback on uninstall of [%s]: %s", jkwVar4.b(), r53.getClass().getName());
                    r53.a();
                }
            }, "install_".concat(String.valueOf(jkwVar2.b())));
            return;
        }
        final jnw jnwVar = (jnw) obj;
        final jkw jkwVar3 = this.b;
        this.a.a(new Runnable() { // from class: jnq
            /* JADX WARN: Type inference failed for: r5v1, types: [jnw, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v2, types: [jnu, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v3, types: [jnv, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = r3;
                if (i2 != 0) {
                    if (i2 != 1) {
                        jkw jkwVar22 = jkwVar3;
                        ?? r5 = jnwVar;
                        ((lnz) ((lnz) jnt.a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onInstallRequest", 104, "DownloaderCallbacksTrigger.java")).G("Triggering callback on request of [%s]: %s", jkwVar22.b(), r5.getClass().getName());
                        r5.a();
                        return;
                    }
                    jkw jkwVar32 = jkwVar3;
                    ?? r52 = jnwVar;
                    ((lnz) ((lnz) jnt.a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onInstallComplete", 54, "DownloaderCallbacksTrigger.java")).G("Triggering callback on installation of [%s]: %s", jkwVar32.b(), r52.getClass().getName());
                    r52.a();
                    return;
                }
                jkw jkwVar4 = jkwVar3;
                ?? r53 = jnwVar;
                ((lnz) ((lnz) jnt.a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onUninstallComplete", 79, "DownloaderCallbacksTrigger.java")).G("Triggering callback on uninstall of [%s]: %s", jkwVar4.b(), r53.getClass().getName());
                r53.a();
            }
        }, "uninstall_".concat(String.valueOf(jkwVar3.b())));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
