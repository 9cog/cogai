package defpackage;

import android.net.Uri;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jpm  reason: default package */
/* loaded from: classes.dex */
public final class jpm implements jkz, jlw {
    public static final lph a = lph.o("ZipfileLPSourceImpl");
    public final jpb b;
    public final jop c;
    public final Boolean d;
    public final jir e;
    public final jnt f;
    public final maq g;
    public final joh h;
    private final jlv i;
    private final maq j;
    private final nzn k;

    public jpm(nzn nznVar, jpb jpbVar, jlv jlvVar, jop jopVar, Boolean bool, jir jirVar, jnt jntVar, joh johVar, maq maqVar, maq maqVar2) {
        this.k = nznVar;
        this.b = jpbVar;
        this.i = jlvVar;
        this.c = jopVar;
        this.d = bool;
        this.e = jirVar;
        this.f = jntVar;
        this.g = maqVar;
        this.j = maqVar2;
        this.h = johVar;
    }

    private final man o(Locale locale, int i) {
        ((lpe) ((lpe) a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "requestPack", 256, "ZipfileLanguagePackSourceImpl.java")).s("#requestPack");
        mns createBuilder = jno.b.createBuilder();
        String languageTag = locale.toLanguageTag();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        jno jnoVar = (jno) mnzVar;
        languageTag.getClass();
        jnoVar.c |= 1;
        jnoVar.d = languageTag;
        long j = i;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        jno jnoVar2 = (jno) createBuilder.b;
        jnoVar2.c |= 2;
        jnoVar2.e = j;
        return knj.D(this.i.a((jno) createBuilder.m()), new jpi(this, 0), this.g);
    }

