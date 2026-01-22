package defpackage;

import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: dfz  reason: default package */
/* loaded from: classes.dex */
final class dfz implements maa {
    final /* synthetic */ dgb a;

    public dfz(dgb dgbVar) {
        this.a = dgbVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (!(th instanceof CancellationException)) {
            ((lpe) ((lpe) ((lpe) dgb.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl$1", "onFailure", 'B', "VoiceCallAudioTeeImpl.java")).s("onFailure(): Unexpected error running tee loop");
            this.a.b();
        }
    }

    @Override // defpackage.maa
    public final void b(Object obj) {
        ((lpe) ((lpe) dgb.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl$1", "onSuccess", 59, "VoiceCallAudioTeeImpl.java")).s("Finished processing - stopping the tee.");
        this.a.b();
    }
}
