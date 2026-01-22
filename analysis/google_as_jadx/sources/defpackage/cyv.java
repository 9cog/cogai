package defpackage;

import java.io.File;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cyv  reason: default package */
/* loaded from: classes.dex */
public final class cyv implements maa {
    final /* synthetic */ cyy a;

    public cyv(cyy cyyVar) {
        this.a = cyyVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cyy.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/settingsui/data/SettingsModelAvailableViewModel$2", "onFailure", '~', "SettingsModelAvailableViewModel.java")).s("SettingsModelAvailableViewModel: Error checking VB model availability");
        this.a.c.i((Object) false);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.a.c.i(Boolean.valueOf(new File((String) obj, "vb_audio_set_640ms.tflite").exists()));
    }
}
