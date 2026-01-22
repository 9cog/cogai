package defpackage;

import com.google.android.libraries.assistant.soda.Soda;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: eab  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class eab implements Runnable {
    public final /* synthetic */ eae a;
    private final /* synthetic */ int b;

    public /* synthetic */ eab(eae eaeVar, int i) {
        this.b = i;
        this.a = eaeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ((lpe) ((lpe) eae.a.f()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl", "close", 271, "AsrSessionImpl.java")).s("close(): Cleaning up ASR resources");
            eae eaeVar = this.a;
            Soda soda = eaeVar.l;
            if (soda != null && soda.q()) {
                soda.n();
            }
            eaeVar.e.b = true;
            eaeVar.c();
            eaeVar.m = true;
            eaeVar.g.set(false);
            return;
        }
        eae eaeVar2 = this.a;
        if (eaeVar2.k.isEmpty()) {
            eaeVar2.k = Optional.of(new pac(eaeVar2));
        }
        if (!eaeVar2.n) {
            ((lpe) ((lpe) eae.a.f()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl", "loadSpeechLibrary", 128, "AsrSessionImpl.java")).G("loadSpeechLibrary(): Loading %s for %s session", eaeVar2.f, eaeVar2.c.d);
            System.loadLibrary(eaeVar2.f);
            ((lpe) ((lpe) eae.a.f()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl", "loadSpeechLibrary", 132, "AsrSessionImpl.java")).s("loadSpeechLibrary(): Finished loading");
            eaeVar2.n = true;
        }
        if (eaeVar2.c.g.isEmpty()) {
            eaeVar2.b(Optional.empty());
        } else {
            mgb.Q((man) eaeVar2.c.g.get(), new ead(eaeVar2, 1), eaeVar2.d);
        }
    }
}
