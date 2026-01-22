package defpackage;
/* compiled from: PG */
/* renamed from: joc  reason: default package */
/* loaded from: classes.dex */
public final class joc implements jlw {
    public static final lph a = lph.o("SystemLPSourceImpl");
    public final lgq b;
    public final jir c;
    private final maq d;
    private final maq e;

    public joc(lgq lgqVar, jir jirVar, maq maqVar, maq maqVar2) {
        this.b = lgqVar;
        this.c = jirVar;
        this.d = maqVar;
        this.e = maqVar2;
    }

    @Override // defpackage.jkq
    public final man c() {
        ((lpe) ((lpe) a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "getAvailablePackages", 66, "SystemImageLanguagePackSourceImpl.java")).s("#getAvailablePackages: Note there is not reason to call this method, as getInstalledPackages() returns the same LanguagePacks for this impl.");
        this.c.a(jjc.y);
        return knj.F(new jnx(this), this.e).e(new jnz(this, 2), this.d);
    }

    @Override // defpackage.jkq
    public final man d() {
        ((lpe) ((lpe) a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "getInstalledPackages", 81, "SystemImageLanguagePackSourceImpl.java")).s("#getInstalledPackages");
        this.c.a(jjc.A);
        return knj.F(new jnx(this), this.e).e(new jnz(this, 0), this.d);
    }

    @Override // defpackage.jkq
    public final man f() {
        ((lpe) ((lpe) a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "getRequestedPackages", 155, "SystemImageLanguagePackSourceImpl.java")).s("#getRequestedPackages: There is not reason to call this method, as the result is always empty.");
        int i = lgq.d;
        return mgb.I(lmc.a);
    }
}
