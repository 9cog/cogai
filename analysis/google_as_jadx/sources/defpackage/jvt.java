package defpackage;

import android.os.Bundle;
import android.speech.RecognitionService;
/* compiled from: PG */
/* renamed from: jvt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jvt implements jvu {
    public final /* synthetic */ RecognitionService.Callback a;
    private final /* synthetic */ int b;

    public /* synthetic */ jvt(RecognitionService.Callback callback, int i) {
        this.b = i;
        this.a = callback;
    }

    @Override // defpackage.jvu
    public final void a() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                RecognitionService.Callback callback = this.a;
                if (i != 2) {
                    callback.endOfSpeech();
                    return;
                } else {
                    callback.beginningOfSpeech();
                    return;
                }
            }
            this.a.results(Bundle.EMPTY);
            return;
        }
        this.a.endOfSegmentedSession();
    }
}
