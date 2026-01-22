package defpackage;

import j$.util.Objects;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cvq  reason: default package */
/* loaded from: classes.dex */
final class cvq implements clw {
    final /* synthetic */ cvs a;

    public cvq(cvs cvsVar) {
        this.a = cvsVar;
    }

    @Override // defpackage.clo
    public final void aY(lgy lgyVar) {
        cuf cufVar = this.a.q;
        if (cufVar != null) {
            lhz a = clu.a(lgyVar);
            cux cuxVar = (cux) cufVar;
            cuxVar.l.set(a);
            cuxVar.h.execute(new Runnable() { // from class: cuo
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
            ((lpe) ((lpe) cvs.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl$OnRemoteLanguageManagerChangeListener", "onLanguageStatesChanged", 1165, "CaptionsSessionImpl.java")).s("onLanguageStatesChanged(): Update available languages in CaptionsEventFuser.");
            cvs cvsVar = this.a;
            if (cvsVar.P() && !cvsVar.B()) {
                cvs cvsVar2 = this.a;
                Optional flatMap = cvsVar2.j.flatMap(new cvh(7));
                if (flatMap.isPresent() && lgyVar.get(flatMap.get()) == cll.DOWNLOADED) {
                    Objects.requireNonNull(cufVar);
                    flatMap.ifPresent(new cvk(cufVar, 2));
                } else if (this.a.u != 0 && a.size() != this.a.u) {
                    cuxVar.i((Locale) cuxVar.j.get());
                }
                this.a.u = a.size();
            }
        }
    }

    @Override // defpackage.clw
    public final void d(Locale locale) {
        cvs.Q(this.a.c);
    }

    @Override // defpackage.clw
    public final void f() {
        cvs.Q(this.a.c);
    }

    @Override // defpackage.clw
    public final void g() {
        cvs.Q(this.a.c);
    }

    @Override // defpackage.clw
    public final void j(Locale locale) {
        cuf cufVar;
        if (this.a.c.T() && (cufVar = this.a.q) != null) {
            cufVar.i(locale);
            ((lpe) ((lpe) cvs.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl$OnRemoteLanguageManagerChangeListener", "onUserSelectedAudioLanguageChanged", 1151, "CaptionsSessionImpl.java")).s("onUserSelectedAudioLanguageChanged(): Update locale in CaptionsEventFuser.");
        }
    }

    @Override // defpackage.clw
    public final void k(Optional optional, dzi dziVar) {
        if (this.a.O() && optional.isPresent() && dziVar == dzi.SWITCH_SUCCEEDED) {
            Locale locale = (Locale) optional.get();
            cvs cvsVar = this.a;
            cvsVar.s = locale;
            cvsVar.N(locale.equals(Locale.US));
        }
    }

    @Override // defpackage.clw
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void i() {
    }

    @Override // defpackage.clo
    public final /* synthetic */ void c(boolean z) {
    }
}
