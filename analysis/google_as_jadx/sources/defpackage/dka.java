package defpackage;

import java.io.File;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dka  reason: default package */
/* loaded from: classes.dex */
public final class dka implements maa {
    final /* synthetic */ dkd a;

    public dka(dkd dkdVar) {
        this.a = dkdVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) dkd.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionViewModel$1", "onFailure", (char) 223, "CaptionViewModel.java")).s("CaptionViewModel: Error checking VB model availability");
        this.a.q.i((Object) false);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.a.q.i(Boolean.valueOf(new File((String) obj, "vb_audio_set_640ms.tflite").exists()));
    }
}
