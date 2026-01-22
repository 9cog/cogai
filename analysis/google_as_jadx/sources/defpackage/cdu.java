package defpackage;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: PG */
/* renamed from: cdu  reason: default package */
/* loaded from: classes.dex */
public final class cdu implements cdq {
    private static final lph a = flc.a;
    private final mar b;
    private final Context c;
    private volatile cdz d;

    public cdu(Context context, mar marVar) {
        this.c = context;
        this.b = marVar;
    }

    @Override // defpackage.cdq
    public final cdr a(InputStream inputStream, cdp cdpVar, crk crkVar) {
        if (this.d != null && !this.d.i.get()) {
            throw new cdn();
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/EmotionRecognitionRunnerImpl", "startEmotionRecognizer", 49, "EmotionRecognitionRunnerImpl.java")).s("EmotionRecognitionRunnerImpl(): startEmotionRecognizer");
        this.d = new cdz(this.c, inputStream, cdpVar, crkVar, this.b);
        final cdz cdzVar = this.d;
        cdzVar.h = cdzVar.g.b(new lab() { // from class: cdw
            @Override // defpackage.lab
            public final Object a() {
                cdz cdzVar2 = cdz.this;
                return lys.h(lxz.h(cdzVar2.e.b(), IOException.class, new lzc() { // from class: cdx
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        lph lphVar = cdz.a;
                        return mgb.H(new cdn("Failed to initialize Emotion Recognition session", (IOException) obj, 2));
                    }
                }, cdzVar2.f), new cdv(cdzVar2, 2), cdzVar2.f);
            }
        });
        mgb.Q(lys.h(maf.q(cdzVar.h), new cdv(cdzVar, 0), cdzVar.f), new cdy(cdzVar), cdzVar.f);
        return this.d;
    }
}
