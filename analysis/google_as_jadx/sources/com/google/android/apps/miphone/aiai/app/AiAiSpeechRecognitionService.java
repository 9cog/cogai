package com.google.android.apps.miphone.aiai.app;

import android.content.AttributionSource;
import android.content.Intent;
import android.speech.ModelDownloadListener;
import android.speech.RecognitionService;
import com.google.android.apps.miphone.aiai.app.AiAiSpeechRecognitionService;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.function.Consumer;
import java.util.function.Function;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AiAiSpeechRecognitionService extends bsu {
    public static final lph a = fkx.a;
    public Optional b;
    public eqg c;

    @Override // android.app.Service
    protected final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        eqg eqgVar = this.c;
        eqgVar.a("AiAiSpeechRecognitionService", "dump");
        eqgVar.h(new bsi(this, printWriter, 0));
    }

    public final int getMaxConcurrentSessionsCount() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService", "getMaxConcurrentSessionsCount", 68, "AiAiSpeechRecognitionService.java")).s("AiAiSpeechRecognitionService#getMaxConcurrentSessionsCount");
        return ((Integer) this.b.map(new Function() { // from class: bsk
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((gim) obj).a());
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(1)).intValue();
    }

    @Override // android.speech.RecognitionService
    protected final void onCancel(RecognitionService.Callback callback) {
        eqg eqgVar = this.c;
        eqgVar.a("AiAiSpeechRecognitionService", "onCancel");
        eqgVar.h(new bsi(this, callback, 3));
    }

    public final void onCheckRecognitionSupport(Intent intent, AttributionSource attributionSource, RecognitionService.SupportCallback supportCallback) {
        eqg eqgVar = this.c;
        eqgVar.a("AiAiSpeechRecognitionService", "onCheckRecognitionSupport");
        eqgVar.h(new bsp(this, intent, attributionSource, supportCallback, 1));
    }

    @Override // android.speech.RecognitionService, android.app.Service
    public final void onDestroy() {
        eqg eqgVar = this.c;
        eqgVar.a("AiAiSpeechRecognitionService", "onDestroy");
        eqgVar.h(new Runnable() { // from class: bsn
            @Override // java.lang.Runnable
            public final void run() {
                ((lpe) ((lpe) AiAiSpeechRecognitionService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService", "onDestroy", 112, "AiAiSpeechRecognitionService.java")).s("AiAiSpeechRecognitionService#onDestroy");
                AiAiSpeechRecognitionService.this.b.ifPresent(new Consumer() { // from class: bsl
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((gim) obj).e();
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
        });
    }

    @Override // android.speech.RecognitionService
    protected final void onStartListening(Intent intent, RecognitionService.Callback callback) {
        eqg eqgVar = this.c;
        eqgVar.a("AiAiSpeechRecognitionService", "onStartListening");
        eqgVar.h(new bso(this, intent, callback, 0));
    }

    @Override // android.speech.RecognitionService
    protected final void onStopListening(RecognitionService.Callback callback) {
        eqg eqgVar = this.c;
        eqgVar.a("AiAiSpeechRecognitionService", "onStopListening");
        eqgVar.h(new bsi(this, callback, 2));
    }

    public final void onTriggerModelDownload(Intent intent) {
        eqg eqgVar = this.c;
        eqgVar.a("AiAiSpeechRecognitionService", "onTriggerModelDownload");
        eqgVar.h(new bsi(this, intent, 1));
    }

    public final void onCheckRecognitionSupport(Intent intent, RecognitionService.SupportCallback supportCallback) {
        eqg eqgVar = this.c;
        eqgVar.a("AiAiSpeechRecognitionService", "onCheckRecognitionSupport");
        eqgVar.h(new bso(this, intent, supportCallback, 1));
    }

    public final void onTriggerModelDownload(Intent intent, AttributionSource attributionSource, ModelDownloadListener modelDownloadListener) {
        eqg eqgVar = this.c;
        eqgVar.a("AiAiSpeechRecognitionService", "onTriggerModelDownload");
        eqgVar.h(new bsp(this, intent, attributionSource, modelDownloadListener, 0));
    }
}
