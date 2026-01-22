package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: jpb  reason: default package */
/* loaded from: classes.dex */
public final class jpb implements huy {
    public static final lph a = lph.o("ZipLPPopulator");
    public final obt b;
    public final jlv c;
    public final jky d;
    public final maq e;
    public final nco f;
    private final nco g;
    private final Context h;

    public jpb(nco ncoVar, obt obtVar, jlv jlvVar, jky jkyVar, Context context, maq maqVar, nco ncoVar2) {
        this.g = ncoVar;
        this.b = obtVar;
        this.c = jlvVar;
        this.d = jkyVar;
        this.h = context;
        this.e = maqVar;
        this.f = ncoVar2;
    }

    public static String c(jkw jkwVar) {
        return jor.a(jkwVar.a.toLanguageTag(), jkwVar.b);
    }

    @Override // defpackage.huy
    public final man a() {
        lph lphVar = a;
        ((lpe) ((lpe) ((lpe) lphVar.f()).k(lpd.MEDIUM)).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "refreshFileGroups", 109, "ZipfileLanguagePackPopulator.java")).s("#scheduleLanguagePackDeletion");
        if (!hsw.a(this.h)) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "refreshFileGroups", 112, "ZipfileLanguagePackPopulator.java")).s("Skipping ZipfileLanguagePack #refreshFileGroups because of direct boot mode.");
            return mai.a;
        }
        man b = b();
        knj.E(b, new joy(this, 1), this.e);
        return b;
    }

    public final man b() {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "addNewFileGroups", 147, "ZipfileLanguagePackPopulator.java")).s("#addNewFileGroups");
        return kxc.d(((jop) this.g.a()).a()).f(new jov(this, 0), this.e).f(new jov(this, 2), this.e);
    }

    public final void d() {
        kxc.d(((jop) this.g.a()).b()).f(new jov(this, 3), this.e).f(new jov(this, 1), this.e).g(new jpa(), this.e);
    }
}
