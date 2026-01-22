package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cdf  reason: default package */
/* loaded from: classes.dex */
public final class cdf implements efv {
    final /* synthetic */ cdi a;

    public cdf(cdi cdiVar) {
        this.a = cdiVar;
    }

    private final void c() {
        if (this.a.i()) {
            this.a.f();
        } else {
            this.a.h();
        }
    }

    @Override // defpackage.efv
    public final void a(efu efuVar) {
        ((lpe) ((lpe) cdi.a.c()).j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl$2", "onLocaleChanged", 204, "ActivationManagerImpl.java")).v("onLocaleChanged(), newLocale: %s", efuVar);
        c();
    }

    @Override // defpackage.efv
    public final void b() {
        ((lpe) ((lpe) cdi.a.c()).j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl$2", "onSecondaryLocalesChanged", 210, "ActivationManagerImpl.java")).s("onSecondaryLocalesChanged()");
        c();
    }
}
