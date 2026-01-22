package defpackage;

import j$.util.Collection;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jpd  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jpd implements kza {
    public final /* synthetic */ jpm a;
    public final /* synthetic */ jkw b;
    private final /* synthetic */ int c;

    public /* synthetic */ jpd(jpm jpmVar, jkw jkwVar, int i) {
        this.c = i;
        this.a = jpmVar;
        this.b = jkwVar;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    hug hugVar = (hug) obj;
                    jkw jkwVar = this.b;
                    ((lpe) ((lpe) jpm.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "installPackage", 198, "ZipfileLanguagePackSourceImpl.java")).v("LanguagePack downloaded (background) for %s", jkwVar);
                    jpm jpmVar = this.a;
                    jpmVar.e.a(jjc.t);
                    jpmVar.f.b(jkwVar);
                    return jkwVar;
                }
                hug hugVar2 = (hug) obj;
                jkw jkwVar2 = this.b;
                if (hugVar2 == null) {
                    ((lpe) ((lpe) jpm.a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getPackage", 319, "ZipfileLanguagePackSourceImpl.java")).v("LanguagePack %s is not known by MDD. Caller probably made an error.", jkwVar2);
                    kyi kyiVar = kyi.a;
                    return new jla(jkwVar2, kyiVar, kyiVar);
                }
                jpm jpmVar2 = this.a;
                ((lpe) ((lpe) jpm.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getPackage", 324, "ZipfileLanguagePackSourceImpl.java")).v("MDD.getFileGroup(%s) complete", hugVar2.c);
                jpmVar2.e.a(jjc.x);
                return jpmVar2.j(jkwVar2, hugVar2);
            }
            hug hugVar3 = (hug) obj;
            jkw jkwVar3 = this.b;
            ((lpe) ((lpe) jpm.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "installPackageHelper", 247, "ZipfileLanguagePackSourceImpl.java")).v("LanguagePack downloaded (foreground) for %s", jkwVar3);
            jpm jpmVar3 = this.a;
            jpmVar3.e.a(jjc.t);
            jpmVar3.f.b(jkwVar3);
            return jkwVar3;
        }
        Void r7 = (Void) obj;
        jkw jkwVar4 = this.b;
        ((lpe) ((lpe) jpm.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "deletePackage", 296, "ZipfileLanguagePackSourceImpl.java")).v("LanguagePack deleted for %s", jkwVar4);
        jpm jpmVar4 = this.a;
        jpmVar4.e.a(jjc.v);
        jnt jntVar = jpmVar4.f;
        Set set = (Set) ((nee) jntVar.b).a;
        if (set.isEmpty()) {
            ((lnz) ((lnz) jnt.a.f().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger", "onUninstallComplete", 68, "DownloaderCallbacksTrigger.java")).v("No #onUninstallComplete callbacks registered. Uninstallation finished for %s", jkwVar4.b());
        } else {
            Collection.EL.stream(set).forEach(new jnr(jntVar, jkwVar4, 0));
        }
        return jkwVar4;
    }
}
