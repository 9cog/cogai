package defpackage;

import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: dcq  reason: default package */
/* loaded from: classes.dex */
final class dcq implements maa {
    final /* synthetic */ dcs a;

    public dcq(dcs dcsVar) {
        this.a = dcsVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (!(th instanceof CancellationException)) {
            ((lpe) ((lpe) ((lpe) dcs.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl$1", "onFailure", 'u', "RoutingAudioTeeImpl.java")).s("onFailure(): Unexpected error running tee loop");
            this.a.b();
        }
    }

    @Override // defpackage.maa
    public final void b(Object obj) {
        this.a.b();
    }
}
