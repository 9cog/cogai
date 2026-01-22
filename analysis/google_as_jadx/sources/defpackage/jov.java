package defpackage;

import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.function.ToLongFunction;
/* compiled from: PG */
/* renamed from: jov  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jov implements lzc {
    public final /* synthetic */ jpb a;
    private final /* synthetic */ int b;

    public /* synthetic */ jov(jpb jpbVar, int i) {
        this.b = i;
        this.a = jpbVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return this.a.c.d(lhz.G((lgq) obj));
                }
                Stream stream = Collection.EL.stream((lhz) obj);
                final jpb jpbVar = this.a;
                Stream map = stream.map(new Function() { // from class: jow
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        if (r2 != 0) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        if (r2 != 0) {
                            jkw jkwVar = (jkw) obj2;
                            String a = jor.a(jkwVar.a.toLanguageTag(), jkwVar.b);
                            ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "scheduleLanguagePackDeletion", 369, "ZipfileLanguagePackPopulator.java")).v("MDD.removeFileGroup(%s)", a);
                            hxk a2 = hxl.a();
                            a2.b(a);
                            return ((hwb) jpbVar.f.a()).g(a2.a());
                        }
                        final jkw jkwVar2 = (jkw) obj2;
                        ((lpe) ((lpe) jpb.a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "updateLanguagePackFileGroup", 174, "ZipfileLanguagePackPopulator.java")).v("#updateLanguagePackFileGroup: %s", jkwVar2);
                        if (jkwVar2.h != 2 && !jkwVar2.f.e()) {
                            ((lpe) ((lpe) jpb.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "updateLanguagePackFileGroup", 177, "ZipfileLanguagePackPopulator.java")).v("LanguagePack descriptor does not seem to describe a downloadable zipfile! Skipping download attempt: %s", jkwVar2);
                            return mgb.I(false);
                        }
                        final jpb jpbVar2 = jpbVar;
                        man D = knj.D(jpbVar2.d.a(), new lzc() { // from class: jos
                            @Override // defpackage.lzc
                            public final man a(Object obj3) {
                                hun hunVar;
                                jkw jkwVar3 = jkwVar2;
                                ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "scheduleLanguagePackDownload", 238, "ZipfileLanguagePackPopulator.java")).v("MDD.addFileGroup: %s", jkwVar3);
                                jpb jpbVar3 = jpb.this;
                                hwb hwbVar = (hwb) jpbVar3.f.a();
                                kyi kyiVar = kyi.a;
                                if (((jnl) obj3).equals(jnl.WIFI_AND_CELLULAR)) {
                                    hunVar = hun.DOWNLOAD_ON_ANY_NETWORK;
                                } else {
                                    hunVar = hun.DOWNLOAD_ONLY_ON_WIFI;
                                }
                                mns createBuilder = hum.a.createBuilder();
                                String c = jpb.c(jkwVar3);
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                hum humVar = (hum) createBuilder.b;
                                c.getClass();
                                humVar.b |= 1;
                                humVar.c = c;
                                mns createBuilder2 = huq.a.createBuilder();
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                mnz mnzVar = createBuilder2.b;
                                huq huqVar = (huq) mnzVar;
                                huqVar.d = hunVar.d;
                                huqVar.b |= 2;
                                hup hupVar = hup.BLOCK_DOWNLOAD_LOWER_THRESHOLD;
                                if (!mnzVar.isMutable()) {
                                    createBuilder2.o();
                                }
                                huq huqVar2 = (huq) createBuilder2.b;
                                huqVar2.c = hupVar.d;
                                huqVar2.b |= 1;
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                hum humVar2 = (hum) createBuilder.b;
                                huq huqVar3 = (huq) createBuilder2.m();
                                huqVar3.getClass();
                                humVar2.g = huqVar3;
                                humVar2.b |= 2048;
                                mnu mnuVar = (mnu) hul.a.createBuilder();
                                if (!mnuVar.b.isMutable()) {
                                    mnuVar.o();
                                }
                                hul hulVar = (hul) mnuVar.b;
                                hulVar.b |= 1;
                                hulVar.c = "zipfile";
                                String str = ((jkv) jkwVar3.f.b()).a;
                                if (!mnuVar.b.isMutable()) {
                                    mnuVar.o();
                                }
                                hul hulVar2 = (hul) mnuVar.b;
                                hulVar2.b |= 2;
                                hulVar2.d = str;
                                int i2 = (int) jkwVar3.e;
                                if (!mnuVar.b.isMutable()) {
                                    mnuVar.o();
                                }
                                hul hulVar3 = (hul) mnuVar.b;
                                hulVar3.b |= 4;
                                hulVar3.e = i2;
                                String lowerCase = ((jkv) jkwVar3.f.b()).b.toLowerCase(Locale.US);
                                if (!mnuVar.b.isMutable()) {
                                    mnuVar.o();
                                }
                                hul hulVar4 = (hul) mnuVar.b;
                                lowerCase.getClass();
                                hulVar4.b |= 64;
                                hulVar4.g = lowerCase;
                                mns createBuilder3 = ncm.a.createBuilder();
                                mns createBuilder4 = ncl.a.createBuilder();
                                mns createBuilder5 = ncn.a.createBuilder();
                                if (!createBuilder5.b.isMutable()) {
                                    createBuilder5.o();
                                }
                                ncn.a((ncn) createBuilder5.b);
                                ncn ncnVar = (ncn) createBuilder5.m();
                                if (!createBuilder4.b.isMutable()) {
                                    createBuilder4.o();
                                }
                                ncl nclVar = (ncl) createBuilder4.b;
                                ncnVar.getClass();
                                nclVar.c = ncnVar;
                                nclVar.b = 4;
                                createBuilder3.ao(createBuilder4);
                                if (!mnuVar.b.isMutable()) {
                                    mnuVar.o();
                                }
                                hul hulVar5 = (hul) mnuVar.b;
                                ncm ncmVar = (ncm) createBuilder3.m();
                                ncmVar.getClass();
                                hulVar5.f = ncmVar;
                                hulVar5.b |= 32;
                                createBuilder.an(mnuVar);
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                hum humVar3 = (hum) createBuilder.b;
                                humVar3.b |= 512;
                                humVar3.f = 432000L;
                                hum humVar4 = (hum) createBuilder.m();
                                Optional max = Collection.EL.stream((lgq) jpbVar3.b.a()).filter(new jot(jkwVar3, 0)).max(Comparator.CC.comparingLong(new ToLongFunction() { // from class: jou
                                    @Override // java.util.function.ToLongFunction
                                    public final long applyAsLong(Object obj4) {
                                        return ((jnj) obj4).c;
                                    }
                                }));
                                if (max.isEmpty()) {
                                    ((lpe) ((lpe) jpb.a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "maybeAddTrainingPlan", 312, "ZipfileLanguagePackPopulator.java")).s("Skipping training plan.");
                                } else {
                                    ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "maybeAddTrainingPlan", 316, "ZipfileLanguagePackPopulator.java")).u("Injecting training plan %d", ((jnj) max.get()).c);
                                    mns builder = humVar4.toBuilder();
                                    int i3 = (int) ((jnj) max.get()).c;
                                    if (!builder.b.isMutable()) {
                                        builder.o();
                                    }
                                    hum humVar5 = (hum) builder.b;
                                    humVar5.b |= 4;
                                    humVar5.e = i3;
                                    mnu mnuVar2 = (mnu) hul.a.createBuilder();
                                    if (!mnuVar2.b.isMutable()) {
                                        mnuVar2.o();
                                    }
                                    hul hulVar6 = (hul) mnuVar2.b;
                                    hulVar6.b |= 1;
                                    hulVar6.c = "training_plan_zipfile";
                                    String str2 = ((jnj) max.get()).d;
                                    if (!mnuVar2.b.isMutable()) {
                                        mnuVar2.o();
                                    }
                                    hul hulVar7 = (hul) mnuVar2.b;
                                    str2.getClass();
                                    hulVar7.b |= 2;
                                    hulVar7.d = str2;
                                    int i4 = (int) ((jnj) max.get()).f;
                                    if (!mnuVar2.b.isMutable()) {
                                        mnuVar2.o();
                                    }
                                    hul hulVar8 = (hul) mnuVar2.b;
                                    hulVar8.b |= 4;
                                    hulVar8.e = i4;
                                    String str3 = ((jnj) max.get()).e;
                                    if (!mnuVar2.b.isMutable()) {
                                        mnuVar2.o();
                                    }
                                    hul hulVar9 = (hul) mnuVar2.b;
                                    str3.getClass();
                                    hulVar9.b |= 64;
                                    hulVar9.g = str3;
                                    mns createBuilder6 = ncm.a.createBuilder();
                                    mns createBuilder7 = ncl.a.createBuilder();
                                    mns createBuilder8 = ncn.a.createBuilder();
                                    if (!createBuilder8.b.isMutable()) {
                                        createBuilder8.o();
                                    }
                                    ncn.a((ncn) createBuilder8.b);
                                    ncn ncnVar2 = (ncn) createBuilder8.m();
                                    if (!createBuilder7.b.isMutable()) {
                                        createBuilder7.o();
                                    }
                                    ncl nclVar2 = (ncl) createBuilder7.b;
                                    ncnVar2.getClass();
                                    nclVar2.c = ncnVar2;
                                    nclVar2.b = 4;
                                    createBuilder6.ao(createBuilder7);
                                    if (!mnuVar2.b.isMutable()) {
                                        mnuVar2.o();
                                    }
                                    hul hulVar10 = (hul) mnuVar2.b;
                                    ncm ncmVar2 = (ncm) createBuilder6.m();
                                    ncmVar2.getClass();
                                    hulVar10.f = ncmVar2;
                                    hulVar10.b |= 32;
                                    mns createBuilder9 = mmm.a.createBuilder();
                                    if (!createBuilder9.b.isMutable()) {
                                        createBuilder9.o();
                                    }
                                    ((mmm) createBuilder9.b).b = "type.googleapis.com/java.com.google.android.libraries.speech.modeldownload.languagepacks.personalization.TrainingPlanZipfile";
                                    mmy byteString = ((jnj) max.get()).toByteString();
                                    if (!createBuilder9.b.isMutable()) {
                                        createBuilder9.o();
                                    }
                                    ((mmm) createBuilder9.b).c = byteString;
                                    if (!mnuVar2.b.isMutable()) {
                                        mnuVar2.o();
                                    }
                                    hul hulVar11 = (hul) mnuVar2.b;
                                    mmm mmmVar = (mmm) createBuilder9.m();
                                    mmmVar.getClass();
                                    hulVar11.h = mmmVar;
                                    hulVar11.b |= 8192;
                                    builder.an(mnuVar2);
                                    humVar4 = (hum) builder.m();
                                }
                                if (humVar4 != null) {
                                    return hwbVar.a(new hui(humVar4, kyiVar, kyiVar));
                                }
                                throw new NullPointerException("Null dataFileGroup");
                            }
                        }, jpbVar2.e);
                        knj.E(D, new joy(jkwVar2, 0), jpbVar2.e);
                        return D;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r2 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                });
                int i2 = lgq.d;
                return new bdy(mgb.S((lgq) map.collect(led.a)), (byte[]) null).m(new Callable() { // from class: jox
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "addNewFileGroups", 165, "ZipfileLanguagePackPopulator.java")).s("#addNewFileGroups complete");
                        return null;
                    }
                }, jpbVar.e);
            }
            Stream stream2 = Collection.EL.stream((lhz) obj);
            final jpb jpbVar2 = this.a;
            Stream map2 = stream2.map(new Function() { // from class: jow
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    if (r2 != 0) {
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    if (r2 != 0) {
                        jkw jkwVar = (jkw) obj2;
                        String a = jor.a(jkwVar.a.toLanguageTag(), jkwVar.b);
                        ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "scheduleLanguagePackDeletion", 369, "ZipfileLanguagePackPopulator.java")).v("MDD.removeFileGroup(%s)", a);
                        hxk a2 = hxl.a();
                        a2.b(a);
                        return ((hwb) jpbVar2.f.a()).g(a2.a());
                    }
                    final jkw jkwVar2 = (jkw) obj2;
                    ((lpe) ((lpe) jpb.a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "updateLanguagePackFileGroup", 174, "ZipfileLanguagePackPopulator.java")).v("#updateLanguagePackFileGroup: %s", jkwVar2);
                    if (jkwVar2.h != 2 && !jkwVar2.f.e()) {
                        ((lpe) ((lpe) jpb.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "updateLanguagePackFileGroup", 177, "ZipfileLanguagePackPopulator.java")).v("LanguagePack descriptor does not seem to describe a downloadable zipfile! Skipping download attempt: %s", jkwVar2);
                        return mgb.I(false);
                    }
                    final jpb jpbVar22 = jpbVar2;
                    man D = knj.D(jpbVar22.d.a(), new lzc() { // from class: jos
                        @Override // defpackage.lzc
                        public final man a(Object obj3) {
                            hun hunVar;
                            jkw jkwVar3 = jkwVar2;
                            ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "scheduleLanguagePackDownload", 238, "ZipfileLanguagePackPopulator.java")).v("MDD.addFileGroup: %s", jkwVar3);
                            jpb jpbVar3 = jpb.this;
                            hwb hwbVar = (hwb) jpbVar3.f.a();
                            kyi kyiVar = kyi.a;
                            if (((jnl) obj3).equals(jnl.WIFI_AND_CELLULAR)) {
                                hunVar = hun.DOWNLOAD_ON_ANY_NETWORK;
                            } else {
                                hunVar = hun.DOWNLOAD_ONLY_ON_WIFI;
                            }
                            mns createBuilder = hum.a.createBuilder();
                            String c = jpb.c(jkwVar3);
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            hum humVar = (hum) createBuilder.b;
                            c.getClass();
                            humVar.b |= 1;
                            humVar.c = c;
                            mns createBuilder2 = huq.a.createBuilder();
                            if (!createBuilder2.b.isMutable()) {
                                createBuilder2.o();
                            }
                            mnz mnzVar = createBuilder2.b;
                            huq huqVar = (huq) mnzVar;
                            huqVar.d = hunVar.d;
                            huqVar.b |= 2;
                            hup hupVar = hup.BLOCK_DOWNLOAD_LOWER_THRESHOLD;
                            if (!mnzVar.isMutable()) {
                                createBuilder2.o();
                            }
                            huq huqVar2 = (huq) createBuilder2.b;
                            huqVar2.c = hupVar.d;
                            huqVar2.b |= 1;
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            hum humVar2 = (hum) createBuilder.b;
                            huq huqVar3 = (huq) createBuilder2.m();
                            huqVar3.getClass();
                            humVar2.g = huqVar3;
                            humVar2.b |= 2048;
                            mnu mnuVar = (mnu) hul.a.createBuilder();
                            if (!mnuVar.b.isMutable()) {
                                mnuVar.o();
                            }
                            hul hulVar = (hul) mnuVar.b;
                            hulVar.b |= 1;
                            hulVar.c = "zipfile";
                            String str = ((jkv) jkwVar3.f.b()).a;
                            if (!mnuVar.b.isMutable()) {
                                mnuVar.o();
                            }
                            hul hulVar2 = (hul) mnuVar.b;
                            hulVar2.b |= 2;
                            hulVar2.d = str;
                            int i22 = (int) jkwVar3.e;
                            if (!mnuVar.b.isMutable()) {
                                mnuVar.o();
                            }
                            hul hulVar3 = (hul) mnuVar.b;
                            hulVar3.b |= 4;
                            hulVar3.e = i22;
                            String lowerCase = ((jkv) jkwVar3.f.b()).b.toLowerCase(Locale.US);
                            if (!mnuVar.b.isMutable()) {
                                mnuVar.o();
                            }
                            hul hulVar4 = (hul) mnuVar.b;
                            lowerCase.getClass();
                            hulVar4.b |= 64;
                            hulVar4.g = lowerCase;
                            mns createBuilder3 = ncm.a.createBuilder();
                            mns createBuilder4 = ncl.a.createBuilder();
                            mns createBuilder5 = ncn.a.createBuilder();
                            if (!createBuilder5.b.isMutable()) {
                                createBuilder5.o();
                            }
                            ncn.a((ncn) createBuilder5.b);
                            ncn ncnVar = (ncn) createBuilder5.m();
                            if (!createBuilder4.b.isMutable()) {
                                createBuilder4.o();
                            }
                            ncl nclVar = (ncl) createBuilder4.b;
                            ncnVar.getClass();
                            nclVar.c = ncnVar;
                            nclVar.b = 4;
                            createBuilder3.ao(createBuilder4);
                            if (!mnuVar.b.isMutable()) {
                                mnuVar.o();
                            }
                            hul hulVar5 = (hul) mnuVar.b;
                            ncm ncmVar = (ncm) createBuilder3.m();
                            ncmVar.getClass();
                            hulVar5.f = ncmVar;
                            hulVar5.b |= 32;
                            createBuilder.an(mnuVar);
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            hum humVar3 = (hum) createBuilder.b;
                            humVar3.b |= 512;
                            humVar3.f = 432000L;
                            hum humVar4 = (hum) createBuilder.m();
                            Optional max = Collection.EL.stream((lgq) jpbVar3.b.a()).filter(new jot(jkwVar3, 0)).max(Comparator.CC.comparingLong(new ToLongFunction() { // from class: jou
                                @Override // java.util.function.ToLongFunction
                                public final long applyAsLong(Object obj4) {
                                    return ((jnj) obj4).c;
                                }
                            }));
                            if (max.isEmpty()) {
                                ((lpe) ((lpe) jpb.a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "maybeAddTrainingPlan", 312, "ZipfileLanguagePackPopulator.java")).s("Skipping training plan.");
                            } else {
                                ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "maybeAddTrainingPlan", 316, "ZipfileLanguagePackPopulator.java")).u("Injecting training plan %d", ((jnj) max.get()).c);
                                mns builder = humVar4.toBuilder();
                                int i3 = (int) ((jnj) max.get()).c;
                                if (!builder.b.isMutable()) {
                                    builder.o();
                                }
                                hum humVar5 = (hum) builder.b;
                                humVar5.b |= 4;
                                humVar5.e = i3;
                                mnu mnuVar2 = (mnu) hul.a.createBuilder();
                                if (!mnuVar2.b.isMutable()) {
                                    mnuVar2.o();
                                }
                                hul hulVar6 = (hul) mnuVar2.b;
                                hulVar6.b |= 1;
                                hulVar6.c = "training_plan_zipfile";
                                String str2 = ((jnj) max.get()).d;
                                if (!mnuVar2.b.isMutable()) {
                                    mnuVar2.o();
                                }
                                hul hulVar7 = (hul) mnuVar2.b;
                                str2.getClass();
                                hulVar7.b |= 2;
                                hulVar7.d = str2;
                                int i4 = (int) ((jnj) max.get()).f;
                                if (!mnuVar2.b.isMutable()) {
                                    mnuVar2.o();
                                }
                                hul hulVar8 = (hul) mnuVar2.b;
                                hulVar8.b |= 4;
                                hulVar8.e = i4;
                                String str3 = ((jnj) max.get()).e;
                                if (!mnuVar2.b.isMutable()) {
                                    mnuVar2.o();
                                }
                                hul hulVar9 = (hul) mnuVar2.b;
                                str3.getClass();
                                hulVar9.b |= 64;
                                hulVar9.g = str3;
                                mns createBuilder6 = ncm.a.createBuilder();
                                mns createBuilder7 = ncl.a.createBuilder();
                                mns createBuilder8 = ncn.a.createBuilder();
                                if (!createBuilder8.b.isMutable()) {
                                    createBuilder8.o();
                                }
                                ncn.a((ncn) createBuilder8.b);
                                ncn ncnVar2 = (ncn) createBuilder8.m();
                                if (!createBuilder7.b.isMutable()) {
                                    createBuilder7.o();
                                }
                                ncl nclVar2 = (ncl) createBuilder7.b;
                                ncnVar2.getClass();
                                nclVar2.c = ncnVar2;
                                nclVar2.b = 4;
                                createBuilder6.ao(createBuilder7);
                                if (!mnuVar2.b.isMutable()) {
                                    mnuVar2.o();
                                }
                                hul hulVar10 = (hul) mnuVar2.b;
                                ncm ncmVar2 = (ncm) createBuilder6.m();
                                ncmVar2.getClass();
                                hulVar10.f = ncmVar2;
                                hulVar10.b |= 32;
                                mns createBuilder9 = mmm.a.createBuilder();
                                if (!createBuilder9.b.isMutable()) {
                                    createBuilder9.o();
                                }
                                ((mmm) createBuilder9.b).b = "type.googleapis.com/java.com.google.android.libraries.speech.modeldownload.languagepacks.personalization.TrainingPlanZipfile";
                                mmy byteString = ((jnj) max.get()).toByteString();
                                if (!createBuilder9.b.isMutable()) {
                                    createBuilder9.o();
                                }
                                ((mmm) createBuilder9.b).c = byteString;
                                if (!mnuVar2.b.isMutable()) {
                                    mnuVar2.o();
                                }
                                hul hulVar11 = (hul) mnuVar2.b;
                                mmm mmmVar = (mmm) createBuilder9.m();
                                mmmVar.getClass();
                                hulVar11.h = mmmVar;
                                hulVar11.b |= 8192;
                                builder.an(mnuVar2);
                                humVar4 = (hum) builder.m();
                            }
                            if (humVar4 != null) {
                                return hwbVar.a(new hui(humVar4, kyiVar, kyiVar));
                            }
                            throw new NullPointerException("Null dataFileGroup");
                        }
                    }, jpbVar22.e);
                    knj.E(D, new joy(jkwVar2, 0), jpbVar22.e);
                    return D;
                }

                public final /* synthetic */ Function compose(Function function) {
                    if (r2 != 0) {
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
            });
            int i3 = lgq.d;
            return mgb.E((Iterable) map2.collect(led.a));
        }
        return this.a.c.c(lhz.G((lgq) obj));
    }
}
