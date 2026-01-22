package defpackage;

import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jop  reason: default package */
/* loaded from: classes.dex */
public final class jop {
    public static final lph a = lph.q();
    public final nzn b;
    private final obt c;
    private final maq d;
    private final maq e;
    private final nco f;

    public jop(obt obtVar, nzn nznVar, maq maqVar, maq maqVar2, nco ncoVar) {
        this.c = obtVar;
        this.b = nznVar;
        this.d = maqVar;
        this.e = maqVar2;
        this.f = ncoVar;
    }

    public final man a() {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackMonitor", "getDownloadableLanguagePacks", 62, "MddLanguagePackMonitor.java")).s("#getDownloadableLanguagePacks");
        jpo jpoVar = (jpo) this.c.a();
        mda mdaVar = jpoVar.b;
        String str = mdaVar.c;
        Stream map = Collection.EL.stream(mdaVar.d).map(new Function() { // from class: jpn
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                mdc mdcVar = (mdc) obj;
                String str2 = mdcVar.d;
                int i = mdcVar.f;
                return str2 + i;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = lgq.d;
        ((lnz) ((lnz) jpo.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/inject/LanguagePackConfigImpl", "getLanguagePackConfigs", 44, "LanguagePackConfigImpl.java")).G("Loaded languagepack (LP) flag value from latest config %s: %s", str, map.collect(led.a));
        return knj.D(knj.C(mgb.I(lgq.j(jpoVar.b.d)), new jom(1), this.d), new lzc() { // from class: joi
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Stream map2 = Collection.EL.stream((lgq) obj).map(new Function() { // from class: joj
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        mdc c = jna.c((mdc) obj2);
                        String str2 = c.d;
                        int i2 = c.f;
                        lhz b = jna.b(c);
                        lgy a2 = jna.a(c);
                        String str3 = c.e;
                        String str4 = c.h;
                        return new jkw(Locale.forLanguageTag(str2), i2, 2, b, a2, 1000 * c.g, kzi.h(new jkv(str3, str4)), kyi.a);
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                int i2 = lgq.d;
                return mgb.I((lgq) map2.collect(led.a));
            }
        }, this.d);
    }

    public final man b() {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackMonitor", "getInstalledLanguagePacks", 77, "MddLanguagePackMonitor.java")).s("#getInstalledPackages from MDD");
        return c(2);
    }

    public final man c(final int i) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackMonitor", "getLanguagePackList", 90, "MddLanguagePackMonitor.java")).s("#GetLanguagePackList");
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackMonitor", "getValidClientFileGroupList", 107, "MddLanguagePackMonitor.java")).s("MDD.getFileGroupsByFilter(langpack-domain_xx-XX_ver_zipfile)");
        hvc a2 = hvd.a();
        a2.b(true);
        a2.c(true);
        return knj.D(knj.C(((hwb) this.f.a()).f(a2.a()), new jom(0), this.d), new lzc() { // from class: jol
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Stream stream = Collection.EL.stream((lgq) obj);
                final int i2 = i;
                Stream filter = stream.filter(new Predicate() { // from class: jon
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
                        int B = dor.B(((hug) obj2).g);
                        if (B == 0) {
                            B = 1;
                        }
                        if (B == i2) {
                            return true;
                        }
                        return false;
                    }
                });
                final jop jopVar = jop.this;
                Stream map = filter.map(new Function() { // from class: joo
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return jor.b((hug) obj2, jop.this.b);
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                int i3 = lgq.d;
                return mgb.I((lgq) map.collect(led.a));
            }
        }, this.e);
    }
}
