package defpackage;

import android.content.AttributionSource;
import android.content.Context;
import android.content.Intent;
import android.speech.RecognitionService;
import com.google.android.apps.miphone.aiai.app.AiAiSpeechRecognitionService;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: bsj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bsj implements Consumer {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ bsj(Intent intent, AttributionSource attributionSource, Object obj, int i) {
        this.d = i;
        this.a = intent;
        this.b = attributionSource;
        this.c = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                Object obj2 = this.a;
                ((gim) obj).f((Context) this.c, (Intent) this.b, (RecognitionService.Callback) obj2);
                return;
            }
            Object obj3 = this.c;
            lph lphVar = AiAiSpeechRecognitionService.a;
            int uid = ((AttributionSource) this.b).getUid();
            ((gim) obj).h((Intent) this.a, uid, Optional.of(obj3));
            return;
        }
        lph lphVar2 = AiAiSpeechRecognitionService.a;
        ((gim) obj).d((Intent) this.a, ((AttributionSource) this.b).getUid(), (RecognitionService.SupportCallback) this.c);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public /* synthetic */ bsj(AiAiSpeechRecognitionService aiAiSpeechRecognitionService, Intent intent, RecognitionService.Callback callback, int i) {
        this.d = i;
        this.c = aiAiSpeechRecognitionService;
        this.b = intent;
        this.a = callback;
    }
}
