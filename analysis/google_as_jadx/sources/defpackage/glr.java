package defpackage;
/* compiled from: PG */
/* renamed from: glr  reason: default package */
/* loaded from: classes.dex */
public final class glr implements maa {
    final /* synthetic */ jnl a;
    final /* synthetic */ glx b;

    public glr(glx glxVar, jnl jnlVar) {
        this.a = jnlVar;
        this.b = glxVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) this.b.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$1", "onFailure", (char) 150, "SettingsViewModel.java")).s("#onActive failed for BackgroundDownloadCondition.");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        gko gkoVar = (gko) obj;
        ((abl) this.b.c.get()).i(this.a);
    }
}
