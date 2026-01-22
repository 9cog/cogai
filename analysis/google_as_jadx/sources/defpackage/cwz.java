package defpackage;

import j$.util.Objects;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cwz  reason: default package */
/* loaded from: classes.dex */
final class cwz implements clw {
    final /* synthetic */ cxb a;

    public cwz(cxb cxbVar) {
        this.a = cxbVar;
    }

    @Override // defpackage.clo
    public final void aY(lgy lgyVar) {
        cuf cufVar = this.a.n;
        if (cufVar != null) {
            lhz a = clu.a(lgyVar);
            cwe cweVar = (cwe) cufVar;
            cweVar.k.set(a);
            cweVar.g.execute(new Runnable() { // from class: cvy
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
            ((lpe) ((lpe) cxb.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl$OnRemoteLanguageManagerChangeListener", "onLanguageStatesChanged", 948, "CaptionsSessionImpl.java")).s("onLanguageStatesChanged(): Update available languages in CaptionsEventFuser.");
            cxb cxbVar = this.a;
            if (cxbVar.K() && !cxbVar.B()) {
                cxb cxbVar2 = this.a;
                Optional flatMap = cxbVar2.j.flatMap(new cwo(7));
                if (flatMap.isPresent() && lgyVar.get(flatMap.get()) == cll.DOWNLOADED) {
                    Objects.requireNonNull(cufVar);
                    flatMap.ifPresent(new cwu(cufVar, 2));
                } else if (this.a.p != 0 && a.size() != this.a.p) {
                    cweVar.i((Locale) cweVar.i.get());
                }
                this.a.p = a.size();
            }
        }
    }

    @Override // defpackage.clw
    public final void d(Locale locale) {
        cxb.L(this.a.c);
    }

    @Override // defpackage.clw
    public final void f() {
        cxb.L(this.a.c);
    }

    @Override // defpackage.clw
    public final void g() {
        cxb.L(this.a.c);
    }

    @Override // defpackage.clw
    public final void j(Locale locale) {
        cuf cufVar;
        if (this.a.c.T() && (cufVar = this.a.n) != null) {
            cufVar.i(locale);
            ((lpe) ((lpe) cxb.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl$OnRemoteLanguageManagerChangeListener", "onUserSelectedAudioLanguageChanged", 934, "CaptionsSessionImpl.java")).s("onUserSelectedAudioLanguageChanged(): Update locale in CaptionsEventFuser.");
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

    @Override // defpackage.clw
    public final /* synthetic */ void k(Optional optional, dzi dziVar) {
    }
}
