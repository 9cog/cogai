package defpackage;

import android.content.Intent;
import android.speech.RecognitionService;
import com.google.android.apps.miphone.aiai.app.AiAiSpeechRecognitionService;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: bso  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bso implements Runnable {
    public final /* synthetic */ AiAiSpeechRecognitionService a;
    public final /* synthetic */ Intent b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ bso(AiAiSpeechRecognitionService aiAiSpeechRecognitionService, Intent intent, Object obj, int i) {
        this.d = i;
        this.a = aiAiSpeechRecognitionService;
        this.b = intent;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d != 0) {
            ((lpe) ((lpe) AiAiSpeechRecognitionService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService", "onCheckRecognitionSupport", 128, "AiAiSpeechRecognitionService.java")).s("AiAiSpeechRecognitionService#onCheckRecognitionSupport");
            AiAiSpeechRecognitionService aiAiSpeechRecognitionService = this.a;
            Object obj = this.c;
            Optional optional = aiAiSpeechRecognitionService.b;
            final Intent intent = this.b;
            final RecognitionService.SupportCallback supportCallback = (RecognitionService.SupportCallback) obj;
            optional.ifPresent(new Consumer() { // from class: bsm
                @Override // java.util.function.Consumer
                public final void accept(Object obj2) {
                    lph lphVar = AiAiSpeechRecognitionService.a;
                    ((gim) obj2).d(intent, -1, supportCallback);
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return;
        }
        ((lpe) ((lpe) AiAiSpeechRecognitionService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService", "onStartListening", 77, "AiAiSpeechRecognitionService.java")).s("AiAiSpeechRecognitionService#onStartListening");
        AiAiSpeechRecognitionService aiAiSpeechRecognitionService2 = this.a;
        Object obj2 = this.c;
        aiAiSpeechRecognitionService2.b.ifPresent(new bsj(aiAiSpeechRecognitionService2, this.b, (RecognitionService.Callback) obj2, 2));
    }
}
