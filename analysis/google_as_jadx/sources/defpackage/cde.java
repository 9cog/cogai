package defpackage;

import android.view.accessibility.CaptioningManager;
/* compiled from: PG */
/* renamed from: cde  reason: default package */
/* loaded from: classes.dex */
final class cde extends CaptioningManager.CaptioningChangeListener {
    final /* synthetic */ cdi a;

    public cde(cdi cdiVar) {
        this.a = cdiVar;
    }

    @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
    public final void onEnabledChanged(boolean z) {
        if (z) {
            this.a.f();
        } else {
            this.a.h();
        }
        mgb.Q(this.a.d(), new cdd(this, z), lzj.a);
    }

    public final void onSystemAudioCaptioningChanged(boolean z) {
        if (!z) {
            this.a.g();
            this.a.f();
            return;
        }
        cdi cdiVar = this.a;
        if (cdiVar.b.isSystemAudioCaptioningEnabled() && cdiVar.h.getAndSet(false)) {
            ((lpe) ((lpe) cdi.a.c()).j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl", "unregisterLocaleChangeListenerIfNeeded", 194, "ActivationManagerImpl.java")).s("unregisterLocaleChangeListenerIfNeeded()");
            hgz.at(cdiVar.j);
            cdiVar.f.d(cdiVar.j);
        }
        this.a.h();
        dor.a(new cda(this.a, 1));
    }
}
