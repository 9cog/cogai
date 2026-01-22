package defpackage;

import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: gkj  reason: default package */
/* loaded from: classes.dex */
public final class gkj extends gjz {
    public static final lph a = fmb.a;
    public final jsr b;
    public final mar c;
    private final jlp d;
    private final jky e;

    public gkj(jlp jlpVar, jky jkyVar, jsr jsrVar, mar marVar) {
        this.d = jlpVar;
        this.e = jkyVar;
        this.b = jsrVar;
        this.c = marVar;
    }

    @Override // defpackage.gjz
    public final void a(gjs gjsVar, obe obeVar) {
        gkk gkkVar;
        gkk gkkVar2;
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl", "downloadLanguagePack", 60, "LanguagePackDownloaderServiceImpl.java")).s("[LPDownloaderService] #downloadLanguagePack");
        gkk gkkVar3 = gjsVar.c;
        if (gkkVar3 == null) {
            gkkVar3 = gkk.a;
        }
        if ((gkkVar3.b & 1) != 0) {
            gkk gkkVar4 = gjsVar.c;
            if (gkkVar4 == null) {
                gkkVar = gkk.a;
            } else {
                gkkVar = gkkVar4;
            }
            if ((gkkVar.b & 2) != 0) {
                jlp jlpVar = this.d;
                if (gkkVar4 == null) {
                    gkkVar2 = gkk.a;
                } else {
                    gkkVar2 = gkkVar4;
                }
                String str = gkkVar2.c;
                if (gkkVar4 == null) {
                    gkkVar4 = gkk.a;
                }
                int i = gkkVar4.d;
                Optional empty = Optional.empty();
                ogo.e(str, "locale");
                ogo.e(empty, "applicationDomain");
                kxc.d(jlpVar.e(str, i, empty, kyi.a, Optional.empty())).f(new gkf(this, 1), this.c).g(new gki(obeVar, 1), this.c);
                return;
            }
        }
        ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl", "downloadLanguagePack", 62, "LanguagePackDownloaderServiceImpl.java")).s("#downloadLanguagePack request had incomplete info. Terminating.");
        mns createBuilder = gjt.a.createBuilder();
        gjv gjvVar = gjv.DOWNLOAD_INVALID_REQUEST;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gjt gjtVar = (gjt) createBuilder.b;
        gjtVar.c = gjvVar.f;
        gjtVar.b |= 1;
        obeVar.d((gjt) createBuilder.m());
        obeVar.b();
    }

    @Override // defpackage.gjz
    public final void b(gkn gknVar, obe obeVar) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl", "setBackgroundDownloadCondition", 277, "LanguagePackDownloaderServiceImpl.java")).s("[LPDownloaderService] #setBackgroundDownloadCondition");
        jnl b = jnl.b(gknVar.c);
        if (b == null) {
            b = jnl.SETTING_UNSPECIFIED;
        }
        jky jkyVar = this.e;
        ((lpe) ((lpe) jky.a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackDownloadSettingsState", "setBackgroundDownloadCondition", 59, "LanguagePackDownloadSettingsState.java")).s("setBackgroundDownloadCondition");
        jkyVar.c.a(jjc.G);
        knj.E(jkyVar.e.b(new jkx(b, 1), jkyVar.d), new gki(obeVar, 4), this.c);
    }

    @Override // defpackage.gjz
    public final void c(gkp gkpVar, obe obeVar) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl", "uninstallLanguagePack", 128, "LanguagePackDownloaderServiceImpl.java")).s("[LPDownloaderService] #uninstallPack");
        gkk gkkVar = gkpVar.c;
        if (gkkVar == null) {
            gkkVar = gkk.a;
        }
        if ((gkkVar.b & 1) != 0) {
            jlp jlpVar = this.d;
            gkk gkkVar2 = gkpVar.c;
            if (gkkVar2 == null) {
                gkkVar2 = gkk.a;
            }
            Locale forLanguageTag = Locale.forLanguageTag(gkkVar2.c);
            ogo.e(forLanguageTag, "locale");
            jlpVar.d.a(jjc.F);
            jlv jlvVar = jlpVar.c;
            bdy r = jro.r(jno.b.createBuilder());
            r.D(forLanguageTag.toLanguageTag());
            knj.E(kxc.d(jlvVar.b(r.C())).f(new jle(new jlj(jlpVar, 0), 2), jlpVar.e).f(new jle(new jll(jlpVar, forLanguageTag, 1), 3), jlpVar.e), new gki(obeVar, 0), this.c);
            return;
        }
        ((lpe) ((lpe) lphVar.g()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl", "uninstallLanguagePack", 130, "LanguagePackDownloaderServiceImpl.java")).s("#uninstallLanguagePack request had no locale requested. Terminating.");
        mns createBuilder = gkq.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gkq gkqVar = (gkq) createBuilder.b;
        gkqVar.c = 1;
        gkqVar.b |= 1;
        obeVar.d((gkq) createBuilder.m());
        obeVar.b();
    }

    @Override // defpackage.gjz
    public final void d(obe obeVar) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl", "getBackgroundDownloadCondition", 249, "LanguagePackDownloaderServiceImpl.java")).s("[LPDownloaderService] #getBackgroundDownloadCondition");
        knj.E(this.e.a(), new gki(obeVar, 3), this.c);
    }

    @Override // defpackage.gjz
    public final void e(obe obeVar) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl", "queryLanguagePacks", 170, "LanguagePackDownloaderServiceImpl.java")).s("[LPDownloaderService] #listPacks");
        kxc.d(this.d.a()).f(new gkf(this, 0), this.c).g(new gki(obeVar, 2), this.c);
    }

