package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jns  reason: default package */
/* loaded from: classes.dex */
public final class jns implements maa {
    final /* synthetic */ String a;

    public jns(String str) {
        this.a = str;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lnz) ((lnz) ((lnz) jnt.a.h().h(lpi.a, "LanguagePackCBTrigger")).i(th)).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger$1", "onFailure", 124, "DownloaderCallbacksTrigger.java")).v("%s callback failed.", this.a);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r5 = (Void) obj;
        ((lnz) ((lnz) jnt.a.b().h(lpi.a, "LanguagePackCBTrigger")).j("com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger$1", "onSuccess", 119, "DownloaderCallbacksTrigger.java")).v("%s callback done.", this.a);
    }
}
