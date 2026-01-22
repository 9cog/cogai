package defpackage;
/* compiled from: PG */
/* renamed from: cdy  reason: default package */
/* loaded from: classes.dex */
final class cdy implements maa {
    final /* synthetic */ cdz a;

    public cdy(cdz cdzVar) {
        this.a = cdzVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (th instanceof cdn) {
            this.a.d.b((cdn) th);
        } else {
            cdz cdzVar = this.a;
            cdzVar.d.b(new cdn(th));
        }
        this.a.close();
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r4 = (Void) obj;
        ((lpe) ((lpe) cdz.a.f()).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/EmotionRecognitionSessionImpl$1", "onSuccess", 123, "EmotionRecognitionSessionImpl.java")).s("startEmotionRecognition(): Finished emotion recognition");
    }
}
