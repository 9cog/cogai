package defpackage;

import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: eau  reason: default package */
/* loaded from: classes.dex */
final class eau implements maa {
    final /* synthetic */ eaw a;

    public eau(eaw eawVar) {
        this.a = eawVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (!(th instanceof CancellationException)) {
            ((lpe) ((lpe) ((lpe) eaw.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl$1", "onFailure", ']', "MicrophoneAudioTeeImpl.java")).s("onFailure(): Unexpected error running tee loop");
            this.a.c();
        }
    }

    @Override // defpackage.maa
    public final void b(Object obj) {
        this.a.c();
    }
}
