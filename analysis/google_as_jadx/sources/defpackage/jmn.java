package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: jmn  reason: default package */
/* loaded from: classes.dex */
public final class jmn implements jkz {
    public static final lph a = lph.o("DefaultLPManager");
    public final maq b;
    public final jlv c;
    public final jir d;
    private final joc e;
    private final jpm f;
    private final Optional g;

    public jmn(joc jocVar, jpm jpmVar, Optional optional, maq maqVar, jlv jlvVar, jir jirVar) {
        this.e = jocVar;
        this.f = jpmVar;
        this.g = optional;
        this.b = maqVar;
        this.c = jlvVar;
        this.d = jirVar;
    }

    private final man j(jkw jkwVar, boolean z, Optional optional, Optional optional2) {
        man h;
        int i = jkwVar.h - 1;
        if (i != 1) {
            if (i != 2) {
                ((lpe) ((lpe) a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "installPackageInternal", 390, "DefaultLanguagePackManagerImpl.java")).v("#installPackage called with an undefined installation type. Returning undefined descriptor. Raw request descriptor: %s", jkwVar);
                return mgb.I(jks.a);
            }
            ((lpe) ((lpe) a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "installPackageInternal", 380, "DefaultLanguagePackManagerImpl.java")).v("#installPackage called for a system partition LP. This makes no sense and is a noop: and LP will remain installed if it exists. Raw request descriptor: %s", jkwVar);
            return mgb.I(jkwVar);
        }
        if (z) {
            if (optional2.isPresent()) {
                h = this.f.n(jkwVar, (jkr) optional.get(), optional2);
            } else {
                h = this.f.n(jkwVar, (jkr) optional.get(), Optional.empty());
            }
        } else {
            h = this.f.h(jkwVar);
        }
        return knj.C(h, new jmj(this, 7), this.b);
    }

    private final man k(man manVar, man manVar2, man manVar3) {
        return knj.L(manVar, manVar2, manVar3).m(new jmh(manVar, manVar2, manVar3, 2), this.b);
    }

    @Override // defpackage.jkp
    public final man a() {
        return kxc.d(c()).f(new jmf(this, 2), this.b).e(new kza() { // from class: jml
            @Override // defpackage.kza
            public final Object a(Object obj) {
                return ((lhz) obj).w();
            }
        }, this.b);
    }

