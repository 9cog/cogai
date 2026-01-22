package defpackage;

import j$.util.Objects;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dmy  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dmy implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ dmy(dnk dnkVar, Optional optional, dzi dziVar, int i) {
        this.d = i;
        this.c = dnkVar;
        this.b = optional;
        this.a = dziVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        boolean z;
        int i = this.d;
        boolean z2 = false;
        if (i != 0) {
            if (i != 1) {
                Object obj = this.a;
                Object obj2 = this.b;
                ((lpe) dnn.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$MultilangLanguageManagerListener", "onDetectedAudioLanguageChanged", 1748, "MultilangCaptionsBoxLayoutHelper.java")).G("Detected language changed: %s (switch=%s)", obj2, obj);
                Optional optional = (Optional) obj2;
                if (optional.isEmpty()) {
                    ((lpe) ((lpe) dnn.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$MultilangLanguageManagerListener", "onDetectedAudioLanguageChanged", 1752, "MultilangCaptionsBoxLayoutHelper.java")).s("onDetectedLanguageChanged: language detection reset");
                    return;
                }
                Object obj3 = this.c;
                if (obj == dzi.NO_SWITCH_DOWNLOADING) {
                    dnk dnkVar = (dnk) obj3;
                    if (!dnkVar.b.j.b()) {
                        dnkVar.b.S((Locale) optional.get(), cre.BACKGROUND, dnkVar.a, dnm.DOWNLOADING_DETECTED_LANGUAGE_ASR_ONLY);
                        return;
                    }
                    return;
                }
                if (obj == dzi.NO_SWITCH_NOT_DOWNLOADED) {
                    z = true;
                } else {
                    z = false;
                }
                dnk dnkVar2 = (dnk) obj3;
                if (dnkVar2.b.j.a() && !z) {
                    z2 = true;
                }
                if (!((Locale) optional.get()).equals(dnkVar2.a.e) || z2) {
                    dnkVar2.e((Locale) optional.get(), z);
                    if (obj == dzi.SWITCH_SUCCEEDED || obj == dzi.NO_SWITCH_ALREADY_DETECTED || obj == dzi.DETECTION_RESET) {
                        dnkVar2.b.h.set((Locale) optional.get());
                        dnkVar2.b.U(dnkVar2.a);
                        dnkVar2.b.V(dnkVar2.a);
                    }
                    if (dnkVar2.b.j.b() && obj != dzi.SWITCH_SUCCEEDED && obj != dzi.NO_SWITCH_ALREADY_DETECTED) {
                        return;
                    }
                    if (obj != dzi.SWITCH_SUCCEEDED && obj != dzi.NO_SWITCH_ALREADY_DETECTED) {
                        if (obj == dzi.NO_SWITCH_NOT_DOWNLOADED) {
                            ((lpe) ((lpe) dnn.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$MultilangLanguageManagerListener", "onDetectedAudioLanguageChanged", 1806, "MultilangCaptionsBoxLayoutHelper.java")).v("onDetectedLanguageChanged: %s, download required detected", obj2);
                            dnn dnnVar = dnkVar2.b;
                            dnl dnlVar = dnkVar2.a;
                            dnnVar.U(dnlVar);
                            dnlVar.c.aj();
                            dnnVar.P(dnm.DETECTED_LANGUAGE_NEEDS_DOWNLOAD_ASR_ONLY, dnlVar);
                            return;
                        }
                        ((lpe) ((lpe) dnn.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$MultilangLanguageManagerListener", "onDetectedAudioLanguageChanged", 1810, "MultilangCaptionsBoxLayoutHelper.java")).G("onDetectedLanguageChanged: %s, unexpected switch state: %s", obj2, obj);
                        return;
                    }
                    ((lpe) ((lpe) dnn.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$MultilangLanguageManagerListener", "onDetectedAudioLanguageChanged", 1802, "MultilangCaptionsBoxLayoutHelper.java")).v("onDetectedLanguageChanged: %s, autoswitch detected", obj2);
                    dnn dnnVar2 = dnkVar2.b;
                    dnl dnlVar2 = dnkVar2.a;
                    int ordinal = dnnVar2.j.ordinal();
                    if (ordinal != 9 && ordinal != 10) {
                        dnnVar2.N(true);
                        return;
                    } else {
                        dnnVar2.O(dnlVar2);
                        return;
                    }
                }
                return;
            }
            final dnl dnlVar3 = (dnl) this.c;
            div divVar = dnlVar3.d;
            Objects.requireNonNull(divVar);
            final dmz dmzVar = new dmz(divVar, 0);
            final Optional optional2 = (Optional) this.b;
            if (optional2.isPresent()) {
                locale = (Locale) optional2.get();
            } else {
                locale = dnlVar3.e;
                hgz.at(locale);
            }
            final dnn dnnVar3 = (dnn) this.a;
            final Locale locale2 = locale;
            mgb.Q(lys.g(maf.q(dnnVar3.b.a()), new kza() { // from class: dna
                @Override // defpackage.kza
                public final Object a(Object obj4) {
                    Locale locale3 = locale2;
                    boolean equals = Objects.equals((cll) ((lgy) obj4).get(locale3), cll.DOWNLOADED);
                    dnn dnnVar4 = dnn.this;
                    dnl dnlVar4 = dnlVar3;
                    if (!equals) {
                        if (optional2.isEmpty() && !dnnVar4.j.b()) {
                            dmzVar.run();
                            return null;
                        }
                        cre creVar = cre.FOREGROUND;
                        dnm dnmVar = dnnVar4.j;
                        if (!dnmVar.b()) {
                            int ordinal2 = dnmVar.ordinal();
                            if (ordinal2 != 5) {
                                if (ordinal2 != 6) {
                                    if (ordinal2 != 10) {
                                        ((lpe) ((lpe) dnn.a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$MultilangLayoutState", "asDownloadState", 1862, "MultilangCaptionsBoxLayoutHelper.java")).v("asDownloadState(): Called for unexpected state %s", dnmVar);
                                    } else {
                                        dnmVar = dnm.DOWNLOADING_DETECTED_LANGUAGE_ASR_ONLY;
                                    }
                                } else {
                                    dnmVar = dnm.DOWNLOADING_ONLY_ASR_OVERFLOW;
                                }
                            } else {
                                dnmVar = dnm.DOWNLOADING_ONLY_ASR_DROPDOWN_TAP;
                            }
                        }
                        dnnVar4.S(locale3, creVar, dnlVar4, dnmVar);
                        return null;
                    }
                    dnnVar4.R(locale3, dnlVar4);
                    dnnVar4.I(dnlVar4);
                    return null;
                }
            }, dnnVar3.d), new dnh(dmzVar, locale), dnnVar3.d);
            return;
        }
        dnn dnnVar4 = (dnn) this.a;
        int ordinal2 = dnnVar4.j.ordinal();
        Object obj4 = this.c;
        Object obj5 = this.b;
        if (ordinal2 != 7 && ordinal2 != 8) {
            if (ordinal2 != 9) {
                dnnVar4.L("onDownloadSuccess");
                return;
            }
            dnl dnlVar4 = (dnl) obj4;
            dnlVar4.f = false;
            dnn.ab(dnlVar4.a, (Locale) obj5);
        } else {
            dnnVar4.Y((Locale) obj5, (dnl) obj4);
        }
        dnnVar4.I((dnl) obj4);
    }

    public /* synthetic */ dmy(dnn dnnVar, Object obj, dnl dnlVar, int i) {
        this.d = i;
        this.a = dnnVar;
        this.b = obj;
        this.c = dnlVar;
    }
}
