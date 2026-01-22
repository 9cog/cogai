package defpackage;

import android.content.AttributionSource;
import android.content.Intent;
import com.google.android.apps.miphone.aiai.app.AiAiSpeechRecognitionService;
/* compiled from: PG */
/* renamed from: bsp  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bsp implements Runnable {
    public final /* synthetic */ AiAiSpeechRecognitionService a;
    public final /* synthetic */ Intent b;
    public final /* synthetic */ AttributionSource c;
    public final /* synthetic */ Object d;
    private final /* synthetic */ int e;

    public /* synthetic */ bsp(AiAiSpeechRecognitionService aiAiSpeechRecognitionService, Intent intent, AttributionSource attributionSource, Object obj, int i) {
        this.e = i;
        this.a = aiAiSpeechRecognitionService;
        this.b = intent;
        this.c = attributionSource;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.e != 0) {
            ((lpe) ((lpe) AiAiSpeechRecognitionService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService", "onCheckRecognitionSupport", 146, "AiAiSpeechRecognitionService.java")).s("AiAiSpeechRecognitionService#onCheckRecognitionSupport#AndroidU");
            AiAiSpeechRecognitionService aiAiSpeechRecognitionService = this.a;
            Object obj = this.d;
            aiAiSpeechRecognitionService.b.ifPresent(new bsj(this.b, this.c, obj, 0));
            return;
        }
        ((lpe) ((lpe) AiAiSpeechRecognitionService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService", "onTriggerModelDownload", 180, "AiAiSpeechRecognitionService.java")).s("AiAiSpeechRecognitionService#onTriggerModelDownload#AndroidU");
        AiAiSpeechRecognitionService aiAiSpeechRecognitionService2 = this.a;
        Object obj2 = this.d;
        aiAiSpeechRecognitionService2.b.ifPresent(new bsj(this.b, this.c, obj2, 1));
    }
}
