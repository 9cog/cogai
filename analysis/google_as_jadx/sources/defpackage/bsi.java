package defpackage;

import android.content.Intent;
import android.os.Process;
import android.speech.RecognitionService;
import com.google.android.apps.miphone.aiai.app.AiAiSpeechRecognitionService;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.PrintWriter;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: bsi  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bsi implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ bsi(AiAiSpeechRecognitionService aiAiSpeechRecognitionService, PrintWriter printWriter, int i) {
        this.c = i;
        this.a = aiAiSpeechRecognitionService;
        this.b = printWriter;
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, gim] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ((lpe) ((lpe) AiAiSpeechRecognitionService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService", "onCancel", 101, "AiAiSpeechRecognitionService.java")).s("AiAiSpeechRecognitionService#onCancel");
                    Optional optional = ((AiAiSpeechRecognitionService) this.b).b;
                    final Object obj = this.a;
                    optional.ifPresent(new Consumer() { // from class: bsh
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj2) {
                            int i2 = r2;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    lph lphVar = AiAiSpeechRecognitionService.a;
                                    ((gim) obj2).g((RecognitionService.Callback) obj);
                                    return;
                                }
                                lph lphVar2 = AiAiSpeechRecognitionService.a;
                                ((gim) obj2).c((RecognitionService.Callback) obj);
                                return;
                            }
                            lph lphVar3 = AiAiSpeechRecognitionService.a;
                            ((gim) obj2).h((Intent) obj, -1, Optional.empty());
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            int i2 = r2;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    return Consumer$CC.$default$andThen(this, consumer);
                                }
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    return;
                }
                ((lpe) ((lpe) AiAiSpeechRecognitionService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService", "onStopListening", 90, "AiAiSpeechRecognitionService.java")).s("AiAiSpeechRecognitionService#onStopListening");
                Optional optional2 = ((AiAiSpeechRecognitionService) this.b).b;
                final Object obj2 = this.a;
                optional2.ifPresent(new Consumer() { // from class: bsh
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj22) {
                        int i2 = r2;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                lph lphVar = AiAiSpeechRecognitionService.a;
                                ((gim) obj22).g((RecognitionService.Callback) obj2);
                                return;
                            }
                            lph lphVar2 = AiAiSpeechRecognitionService.a;
                            ((gim) obj22).c((RecognitionService.Callback) obj2);
                            return;
                        }
                        lph lphVar3 = AiAiSpeechRecognitionService.a;
                        ((gim) obj22).h((Intent) obj2, -1, Optional.empty());
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        int i2 = r2;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                return;
            }
            ((lpe) ((lpe) AiAiSpeechRecognitionService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService", "onTriggerModelDownload", 162, "AiAiSpeechRecognitionService.java")).s("AiAiSpeechRecognitionService#onTriggerModelDownload");
            Optional optional3 = ((AiAiSpeechRecognitionService) this.b).b;
            final Object obj3 = this.a;
            optional3.ifPresent(new Consumer() { // from class: bsh
                @Override // java.util.function.Consumer
                public final void accept(Object obj22) {
                    int i2 = r2;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            lph lphVar = AiAiSpeechRecognitionService.a;
                            ((gim) obj22).g((RecognitionService.Callback) obj3);
                            return;
                        }
                        lph lphVar2 = AiAiSpeechRecognitionService.a;
                        ((gim) obj22).c((RecognitionService.Callback) obj3);
                        return;
                    }
                    lph lphVar3 = AiAiSpeechRecognitionService.a;
                    ((gim) obj22).h((Intent) obj3, -1, Optional.empty());
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    int i2 = r2;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return;
        }
        String valueOf = String.valueOf(AiAiSpeechRecognitionService.class.getSimpleName());
        PrintWriter printWriter = (PrintWriter) this.b;
        printWriter.println("Service: ".concat(valueOf));
        printWriter.println("User: ".concat(String.valueOf(String.valueOf(Process.myUserHandle()))));
        ((AiAiSpeechRecognitionService) this.a).b.get().b(printWriter);
    }

    public /* synthetic */ bsi(AiAiSpeechRecognitionService aiAiSpeechRecognitionService, Object obj, int i) {
        this.c = i;
        this.b = aiAiSpeechRecognitionService;
        this.a = obj;
    }
}
