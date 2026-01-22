package defpackage;

import j$.util.Collection;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jnt  reason: default package */
/* loaded from: classes.dex */
public final class jnt {
    public static final lob a = lob.m("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger");
    public final obt b;
    private final obt c;
    private final obt d;
    private final mar e;

    public jnt(obt obtVar, obt obtVar2, obt obtVar3, mar marVar) {
        this.c = obtVar;
        this.b = obtVar2;
        this.d = obtVar3;
        this.e = marVar;
    }

    public final void a(Runnable runnable, String str) {
        kxc.d(knj.A(runnable, this.e)).g(new jns(str), this.e);
    }

    public final void b(jkw jkwVar) {
        Set set = (Set) ((nee) this.c).a;
        if (set.isEmpty()) {
            ((lnz) ((lnz) a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onInstallComplete", 43, "DownloaderCallbacksTrigger.java")).v("No #onInstallComplete callbacks registered. Installation finished for %s", jkwVar.b());
        } else {
            Collection.EL.stream(set).forEach(new jnr(this, jkwVar, 1));
        }
    }

    public final void c(jkw jkwVar) {
        Set set = (Set) ((nee) this.d).a;
        if (set.isEmpty()) {
            ((lnz) ((lnz) a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onInstallRequest", 93, "DownloaderCallbacksTrigger.java")).v("No #onInstallRequest callbacks registered. Request logged for %s", jkwVar.b());
        } else {
            Collection.EL.stream(set).forEach(new jnr(this, jkwVar, 2));
        }
    }
}
