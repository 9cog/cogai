package defpackage;

import android.speech.RecognitionService;
import com.google.android.apps.miphone.aiai.app.AiAiSpeechRecognitionService;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: bsu  reason: default package */
/* loaded from: classes.dex */
public abstract class bsu extends RecognitionService implements ndy {
    private volatile ndr a;
    private final Object b = new Object();
    private boolean c = false;

    @Override // defpackage.ndy
    /* renamed from: a */
    public final ndr aV() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = new ndr(this);
                }
            }
        }
        return this.a;
    }

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // android.app.Service
    public final void onCreate() {
        if (!this.c) {
            this.c = true;
            AiAiSpeechRecognitionService aiAiSpeechRecognitionService = (AiAiSpeechRecognitionService) this;
            bkb bkbVar = (bkb) bh();
            aiAiSpeechRecognitionService.b = Optional.of((gim) bkbVar.e.fX.a());
            aiAiSpeechRecognitionService.c = (eqg) bkbVar.e.cb.a();
        }
        super.onCreate();
    }
}
