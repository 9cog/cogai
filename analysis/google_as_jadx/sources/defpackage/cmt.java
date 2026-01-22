package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cmt  reason: default package */
/* loaded from: classes.dex */
final class cmt implements maa {
    final /* synthetic */ Locale a;
    final /* synthetic */ cre b;
    final /* synthetic */ Optional c;
    final /* synthetic */ cmw d;

    public cmt(cmw cmwVar, Locale locale, cre creVar, Optional optional) {
        this.a = locale;
        this.b = creVar;
        this.c = optional;
        this.d = cmwVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        oto otoVar = new oto(null, null);
        otoVar.o(Optional.of(this.a.toLanguageTag()));
        otoVar.n(Optional.of(Long.valueOf(this.d.d.c(this.a))));
        cnw.d(th, otoVar);
        this.d.e.k(otoVar.l());
        if (th instanceof cri) {
            crg crgVar = ((cri) th).a;
            if (crg.CANCELLED_TASK.equals(crgVar)) {
                ((lpe) ((lpe) cmw.a.f()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl$1", "onFailure", 367, "PersistentLanguageManagerImpl.java")).s("triggerLanguageResourcesDownload(): download was cancelled.");
                this.c.ifPresent(new cme(5));
                return;
            } else if (crg.NOT_EXECUTED.equals(crgVar)) {
                ((lpe) ((lpe) cmw.a.f()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl$1", "onFailure", 375, "PersistentLanguageManagerImpl.java")).s("triggerLanguageResourcesDownload(): download was not triggered.");
                this.c.ifPresent(new cms(this, this.a, 0));
                return;
            }
        }
        this.d.r(this.a, cll.AVAILABLE_FOR_DOWNLOAD);
        ((lpe) ((lpe) ((lpe) cmw.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl$1", "onFailure", 388, "PersistentLanguageManagerImpl.java")).v("downloadLanguageResources(): failed to download resources for %s", this.a);
        this.c.ifPresent(new cme(6));
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        crh crhVar;
        Void r4 = (Void) obj;
        if (this.d.n.get(this.a) != cll.DOWNLOADING) {
            return;
        }
        this.d.r(this.a, cll.DOWNLOADED);
        cmw cmwVar = this.d;
        oto otoVar = new oto(null, null);
        otoVar.o(Optional.of(this.a.toLanguageTag()));
        cmw cmwVar2 = this.d;
        otoVar.n(Optional.of(Long.valueOf(cmwVar2.d.c(this.a))));
        if (this.d.f.aj()) {
            crhVar = crh.SUPERPACKS_AND_AIAI_RECOGNITION_SERVICE;
        } else {
            crhVar = crh.SUPERPACKS;
        }
        cnt cntVar = cmwVar.e;
        otoVar.p(Optional.of(crhVar));
        otoVar.m(Optional.of(this.b));
        cntVar.j(otoVar.l());
        this.c.ifPresent(new cme(7));
    }
}
