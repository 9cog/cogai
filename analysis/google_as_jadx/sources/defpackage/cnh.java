package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cnh  reason: default package */
/* loaded from: classes.dex */
final class cnh implements maa {
    final /* synthetic */ Optional a;
    final /* synthetic */ dzi b;
    final /* synthetic */ cnq c;

    public cnh(cnq cnqVar, Optional optional, dzi dziVar) {
        this.a = optional;
        this.b = dziVar;
        this.c = cnqVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cnq.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$1", "onFailure", (char) 270, "RemoteLanguageManagerImpl.java")).s("setDetectedActiveLanguageAndUpdateListeners(): Failed to initialize remote language manager.");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        boolean z;
        cky ckyVar = (cky) obj;
        if (this.c.q.get()) {
            ((lpe) ((lpe) cnq.a.h()).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$1", "onSuccess", 183, "RemoteLanguageManagerImpl.java")).s("setDetectedActiveLanguageAndUpdateListeners(): language detected after setting user override.");
            return;
        }
        Optional optional = (Optional) this.c.k.get();
        if (this.a.isEmpty()) {
            optional.ifPresent(new cnb(this, 2));
        } else if (!((lgy) this.c.h.get()).containsKey(this.a.get())) {
            ((lpe) ((lpe) cnq.a.h()).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$1", "onSuccess", 203, "RemoteLanguageManagerImpl.java")).s("setDetectedActiveLanguageAndUpdateListeners(): detected language is not supported.");
            ((lpe) cnq.a.l().j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$1", "onSuccess", 206, "RemoteLanguageManagerImpl.java")).v("setDetectedActiveLanguageAndUpdateListeners(): %s", ((Locale) this.a.get()).getDisplayName());
        } else {
            this.c.c.am();
            cnq cnqVar = this.c;
            dzi dziVar = this.b;
            Locale locale = (Locale) this.a.get();
            Optional optional2 = (Optional) this.c.j.get();
            if (dziVar == dzi.SWITCH_SKIPPED_NO_LP || dziVar == dzi.NO_SWITCH_UNREFINED) {
                cll cllVar = (cll) ((lgy) cnqVar.h.get()).get(locale);
                if (cllVar == null) {
                    ((lpe) cnq.a.l().j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl", "getRefinedAsrSwitchResult", 840, "RemoteLanguageManagerImpl.java")).s("refineSwitchSkippedNoLpResult(): asr switch result could not be refined.");
                    dziVar = dzi.NO_SWITCH_UNREFINED;
                } else {
                    if (!cnq.w(locale, optional2) && !cnq.w(locale, optional)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (dziVar == dzi.SWITCH_SKIPPED_NO_LP) {
                        int ordinal = cllVar.ordinal();
                        if (ordinal != 0 && ordinal != 1) {
                            if (ordinal != 2) {
                                if (ordinal != 3 || !z) {
                                    ((lpe) cnq.a.l().j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl", "refineSwitchSkippedNoLpResult", 879, "RemoteLanguageManagerImpl.java")).s("refineSwitchSkippedNoLpResult(): asr switch result could not be refined.");
                                    dziVar = dzi.NO_SWITCH_UNREFINED;
                                }
                                dziVar = dzi.NO_SWITCH_ALREADY_DETECTED;
                            } else {
                                dziVar = dzi.NO_SWITCH_DOWNLOADING;
                            }
                        } else if (cnqVar.r.get()) {
                            dziVar = dzi.NO_SWITCH_UNREFINED;
                        } else {
                            dziVar = dzi.NO_SWITCH_NOT_DOWNLOADED;
                        }
                    } else {
                        if (cllVar != cll.DOWNLOADED || !z) {
                            ((lpe) cnq.a.l().j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl", "refinedNoSwitchUnrefineResult", 890, "RemoteLanguageManagerImpl.java")).s("refinedNoSwitchUnrefineResult(): asr switch result could not be refined.");
                            dziVar = dzi.NO_SWITCH_UNREFINED;
                        }
                        dziVar = dzi.NO_SWITCH_ALREADY_DETECTED;
                    }
                }
            }
            if (dziVar == dzi.NO_SWITCH_UNREFINED) {
                ((lpe) cnq.a.l().j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$1", "onSuccess", 237, "RemoteLanguageManagerImpl.java")).s("setDetectedActiveLanguageAndUpdateListeners(): NO_SWITCH result could not be refined");
                return;
            }
            if (dziVar == dzi.SWITCH_SUCCEEDED) {
                this.c.s++;
            }
            if (this.c.v((Locale) this.a.get(), dziVar)) {
                this.c.e.isPresent();
                ((lpe) ((lpe) cnq.a.f()).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$1", "onSuccess", 260, "RemoteLanguageManagerImpl.java")).G("setDetectedActiveLanguageAndUpdateListeners(): update listener with detected language: %s and AsrResult: %s", this.a.get(), dziVar);
                this.c.y(this.a, dziVar);
            }
        }
    }
}
