package defpackage;

import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gvd  reason: default package */
/* loaded from: classes.dex */
public final class gvd implements maa {
    final /* synthetic */ gvl a;
    private final /* synthetic */ int b;

    public gvd(gvl gvlVar, int i) {
        this.b = i;
        this.a = gvlVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ((lpe) ((lpe) ((lpe) gvl.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$5", "onFailure", (char) 316, "LiveCaptionSettingPortalViewModelImpl.java")).s("downloadLanguageAsr() failed");
                        return;
                    } else {
                        ((lpe) ((lpe) ((lpe) gvl.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$4", "onFailure", (char) 234, "LiveCaptionSettingPortalViewModelImpl.java")).s("getUsedInLiveCaptionLanguages() failed");
                        return;
                    }
                }
                ((lpe) ((lpe) ((lpe) gvl.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$3", "onFailure", (char) 209, "LiveCaptionSettingPortalViewModelImpl.java")).s("getUsedInLiveCaptionLanguages() failed");
                return;
            }
            ((lpe) ((lpe) ((lpe) gvl.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$1", "onFailure", (char) 166, "LiveCaptionSettingPortalViewModelImpl.java")).s("getUsedInLiveCaptionLanguages() failed");
            return;
        }
        ((lpe) ((lpe) ((lpe) gvl.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$2", "onFailure", (char) 184, "LiveCaptionSettingPortalViewModelImpl.java")).s("getUsedInLiveCaptionLanguages() failed");
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        final Optional optional = (Optional) obj;
                        if (!optional.isEmpty()) {
                            gvl gvlVar = this.a;
                            Locale locale = (Locale) optional.get();
                            if (gvlVar.o.containsKey(locale) && ((cll) gvlVar.o.get(locale)).equals(cll.AVAILABLE_FOR_DOWNLOAD)) {
                                gvl gvlVar2 = this.a;
                                cre creVar = cre.FOREGROUND;
                                Optional of = Optional.of(new cln() { // from class: gvf
                                    @Override // defpackage.cln
                                    public final void a(long j, long j2) {
                                    }
                                });
                                Optional of2 = Optional.of(new clm() { // from class: gvg
                                    @Override // defpackage.clm
                                    public final void a(int i2) {
                                        gvd gvdVar = gvd.this;
                                        Optional optional2 = optional;
                                        int i3 = i2 - 1;
                                        if (i3 != 0) {
                                            if (i3 != 1) {
                                                ((lpe) ((lpe) gvl.a.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$5", "onSuccess", 306, "LiveCaptionSettingPortalViewModelImpl.java")).v("downloadLanguageAsr(): ASR Download cancelled %s", optional2);
                                                gvdVar.a.g.i((Object) false);
                                                return;
                                            }
                                            ((lpe) ((lpe) gvl.a.h()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$5", "onSuccess", 301, "LiveCaptionSettingPortalViewModelImpl.java")).v("downloadLanguageAsr(): ASR DownloadFailed() %s", optional2);
                                            gvdVar.a.g.i((Object) true);
                                            return;
                                        }
                                        ((lpe) ((lpe) gvl.a.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$5", "onSuccess", 297, "LiveCaptionSettingPortalViewModelImpl.java")).s("downloadLanguageAsr(): ASR Download successful.");
                                        gvdVar.a.g.i((Object) true);
                                    }
                                });
                                gvlVar2.m.f((Locale) optional.get(), creVar, of, of2);
                                return;
                            }
                        }
                        ((lpe) ((lpe) gvl.a.h()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$5", "onSuccess", 282, "LiveCaptionSettingPortalViewModelImpl.java")).v("downloadLanguageAsr(), empty locale [%s] or not available for downaload", optional);
                        this.a.g.i((Object) true);
                        return;
                    }
                    this.a.j.i((List) Collection.EL.stream((List) obj).filter(new Predicate() { // from class: gve
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            if (r1 != 0) {
                                return Predicate$CC.$default$and(this, predicate);
                            }
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        public final /* synthetic */ Predicate negate() {
                            if (r1 != 0) {
                                return Predicate$CC.$default$negate(this);
                            }
                            return Predicate$CC.$default$negate(this);
                        }

                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            if (r1 != 0) {
                                return Predicate$CC.$default$or(this, predicate);
                            }
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj2) {
                            if (r1 != 0) {
                                int i2 = ((gsf) obj2).b;
                                if (i2 != 2 && !gvo.d(i2)) {
                                    return false;
                                }
                                return true;
                            }
                            gsf gsfVar = (gsf) obj2;
                            if (!gvo.f(gsfVar.b) && !gvo.e(gsfVar.b)) {
                                return false;
                            }
                            return true;
                        }
                    }).collect(Collectors.toCollection(new gvc(3))));
                    return;
                }
                this.a.j.i((List) Collection.EL.stream((List) obj).filter(new Predicate() { // from class: gve
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        if (r1 != 0) {
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    public final /* synthetic */ Predicate negate() {
                        if (r1 != 0) {
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }

                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        if (r1 != 0) {
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        if (r1 != 0) {
                            int i2 = ((gsf) obj2).b;
                            if (i2 != 2 && !gvo.d(i2)) {
                                return false;
                            }
                            return true;
                        }
                        gsf gsfVar = (gsf) obj2;
                        if (!gvo.f(gsfVar.b) && !gvo.e(gsfVar.b)) {
                            return false;
                        }
                        return true;
                    }
                }).collect(Collectors.toCollection(new gvc(2))));
                return;
            }
            this.a.j.i((List) obj);
            return;
        }
        this.a.j.i((List) obj);
    }
}
