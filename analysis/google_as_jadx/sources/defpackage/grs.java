package defpackage;
/* compiled from: PG */
/* renamed from: grs  reason: default package */
/* loaded from: classes.dex */
final class grs implements maa {
    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) grt.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/translate/logging/impl/FALoggerImpl$1", "onFailure", (char) 314, "FALoggerImpl.java")).s("Logging to Simple Storage failed.");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Boolean bool = (Boolean) obj;
        ((lpe) grt.a.l().j("com/google/android/apps/miphone/aiai/translate/logging/impl/FALoggerImpl$1", "onSuccess", 299, "FALoggerImpl.java")).v("      Logging to Simple Storage succeeded. Data written: %b.", bool);
        if (bool.booleanValue()) {
            nzn.L(heq.LIVE_TRANSLATE);
        }
    }
}
