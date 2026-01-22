package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jpl  reason: default package */
/* loaded from: classes.dex */
public final class jpl implements maa {
    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) jpm.a.h()).i(th)).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl$1", "onFailure", (char) 149, "ZipfileLanguagePackSourceImpl.java")).s("Pending LP download pings failed.");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        ((lpe) ((lpe) jpm.a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl$1", "onSuccess", 142, "ZipfileLanguagePackSourceImpl.java")).v("Pinged LP downloads for packs: [%s]", jkw.a((lgq) obj));
    }
}
