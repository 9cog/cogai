package defpackage;

import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: jum  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jum implements Callable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ jum(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (this.b != 0) {
            ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "cancel", 270, "SodaSpeechRecognizer.java")).s("Offline recognizer - stop detection");
            juo juoVar = (juo) this.a;
            if (juoVar.v.compareAndSet(false, true)) {
                juoVar.l.e(new jse());
                hqd hqdVar = juoVar.w;
                if (hqdVar != null) {
                    hqdVar.f();
                }
            }
            return null;
        }
        ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$SodaCallbackImpl", "handleStart", 845, "SodaSpeechRecognizer.java")).s("#handleStart");
        jun junVar = (jun) this.a;
        hqd hqdVar2 = junVar.b.w;
        if (hqdVar2 != null) {
            hqdVar2.d();
        }
        kzi kziVar = junVar.b.f;
        if (kziVar.e()) {
            ((jsl) kziVar.b()).a();
        }
        kzi kziVar2 = junVar.a;
        if (kziVar2.e()) {
            ((jtx) kziVar2.b()).c();
        }
        return null;
    }
}
