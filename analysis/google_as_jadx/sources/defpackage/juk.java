package defpackage;
/* compiled from: PG */
/* renamed from: juk  reason: default package */
/* loaded from: classes.dex */
final class juk implements maa {
    final /* synthetic */ juo a;

    public juk(juo juoVar) {
        this.a = juoVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lnz) ((lnz) ((lnz) juo.a.h()).i(th)).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "handleDetectionError", 413, "SodaSpeechRecognizer.java")).s("startDetection failed");
        juo juoVar = this.a;
        juoVar.b.g();
        jsk jskVar = th;
        while (true) {
            if (jskVar != null) {
                if (jsk.class.isInstance(jskVar)) {
                    break;
                }
                jskVar = jskVar.getCause();
            } else {
                jskVar = null;
                break;
            }
        }
        if (jskVar instanceof jsk) {
            ((lnz) ((lnz) ((lnz) juo.a.h()).i(th)).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "handleDetectionError", 417, "SodaSpeechRecognizer.java")).s("Transcription error");
            juoVar.l.e(jskVar);
            return;
        }
        ((lnz) ((lnz) ((lnz) juo.a.h()).i(th)).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "handleDetectionError", 420, "SodaSpeechRecognizer.java")).s("Recognizer generic error");
        juoVar.l.e(new jsi(1));
    }

    @Override // defpackage.maa
    public final void b(Object obj) {
        ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$1", "onSuccess", 379, "SodaSpeechRecognizer.java")).s("Audio process finished, transcription completed.");
    }
}
