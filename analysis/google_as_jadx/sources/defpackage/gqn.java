package defpackage;

import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: gqn  reason: default package */
/* loaded from: classes.dex */
final class gqn implements maa {
    final /* synthetic */ gqh a;
    final /* synthetic */ gqp b;

    public gqn(gqp gqpVar, gqh gqhVar) {
        this.a = gqhVar;
        this.b = gqpVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) gqp.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl$1", "onFailure", 205, "TcLibModelManagerImpl.java")).s("[TcLibModelManagerImpl]: loadExistingOrDownloadNewModel: Model was not found on device, proceeding to download.");
        this.b.b(this.a, true);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        String str = (String) obj;
        ((lpe) gqp.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl$1", "onSuccess", 184, "TcLibModelManagerImpl.java")).v("[TcLibModelManagerImpl]: loadExistingOrDownloadNewModel: Model was found on device, loading model from: %s.", str);
        AtomicReference f = gqg.f(this.a, this.b.b);
        gqp gqpVar = this.b;
        gqpVar.e(str, f, gqpVar.e.b(this.a), true);
    }
}
