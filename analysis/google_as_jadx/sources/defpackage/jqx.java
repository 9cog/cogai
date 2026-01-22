package defpackage;

import android.speech.RecognitionService;
import android.speech.RecognitionSupport;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jqx  reason: default package */
/* loaded from: classes.dex */
public final class jqx implements maa {
    private static final lob b = lob.m("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl$RecognitionSupportCallback");
    public final String a;
    private final Optional c;
    private final RecognitionService.SupportCallback d;

    public jqx(String str, RecognitionService.SupportCallback supportCallback, Optional optional) {
        this.d = supportCallback;
        this.c = optional;
        this.a = str;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lnz) ((lnz) ((lnz) b.g().h(lpi.a, "RecogSupportCallback")).i(th)).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl$RecognitionSupportCallback", "onFailure", 438, "ModelManagerImpl.java")).s("Recognition support fetch failed. Returning error.");
        this.c.ifPresent(new Consumer() { // from class: jqv
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((jpp) obj).a(jqx.this.a, myf.ERRORTYPE_PACK_READ);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        this.d.onError(14);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        nzn nznVar = (nzn) obj;
        this.c.ifPresent(new jqw(this, nznVar, 0));
        this.d.onSupportResult(new RecognitionSupport.Builder().setSupportedOnDeviceLanguages(jqy.a((lhz) nznVar.a)).setPendingOnDeviceLanguages(jqy.a((lhz) nznVar.c)).setInstalledOnDeviceLanguages(jqy.a((lhz) nznVar.b)).build());
    }
}
