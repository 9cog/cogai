package defpackage;
/* compiled from: PG */
/* renamed from: ceu  reason: default package */
/* loaded from: classes.dex */
final class ceu implements maa {
    final /* synthetic */ cev a;

    public ceu(cev cevVar) {
        this.a = cevVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        boolean z = th instanceof ceb;
        cev cevVar = this.a;
        if (z) {
            cevVar.b.d((ceb) th);
            return;
        }
        cevVar.b.d(new ceb("Unexpected error", th, 7));
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r4 = (Void) obj;
        ((lpe) ((lpe) cev.a.f()).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/SoundRecognitionSessionImpl$2", "onSuccess", 156, "SoundRecognitionSessionImpl.java")).s("startSoundRecognition(): Finished sound recognition");
    }
}
