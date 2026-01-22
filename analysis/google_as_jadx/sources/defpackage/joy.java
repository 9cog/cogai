package defpackage;

import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: joy  reason: default package */
/* loaded from: classes.dex */
final class joy implements maa {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public joy(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (this.b != 0) {
            ((jpb) this.a).d();
        } else if (th instanceof CancellationException) {
            jkw jkwVar = (jkw) this.a;
            ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator$2", "onFailure", 211, "ZipfileLanguagePackPopulator.java")).G("Updated Language pack task cancelled for '%s' from location: %s", jpb.c(jkwVar), ((jkv) jkwVar.f.b()).a);
        } else {
            jkw jkwVar2 = (jkw) this.a;
            ((lpe) ((lpe) ((lpe) jpb.a.g()).i(th)).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator$2", "onFailure", 215, "ZipfileLanguagePackPopulator.java")).G("Failed to add file group for '%s' from location: %s", jpb.c(jkwVar2), ((jkv) jkwVar2.f.b()).a);
        }
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        if (this.b != 0) {
            Void r5 = (Void) obj;
            ((jpb) this.a).d();
        } else if (((Boolean) obj).booleanValue()) {
            jkw jkwVar = (jkw) this.a;
            ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator$2", "onSuccess", 197, "ZipfileLanguagePackPopulator.java")).G("Updated file group for group '%s' from location: %s", jpb.c(jkwVar), ((jkv) jkwVar.f.b()).a);
        } else {
            jkw jkwVar2 = (jkw) this.a;
            ((lpe) ((lpe) jpb.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator$2", "onSuccess", 201, "ZipfileLanguagePackPopulator.java")).G("Failed to add file group for '%s' from location: %s", jpb.c(jkwVar2), ((jkv) jkwVar2.f.b()).a);
        }
    }
}
