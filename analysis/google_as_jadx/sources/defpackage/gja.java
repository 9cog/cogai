package defpackage;

import android.content.Context;
import com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager.LanguagePackAutoUpdateWorker;
/* compiled from: PG */
/* renamed from: gja  reason: default package */
/* loaded from: classes.dex */
public final class gja implements efv {
    private final Context a;

    public gja(Context context) {
        this.a = context;
    }

    @Override // defpackage.efv
    public final void a(efu efuVar) {
        ((lpe) ((lpe) fmb.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/LanguagePackMddTaskScheduler$LanguagePackLocaleChangeListener", "onLocaleChanged", 142, "LanguagePackMddTaskScheduler.java")).s("Triggering LanguagePackMaintenance in AiAi due to system locale change");
        aqi c = aaw.c(this.a);
        apg apgVar = apg.APPEND_OR_REPLACE;
        nzn ac = nzn.ac(LanguagePackAutoUpdateWorker.class);
        ogo.e(apgVar, "existingWorkPolicy");
        new arv((ask) c, "com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager.LanguagePackAutoUpdateWorker_Locale", apgVar, obr.N(ac)).h();
    }

    @Override // defpackage.efv
    public final /* synthetic */ void b() {
    }
}
