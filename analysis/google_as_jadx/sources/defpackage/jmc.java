package defpackage;
/* compiled from: PG */
/* renamed from: jmc  reason: default package */
/* loaded from: classes.dex */
public final class jmc implements maa {
    final /* synthetic */ jmd a;

    public jmc(jmd jmdVar) {
        this.a = jmdVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        this.a.d.a(jjc.I.a(3));
        ((lpe) ((lpe) ((lpe) jmd.a.g()).i(th)).j("com/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/LanguagePackMaintenance$1", "onFailure", 'P', "LanguagePackMaintenance.java")).s("Error when background downloading LanguagePacks");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r5 = (Void) obj;
        ((lpe) ((lpe) jmd.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/LanguagePackMaintenance$1", "onSuccess", 73, "LanguagePackMaintenance.java")).s("Background LanguagePack updates finished successfully");
        this.a.d.a(jjc.I.a(1));
    }
}
