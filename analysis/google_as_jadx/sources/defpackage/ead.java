package defpackage;

import j$.util.Optional;
import java.io.InterruptedIOException;
import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: ead  reason: default package */
/* loaded from: classes.dex */
final class ead implements maa {
    final /* synthetic */ eae a;
    private final /* synthetic */ int b;

    public ead(eae eaeVar, int i) {
        this.b = i;
        this.a = eaeVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (this.b != 0) {
            ((lpe) ((lpe) eae.a.l().i(th)).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$1", "onFailure", 152, "AsrSessionImpl.java")).s("Couldn't get recognitionContext");
            this.a.b(Optional.empty());
            return;
        }
        if (th instanceof CancellationException) {
            ((lpe) ((lpe) eae.a.d()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$3", "onFailure", 230, "AsrSessionImpl.java")).s("runModel(): Runner cancelled");
        } else if (!(th instanceof InterruptedIOException)) {
            ((lpe) ((lpe) ((lpe) eae.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$3", "onFailure", (char) 234, "AsrSessionImpl.java")).s("runModel(): Error when pushing audio to Soda speech recognizer");
        } else {
            ((lpe) ((lpe) eae.a.d()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$3", "onFailure", 232, "AsrSessionImpl.java")).s("runModel(): Audio stopped");
        }
        this.a.c();
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        if (this.b != 0) {
            this.a.b(Optional.of((nbo) obj));
            return;
        }
        Void r4 = (Void) obj;
        ((lpe) ((lpe) eae.a.f()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$3", "onSuccess", 224, "AsrSessionImpl.java")).s("runModel(): Future completed");
    }
}