    @Override // defpackage.jkp
    public final /* synthetic */ man b(Object obj) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "deletePackage", 412, "DefaultLanguagePackManagerImpl.java")).s("#deletePackage");
        this.d.a(jjc.e);
        jkw jkwVar = (jkw) obj;
        int i = jkwVar.h - 1;
        if (i != 1) {
            if (i != 2) {
                ((lpe) ((lpe) lphVar.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "deletePackage", 452, "DefaultLanguagePackManagerImpl.java")).v("#deletePackage called with an undefined installation type. Returning undefined descriptor. Raw request descriptor: %s", obj);
                return mgb.I(jks.a);
            }
            ((lpe) ((lpe) lphVar.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "deletePackage", 424, "DefaultLanguagePackManagerImpl.java")).v("#deletePackage called for a system partition LP. This makes no sense and is a noop: and LP will remain installed if it exists. Raw request descriptor: %s", obj);
            return mgb.I(obj);
        }
        return knj.C(this.f.b(jkwVar), new jmj(this, 2), this.b);
    }

    @Override // defpackage.jkp
    public final man c() {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "getAvailablePackages", 75, "DefaultLanguagePackManagerImpl.java")).s("#getAvailablePackages");
        this.d.a(jjc.a);
        man c = this.f.c();
        man c2 = this.e.c();
        Optional map = this.g.map(new jmi(0));
        int i = lgq.d;
        return knj.C(k(c, c2, (man) map.orElse(mgb.I(lmc.a))), new jmj(this, 0), this.b);
    }

    @Override // defpackage.jkp
    public final man d() {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "getInstalledPackages", 97, "DefaultLanguagePackManagerImpl.java")).s("#getInstalledPackages");
        this.d.a(jjc.b);
        man d = this.f.d();
        man d2 = this.e.d();
        Optional map = this.g.map(new jmi(1));
        int i = lgq.d;
        return knj.C(k(d, d2, (man) map.orElse(mgb.I(lmc.a))), new jmj(this, 1), this.b);
    }

    @Override // defpackage.jkp
    public final /* synthetic */ man e(Object obj) {
        man I;
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "getPackage", 461, "DefaultLanguagePackManagerImpl.java")).s("#getPackage");
        this.d.a(jjc.f);
        jkw jkwVar = (jkw) obj;
        int i = jkwVar.h - 1;
        if (i != 1) {
            if (i != 2) {
                ((lpe) ((lpe) lphVar.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "getPackage", 491, "DefaultLanguagePackManagerImpl.java")).v("#getPackage called with an undefined installation type. Returning unpopulated LanguagePackPackage. Raw request descriptor: %s", obj);
                kyi kyiVar = kyi.a;
                return mgb.I(new jla(jkwVar, kyiVar, kyiVar));
            }
            joc jocVar = this.e;
            ((lpe) ((lpe) joc.a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "getPackage", 207, "SystemImageLanguagePackSourceImpl.java")).s("#getPackage");
            jocVar.c.a(jjc.C);
            if (jkwVar.h == 3) {
                kzi kziVar = jkwVar.g;
                if (kziVar.e()) {
                    I = mgb.I(jla.a(jkwVar, ((jku) kziVar.b()).a));
                    jocVar.c.a(jjc.D);
                    return knj.C(I, new jmj(this, 6), this.b);
                }
            }
            ((lpe) ((lpe) joc.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "getPackage", 211, "SystemImageLanguagePackSourceImpl.java")).v("#getPackage was called on a descriptor that was invalid for system partition LanguagePacks. Call this method only on descriptors returned from #getAvailablePackages() or #getInstalledPackages(): %s.", obj);
            kyi kyiVar2 = kyi.a;
            I = mgb.I(new jla(jkwVar, kyiVar2, kyiVar2));
            return knj.C(I, new jmj(this, 6), this.b);
        }
        return knj.C(this.f.e(jkwVar), new jmj(this, 5), this.b);
    }

    @Override // defpackage.jkp
    public final man f() {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "getRequestedPackages", 120, "DefaultLanguagePackManagerImpl.java")).s("#getRequestedPackages");
        this.d.a(jjc.c);
        man f = this.f.f();
        man f2 = this.e.f();
        Optional map = this.g.map(new jmi(2));
        int i = lgq.d;
        return knj.C(k(f, f2, (man) map.orElse(mgb.I(lmc.a))), new jmj(this, 4), this.b);
    }

    @Override // defpackage.jkp
    public final man g() {
        final man d = d();
        final man f = f();
        man c = c();
        man D = knj.D(d, new jmf(this, 0), this.b);
        man n = knj.L(d, f).n(new lzb() { // from class: jmg
            @Override // defpackage.lzb
            public final man a() {
                lgq lgqVar = (lgq) mgb.P(f);
                lhx lhxVar = new lhx();
                lhxVar.i((lgq) mgb.P(d));
                lhxVar.i(lgqVar);
                lhz f2 = lhxVar.f();
                jmn jmnVar = jmn.this;
                return knj.D(jmnVar.c.d(f2), new jmf(lgqVar, 1), jmnVar.b);
            }
        }, this.b);
        man m = knj.L(d, f, c).m(new jmh(d, f, c, 1), this.b);
        return knj.L(D, n, m).m(new jmh(D, n, m, 0), this.b);
    }

    @Override // defpackage.jkp
    public final /* bridge */ /* synthetic */ man h(Object obj) {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "installPackage", 333, "DefaultLanguagePackManagerImpl.java")).s("#installPackage");
        this.d.a(jjc.d);
        return j((jkw) obj, false, Optional.empty(), Optional.empty());
    }

    @Override // defpackage.jkz
    public final man i(jkw jkwVar, jkr jkrVar, Optional optional) {
        if (optional.isEmpty()) {
            ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "installPackageWithForeground", 342, "DefaultLanguagePackManagerImpl.java")).s("#installPackageWithForegroundService");
            this.d.a(jjc.d);
            return j(jkwVar, true, Optional.of(jkrVar), Optional.empty());
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "installPackageWithForegroundCallback", 359, "DefaultLanguagePackManagerImpl.java")).s("#installPackageWithForegroundCallbackService");
        this.d.a(jjc.d);
        return j(jkwVar, true, Optional.of(jkrVar), optional);
    }
}
