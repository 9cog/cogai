package defpackage;
/* compiled from: PG */
/* renamed from: cdd  reason: default package */
/* loaded from: classes.dex */
final class cdd implements maa {
    final /* synthetic */ boolean a;
    final /* synthetic */ cde b;

    public cdd(cde cdeVar, boolean z) {
        this.a = z;
        this.b = cdeVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cdi.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl$1$1", "onFailure", (char) 138, "ActivationManagerImpl.java")).s("onEnabledChanged(): resource manager init failed");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        if (((Boolean) obj).booleanValue() && this.a && this.b.a.d.F() && !this.b.a.b.isSystemAudioCaptioningEnabled()) {
            dor.a(new cda(this.b.a, 0));
        }
    }
}
