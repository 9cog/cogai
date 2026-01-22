package defpackage;

import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: dcn  reason: default package */
/* loaded from: classes.dex */
final class dcn implements maa {
    final /* synthetic */ dcp a;

    public dcn(dcp dcpVar) {
        this.a = dcpVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (!(th instanceof CancellationException)) {
            ((lpe) ((lpe) ((lpe) dcp.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl$1", "onFailure", 'l', "PlaybackAudioTeeImpl.java")).s("onFailure(): Unexpected error running tee loop");
            this.a.b();
        }
    }

    @Override // defpackage.maa
    public final void b(Object obj) {
        this.a.b();
    }
}
