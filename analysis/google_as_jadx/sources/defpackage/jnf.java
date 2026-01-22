package defpackage;

import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jnf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jnf implements lzc {
    public final /* synthetic */ String a;
    private final /* synthetic */ int b;

    public /* synthetic */ jnf(String str, int i) {
        this.b = i;
        this.a = str;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.b != 0) {
            lph lphVar = jng.a;
            lgu lguVar = new lgu();
            for (jla jlaVar : (List) obj) {
                Locale locale = jlaVar.a.a;
                boolean e = jlaVar.b.e();
                String languageTag = locale.toLanguageTag();
                if (!e) {
                    String str = this.a;
                    ((lpe) ((lpe) jng.a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/inject/LanguagePackDirGeneratorImpl", "getLanguagePackInfo", 121, "LanguagePackDirGeneratorImpl.java")).v("Skipping LP for %s, as #getPackage did not return a complete LanguagePack reference. This should not be possible in the Installed set.", languageTag);
                    if (languageTag.equals(str)) {
                        return mgb.H(new jsf(13, "MDD return 'installed' pack with no resources attached"));
                    }
                } else {
                    ((lpe) ((lpe) jng.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/inject/LanguagePackDirGeneratorImpl", "getLanguagePackInfo", 132, "LanguagePackDirGeneratorImpl.java")).v("Returning LanguagePack directory: %s", jlaVar.b.b());
                    mns createBuilder = juw.a.createBuilder();
                    Object b = jlaVar.b.b();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mnz mnzVar = createBuilder.b;
                    juw juwVar = (juw) mnzVar;
                    juwVar.b |= 2;
                    juwVar.d = (String) b;
                    int i = jlaVar.a.b;
                    if (!mnzVar.isMutable()) {
                        createBuilder.o();
                    }
                    juw juwVar2 = (juw) createBuilder.b;
                    juwVar2.b |= 1;
                    juwVar2.c = i;
                    kzi kziVar = jlaVar.c;
                    if (kziVar.e()) {
                        Object b2 = kziVar.b();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        juw juwVar3 = (juw) createBuilder.b;
                        juwVar3.e = (jnj) b2;
                        juwVar3.b |= 4;
                    }
                    lguVar.h(languageTag, (juw) createBuilder.m());
                }
            }
            return mgb.I(lguVar.d());
        }
        lph lphVar2 = jng.a;
        Stream stream = Collection.EL.stream((lhz) obj);
        final String str2 = this.a;
        if (stream.anyMatch(new Predicate() { // from class: jne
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
            public final boolean test(Object obj2) {
                lph lphVar3 = jng.a;
                return ((jkw) obj2).a.toLanguageTag().equals(str2);
            }
        })) {
            ((lpe) ((lpe) jng.a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/inject/LanguagePackDirGeneratorImpl", "returnException", 159, "LanguagePackDirGeneratorImpl.java")).s("Returning no LP, as MDD has not downloaded this pack yet.");
            return mgb.H(new jsf(13, "Language pack not downloaded"));
        }
        ((lpe) ((lpe) jng.a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/inject/LanguagePackDirGeneratorImpl", "returnException", 164, "LanguagePackDirGeneratorImpl.java")).v("Returning no LP, as MDD does not support locale: %s.", str2);
        return mgb.H(new jsf(12, "Locale not supported"));
    }
}