    @Override // defpackage.jkp
    public final man a() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.jkp
    public final man c() {
        ((lpe) ((lpe) a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getAvailablePackages", 103, "ZipfileLanguagePackSourceImpl.java")).s("#getAvailablePackages");
        this.e.a(jjc.m);
        return knj.C(this.c.a(), new jpj(this, 1), this.g);
    }

    @Override // defpackage.jkp
    public final man d() {
        ((lpe) ((lpe) a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getInstalledPackages", 116, "ZipfileLanguagePackSourceImpl.java")).s("#getInstalledPackages");
        this.e.a(jjc.o);
        return knj.C(this.c.b(), new jpj(this, 0), this.g);
    }

    @Override // defpackage.jkp
    public final man f() {
        ((lpe) ((lpe) a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getRequestedPackages", 130, "ZipfileLanguagePackSourceImpl.java")).s("#getRequestedPackages");
        this.e.a(jjc.q);
        kxc f = kxc.d(this.b.b()).f(new jpi(this, 1), this.g);
        kxc.d(f).f(new jpi(this, 2), this.g).g(new jpl(), this.g);
        return f;
    }

    @Override // defpackage.jkp
    public final man g() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.jkz
    public final man i(jkw jkwVar, jkr jkrVar, Optional optional) {
        return n(jkwVar, jkrVar, optional);
    }

    public final jla j(jkw jkwVar, hug hugVar) {
        String str;
        kzi kziVar;
        int B = dor.B(hugVar.g);
        if (B != 0 && B == 2) {
            lph lphVar = a;
            ((lpe) ((lpe) lphVar.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getLanguagePackPackage", 343, "ZipfileLanguagePackSourceImpl.java")).s("Resolving downloaded LanguagePackPackage from metadata file");
            try {
                nzn nznVar = this.k;
                Uri parse = Uri.parse(((hue) Collection.EL.stream(hugVar.h).filter(new Predicate() { // from class: jpe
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
                    public final boolean test(Object obj) {
                        if (r1 != 0) {
                            lph lphVar2 = jpm.a;
                            return ((hue) obj).c.equals("training_plan_zipfile");
                        }
                        lph lphVar3 = jpm.a;
                        return ((hue) obj).c.equals("zipfile");
                    }
                }).collect(llg.c)).d + "/metadata");
                jyq jyqVar = new jyq();
                jyqVar.b();
                File file = (File) nznVar.j(parse, jyqVar);
                ((lpe) ((lpe) lphVar.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getLanguagePackPackage", 364, "ZipfileLanguagePackSourceImpl.java")).v("Found LanguagePack metadata file with path: %s", file.getAbsolutePath());
                File parentFile = file.getParentFile();
                if (parentFile == null) {
                    ((lpe) ((lpe) lphVar.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getLanguagePackPackage", 368, "ZipfileLanguagePackSourceImpl.java")).G("LanguagePack %s seemed to be downloaded, but parent directory somehow does not exist. Child directory: %s", jkwVar, file.getAbsolutePath());
                    kyi kyiVar = kyi.a;
                    return new jla(jkwVar, kyiVar, kyiVar);
                }
                Optional optional = (Optional) Collection.EL.stream(hugVar.h).filter(new Predicate() { // from class: jpe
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
                    public final boolean test(Object obj) {
                        if (r1 != 0) {
                            lph lphVar2 = jpm.a;
                            return ((hue) obj).c.equals("training_plan_zipfile");
                        }
                        lph lphVar3 = jpm.a;
                        return ((hue) obj).c.equals("zipfile");
                    }
                }).collect(llg.a);
                if (optional.isEmpty()) {
                    kziVar = kyi.a;
                } else {
                    try {
                        nzn nznVar2 = this.k;
                        Uri parse2 = Uri.parse(((hue) optional.get()).d);
                        jyq jyqVar2 = new jyq();
                        jyqVar2.b();
                        File file2 = (File) nznVar2.j(parse2, jyqVar2);
                        if ((((hue) optional.get()).b & 16) != 0) {
                            mmm mmmVar = ((hue) optional.get()).g;
                            if (mmmVar == null) {
                                mmmVar = mmm.a;
                            }
                            if ("type.googleapis.com/java.com.google.android.libraries.speech.modeldownload.languagepacks.personalization.TrainingPlanZipfile".equals(mmmVar.b)) {
                                try {
                                    mns createBuilder = jnj.a.createBuilder();
                                    mmm mmmVar2 = ((hue) optional.get()).g;
                                    if (mmmVar2 == null) {
                                        mmmVar2 = mmm.a;
                                    }
                                    mmy mmyVar = mmmVar2.c;
                                    mnl a2 = mnl.a();
                                    try {
                                        mnc k = mmyVar.k();
                                        createBuilder.g(k, a2);
                                        k.z(0);
                                        long j = ((hue) optional.get()).e;
                                        if (!createBuilder.b.isMutable()) {
                                            createBuilder.o();
                                        }
                                        jnj jnjVar = (jnj) createBuilder.b;
                                        jnjVar.b |= 8;
                                        jnjVar.f = j;
                                        String absolutePath = file2.getAbsolutePath();
                                        if (!createBuilder.b.isMutable()) {
                                            createBuilder.o();
                                        }
                                        jnj jnjVar2 = (jnj) createBuilder.b;
                                        absolutePath.getClass();
                                        jnjVar2.b |= 16;
                                        jnjVar2.g = absolutePath;
                                        kziVar = kzi.h((jnj) createBuilder.m());
                                    } catch (mor e) {
                                        throw e;
                                    } catch (IOException e2) {
                                        throw new RuntimeException("Reading " + createBuilder.getClass().getName() + " from a ByteString threw an IOException (should never happen).", e2);
                                    }
                                } catch (mor e3) {
                                    ((lpe) ((lpe) ((lpe) a.h()).i(e3)).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "extractInstalledTrainingPlan", 435, "ZipfileLanguagePackSourceImpl.java")).t("Training plan %d seemed to be present, but failed to parse metadata.", hugVar.f);
                                    kziVar = kyi.a;
                                }
                            }
                        }
                        ((lpe) ((lpe) lphVar.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "extractInstalledTrainingPlan", 420, "ZipfileLanguagePackSourceImpl.java")).t("Training plan %d seemed to be present, but metadata is missing.", hugVar.f);
                        kziVar = kyi.a;
                    } catch (IOException e4) {
                        ((lpe) ((lpe) ((lpe) a.h()).i(e4)).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "extractInstalledTrainingPlan", 411, "ZipfileLanguagePackSourceImpl.java")).t("Training plan %d seemed to be present, but disk read failed.", hugVar.f);
                        kziVar = kyi.a;
                    }
                }
                ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getLanguagePackPackage", 378, "ZipfileLanguagePackSourceImpl.java")).L("Returning LanguagePack path for locale %s, version %d from MDD with group name '%s': '%s'", jkwVar.a, Integer.valueOf(jkwVar.b), hugVar.c, parentFile.getAbsolutePath());
                if (kziVar.e()) {
                    return new jla(jkwVar, kzi.h(parentFile.getAbsolutePath()), kzi.h(kziVar.b()));
                }
                return jla.a(jkwVar, parentFile.getAbsolutePath());
            } catch (IOException | NoSuchElementException e5) {
                ((lpe) ((lpe) ((lpe) a.h()).i(e5)).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getLanguagePackPackage", 359, "ZipfileLanguagePackSourceImpl.java")).v("LanguagePack %s seemed to be downloaded, but disk read failed.", jkwVar);
                kyi kyiVar2 = kyi.a;
                return new jla(jkwVar, kyiVar2, kyiVar2);
            }
        }
        lpe lpeVar = (lpe) ((lpe) a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getLanguagePackPackage", 336, "ZipfileLanguagePackSourceImpl.java");
        String str2 = hugVar.c;
        int B2 = dor.B(hugVar.g);
        if (B2 != 0 && B2 != 1) {
            if (B2 != 2) {
                if (B2 != 3) {
                    str = "PENDING_CUSTOM_VALIDATION";
                } else {
                    str = "PENDING";
                }
            } else {
                str = "DOWNLOADED";
            }
        } else {
            str = "UNSPECIFIED";
        }
        lpeVar.K("LanguagePack %s is not downloaded, yet its read was requested. Caller probably made an error. MDD group %s download status: %s.", jkwVar, str2, str);
        kyi kyiVar3 = kyi.a;
        return new jla(jkwVar, kyiVar3, kyiVar3);
    }

    @Override // defpackage.jkp
    /* renamed from: k */
    public final man b(jkw jkwVar) {
        ((lpe) ((lpe) a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "deletePackage", 270, "ZipfileLanguagePackSourceImpl.java")).s("#deletePackage");
        this.e.a(jjc.u);
        mns createBuilder = jno.b.createBuilder();
        String languageTag = jkwVar.a.toLanguageTag();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        jno jnoVar = (jno) mnzVar;
        languageTag.getClass();
        jnoVar.c |= 1;
        jnoVar.d = languageTag;
        long j = jkwVar.b;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        jno jnoVar2 = (jno) createBuilder.b;
        jnoVar2.c |= 2;
        jnoVar2.e = j;
        return kxc.d(this.i.b((jno) createBuilder.m())).f(new jpc(this, jkwVar, 1), this.g).f(new jpc(this, jkwVar, 0), this.g).e(new jpd(this, jkwVar, 0), this.g);
    }

    @Override // defpackage.jkp
    /* renamed from: l */
    public final man e(jkw jkwVar) {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "getPackage", 309, "ZipfileLanguagePackSourceImpl.java")).s("#getPackage");
        this.e.a(jjc.w);
        return kxc.d(this.b.b()).f(new jpc(this, jkwVar, 2), this.g).e(new jpd(this, jkwVar, 2), this.j);
    }

    @Override // defpackage.jkp
    /* renamed from: m */
    public final man h(jkw jkwVar) {
        ((lpe) ((lpe) a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "installPackage", 190, "ZipfileLanguagePackSourceImpl.java")).s("#installPackage");
        this.e.a(jjc.s);
        return kxc.d(o(jkwVar.a, jkwVar.b)).f(new jpc(this, jkwVar, 3), this.g).e(new jpd(this, jkwVar, 3), this.g);
    }

    public final man n(final jkw jkwVar, final jkr jkrVar, final Optional optional) {
        ((lpe) ((lpe) a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "installPackageHelper", 224, "ZipfileLanguagePackSourceImpl.java")).s("#installPackageWithForegroundCallback");
        this.e.a(jjc.s);
        return kxc.d(o(jkwVar.a, jkwVar.b)).f(new lzc() { // from class: jpk
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Void r10 = (Void) obj;
                final kzi kziVar = (kzi) optional.map(new Function() { // from class: jph
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return kzi.h((hux) obj2);
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(kyi.a);
                final jkw jkwVar2 = jkwVar;
                jpm jpmVar = jpm.this;
                if (jpmVar.d.booleanValue()) {
                    final joh johVar = jpmVar.h;
                    johVar.d.c(jkwVar2);
                    final String a2 = jor.a(jkwVar2.a.toLanguageTag(), jkwVar2.b);
                    final huv a3 = huw.a();
                    a3.b(a2);
                    a3.c(jkwVar2.e);
                    if (kziVar != null) {
                        final jkr jkrVar2 = jkrVar;
                        a3.d = kziVar;
                        ((lnz) ((lnz) joh.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackDownloader", "startDownloadWithForeground", 111, "MddLanguagePackDownloader.java")).v("MDD.downloadFileGroupWithForegroundService(%s)", a2);
                        jms jmsVar = johVar.f;
                        final Locale locale = jkwVar2.a;
                        return kxc.d(knj.C(jmsVar.c, new kza() { // from class: jmp
                            @Override // defpackage.kza
                            public final Object a(Object obj2) {
                                lph lphVar = jms.a;
                                Locale locale2 = locale;
                                String str = (String) ((lgy) obj2).getOrDefault(locale2.toLanguageTag(), "");
                                if (str.isEmpty()) {
                                    ((lpe) ((lpe) jms.a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/displaynames/LanguageDisplayNames", "getDisplayName", 53, "LanguageDisplayNames.java")).v("Locale %s did not have a user-legible string associated. Returning raw locale code, but this may cause unfriendly UX.", locale2.toLanguageTag());
                                    return locale2.toLanguageTag();
                                }
                                return str;
                            }
                        }, jmsVar.b)).f(new lzc() { // from class: joe
                            @Override // defpackage.lzc
                            public final man a(Object obj2) {
                                joh johVar2 = joh.this;
                                kzi h = kzi.h(johVar2.b.getString(R.string.language_pack_download_notification_title, (String) obj2));
                                huv huvVar = a3;
                                huvVar.a = h;
                                huvVar.b = kzi.h("");
                                huvVar.c = kzi.g((huq) jkrVar2.a.orElse(null));
                                return johVar2.c.d(huvVar.a());
                            }
                        }, johVar.e).b(Exception.class, new lzc() { // from class: jof
                            @Override // defpackage.lzc
                            public final man a(Object obj2) {
                                Exception exc = (Exception) obj2;
                                String str = a2;
                                ((lnz) ((lnz) joh.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackDownloader", "startDownloadWithForeground", 132, "MddLanguagePackDownloader.java")).v("Failed to download language pack in foreground: %s, fallback to background download.", str);
                                kzi kziVar2 = kziVar;
                                if (kziVar2.e()) {
                                    ((hux) kziVar2.b()).b(new Exception(a.am(str, "Failed to download language pack in foreground: ", " fallback to background download.")));
                                }
                                return joh.this.a(jkwVar2);
                            }
                        }, johVar.e);
                    }
                    throw new NullPointerException("Null listenerOptional");
                }
                return jpmVar.h.a(jkwVar2);
            }
        }, this.g).e(new jpd(this, jkwVar, 1), this.g);
    }
}