    public final man g(lgh lghVar) {
        Stream map = Collection.EL.stream(lghVar).filter(new Predicate() { // from class: gkd
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                jkw jkwVar = (jkw) obj;
                lph lphVar = gkj.a;
                if (jmt.a.keySet().contains(jkwVar.a.toLanguageTag())) {
                    ((lpe) ((lpe) gkj.a.h()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/grpc/LanguagePackDownloaderServiceImpl", "toInfoList", 219, "LanguagePackDownloaderServiceImpl.java")).v("Omitting installed pack '%s' from settings because it is a locale alias", jkwVar.b());
                    return false;
                }
                return true;
            }
        }).map(new Function() { // from class: gke
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                final jkw jkwVar = (jkw) obj;
                String languageTag = jkwVar.a.toLanguageTag();
                gkj gkjVar = gkj.this;
                return knj.C(gkjVar.b.a(languageTag), new kza() { // from class: gkg
                    @Override // defpackage.kza
                    public final Object a(Object obj2) {
                        String str = (String) obj2;
                        lph lphVar = gkj.a;
                        mns createBuilder = gkk.a.createBuilder();
                        jkw jkwVar2 = jkw.this;
                        String languageTag2 = jkwVar2.a.toLanguageTag();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        mnz mnzVar = createBuilder.b;
                        gkk gkkVar = (gkk) mnzVar;
                        languageTag2.getClass();
                        gkkVar.b |= 1;
                        gkkVar.c = languageTag2;
                        int i = jkwVar2.b;
                        if (!mnzVar.isMutable()) {
                            createBuilder.o();
                        }
                        mnz mnzVar2 = createBuilder.b;
                        gkk gkkVar2 = (gkk) mnzVar2;
                        gkkVar2.b |= 2;
                        gkkVar2.d = i;
                        if (!mnzVar2.isMutable()) {
                            createBuilder.o();
                        }
                        mnz mnzVar3 = createBuilder.b;
                        gkk gkkVar3 = (gkk) mnzVar3;
                        str.getClass();
                        gkkVar3.b |= 4;
                        gkkVar3.e = str;
                        long j = jkwVar2.e;
                        if (!mnzVar3.isMutable()) {
                            createBuilder.o();
                        }
                        gkk gkkVar4 = (gkk) createBuilder.b;
                        gkkVar4.b |= 8;
                        gkkVar4.f = j;
                        boolean c = jkwVar2.c();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        gkk gkkVar5 = (gkk) createBuilder.b;
                        gkkVar5.b |= 16;
                        gkkVar5.g = c;
                        return (gkk) createBuilder.m();
                    }
                }, gkjVar.c);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = lgq.d;
        return mgb.E((Iterable) map.collect(led.a));
    }
}
