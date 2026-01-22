package defpackage;

import android.os.SystemClock;
import android.speech.tts.UtteranceProgressListener;
/* compiled from: PG */
/* renamed from: dhc  reason: default package */
/* loaded from: classes.dex */
final class dhc extends UtteranceProgressListener {
    final /* synthetic */ dhe a;

    public dhc(dhe dheVar) {
        this.a = dheVar;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onDone(String str) {
        ((lpe) ((lpe) dhe.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "handleRequestSuccess", 466, "TtsSynthesizerImpl.java")).v("TtsSynthesizerImpl::handleRequestSuccess(): requestId: %s", str);
        dhe dheVar = this.a;
        dhd dhdVar = (dhd) dheVar.c.get(str);
        if (dhdVar == null) {
            ((lpe) ((lpe) dhe.a.g()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl", "handleRequestSuccess", 470, "TtsSynthesizerImpl.java")).v("TtsSynthesizerImpl::handleRequestSuccess(): Illegal requestId: %s. The entry doesn't exist", str);
            return;
        }
        dhdVar.c = new dgi(dhdVar.a, SystemClock.elapsedRealtime() - dhdVar.b);
        dhdVar.f = 2;
        dheVar.h();
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str) {
        this.a.g(str, "utteranceProgressListener.onError(): Error synthesizing the text.");
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str, int i) {
        this.a.g(str, String.format("utteranceProgressListener.onError(): Error synthesizing the text. Error Code: %s", Integer.valueOf(i)));
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStart(String str) {
    }
}
