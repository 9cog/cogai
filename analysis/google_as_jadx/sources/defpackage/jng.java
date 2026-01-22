package defpackage;

import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.Locale;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: jng  reason: default package */
/* loaded from: classes.dex */
public final class jng implements jtf {
    public static final lph a = lph.o("SodaLPDirGenerator");
    public final jkz b;
    public final jlp c;
    public final maq d;

    public jng(jkz jkzVar, jlp jlpVar, maq maqVar) {
        this.b = jkzVar;
        this.c = jlpVar;
        this.d = maqVar;
    }

    @Override // defpackage.jtf
    public final man d(String str, final boolean z, mxu mxuVar) {
        Optional of = Optional.of(mxuVar);
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/inject/LanguagePackDirGeneratorImpl", "getLanguagePackInfo", 67, "LanguagePackDirGeneratorImpl.java")).v("#getLanguagePackInfo %s", str);
        final String languageTag = Locale.forLanguageTag(str).toLanguageTag();
        if (!languageTag.equals(str)) {
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/inject/LanguagePackDirGeneratorImpl", "getLanguagePackInfo", 73, "LanguagePackDirGeneratorImpl.java")).G("LanguagePack request with non-standard coding of locale: %s. Prefer %s", str, languageTag);
        }
        mns createBuilder = jno.b.createBuilder();
        if (!z) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            jno jnoVar = (jno) createBuilder.b;
            languageTag.getClass();
            jnoVar.c |= 1;
            jnoVar.d = languageTag;
        }
        of.isPresent();
        Object obj = of.get();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        jno jnoVar2 = (jno) createBuilder.b;
        jnoVar2.f = ((mxu) obj).m;
        jnoVar2.c |= 4;
        return kxc.d(this.c.b((jno) createBuilder.m())).f(new lzc() { // from class: jnb
            @Override // defpackage.lzc
            public final man a(Object obj2) {
                lhz lhzVar = (lhz) obj2;
                ((lpe) ((lpe) jng.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/inject/LanguagePackDirGeneratorImpl", "getLanguagePackInfo", 92, "LanguagePackDirGeneratorImpl.java")).v("Found matching installed packs: %s", jkw.a(lhzVar));
                lgy lgyVar = (lgy) Collection.EL.stream(lhzVar).collect(led.a(new Function() { // from class: jnc
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        if (r1 != 0) {
                            lph lphVar2 = jng.a;
                            return ((jkw) obj3).a.toLanguageTag();
                        }
                        jkw jkwVar = (jkw) obj3;
                        lph lphVar3 = jng.a;
                        return jkwVar;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                }, new Function() { // from class: jnc
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        if (r1 != 0) {
                            lph lphVar2 = jng.a;
                            return ((jkw) obj3).a.toLanguageTag();
                        }
                        jkw jkwVar = (jkw) obj3;
                        lph lphVar3 = jng.a;
                        return jkwVar;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                }));
                String str2 = languageTag;
                boolean containsKey = lgyVar.containsKey(str2);
                jng jngVar = jng.this;
                if (!containsKey) {
                    jlp jlpVar = jngVar.c;
                    mns createBuilder2 = jno.b.createBuilder();
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    jno jnoVar3 = (jno) createBuilder2.b;
                    str2.getClass();
                    jnoVar3.c = 1 | jnoVar3.c;
                    jnoVar3.d = str2;
                    return knj.D(jlpVar.c((jno) createBuilder2.m()), new jnf(str2, 0), jngVar.d);
                } else if (!z) {
                    return mgb.E(lgq.m(jngVar.b.e((jkw) lgyVar.get(str2))));
                } else {
                    Stream stream = Collection.EL.stream(lgyVar.values());
                    final jkz jkzVar = jngVar.b;
                    Objects.requireNonNull(jkzVar);
                    Stream map = stream.map(new Function() { // from class: jnd
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            return jkz.this.e((jkw) obj3);
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    int i = lgq.d;
                    return mgb.E((Iterable) map.collect(led.a));
                }
            }
        }, this.d).f(new jnf(languageTag, 1), this.d);
    }

    @Override // defpackage.jtf
    public final /* synthetic */ void g() {
    }
}
