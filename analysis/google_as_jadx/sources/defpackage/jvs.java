package defpackage;

import android.os.Bundle;
import android.speech.RecognitionService;
/* compiled from: PG */
/* renamed from: jvs  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jvs implements jvu {
    public final /* synthetic */ RecognitionService.Callback a;
    public final /* synthetic */ Bundle b;
    private final /* synthetic */ int c;

    public /* synthetic */ jvs(RecognitionService.Callback callback, Bundle bundle, int i) {
        this.c = i;
        this.a = callback;
        this.b = bundle;
    }

    @Override // defpackage.jvu
    public final void a() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                this.a.results(this.b);
                                return;
                            }
                            this.a.segmentResults(this.b);
                            return;
                        }
                        this.a.partialResults(this.b);
                        return;
                    }
                    this.a.partialResults(this.b);
                    return;
                }
                this.a.readyForSpeech(this.b);
                return;
            }
            this.a.languageDetection(this.b);
            return;
        }
        this.a.partialResults(this.b);
    }
}
