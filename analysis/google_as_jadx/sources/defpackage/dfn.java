package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dfn  reason: default package */
/* loaded from: classes.dex */
final class dfn implements clw {
    final /* synthetic */ dfr a;

    public dfn(dfr dfrVar) {
        this.a = dfrVar;
    }

    @Override // defpackage.clw
    public final void d(Locale locale) {
        this.a.q.set(locale);
        ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$3", "onDestinationLanguageChanged", 478, "CallSessionImpl.java")).s("onDestinationLanguageChanged(): updated destination language.");
    }

    @Override // defpackage.clw
    public final void f() {
        this.a.r.set(true);
        ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$3", "onTranslateActivated", 484, "CallSessionImpl.java")).s("onTranslateActivated(): translate was enabled.");
    }

    @Override // defpackage.clw
    public final void g() {
        this.a.r.set(false);
        ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$3", "onTranslateDeactivated", 490, "CallSessionImpl.java")).s("onTranslateDeactivated(): translate was disabled.");
    }

    @Override // defpackage.clw
    public final void j(Locale locale) {
        dfr dfrVar = this.a;
        if (dfrVar.h && !((Locale) dfrVar.p.get()).equals(locale)) {
            this.a.p.set(locale);
            ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$3", "onUserSelectedAudioLanguageChanged", 454, "CallSessionImpl.java")).s("onUserSelectedAudioLanguageChanged(): active language changed.");
        }
    }

    @Override // defpackage.clw
    public final void k(Optional optional, dzi dziVar) {
        if (!optional.isEmpty() && !((Locale) this.a.p.get()).equals(optional.get())) {
            ((lpe) ((lpe) dfr.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$3", "onDetectedAudioLanguageChanged", 466, "CallSessionImpl.java")).G("CallSessionImpl::onDetectedAudioLanguageChanged(): Detected: %s, switch %s", optional, dziVar);
            if (dziVar == dzi.SWITCH_SUCCEEDED || dziVar == dzi.NO_SWITCH_ALREADY_DETECTED) {
                this.a.p.set((Locale) optional.get());
            }
        }
    }

    @Override // defpackage.clw
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void i() {
    }

    @Override // defpackage.clo
    public final /* synthetic */ void aY(lgy lgyVar) {
    }

    @Override // defpackage.clo
    public final /* synthetic */ void c(boolean z) {
    }
}
