package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: dnh  reason: default package */
/* loaded from: classes.dex */
final class dnh implements maa {
    final /* synthetic */ Runnable a;
    final /* synthetic */ Locale b;

    public dnh(Runnable runnable, Locale locale) {
        this.a = runnable;
        this.b = locale;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) dnn.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$2", "onFailure", 1172, "MultilangCaptionsBoxLayoutHelper.java")).v("Error checking if locale %s needs download", this.b);
        this.a.run();
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r1 = (Void) obj;
        this.a.run();
    }
}
