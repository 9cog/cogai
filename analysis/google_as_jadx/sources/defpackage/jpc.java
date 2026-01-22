package defpackage;
/* compiled from: PG */
/* renamed from: jpc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jpc implements lzc {
    public final /* synthetic */ jpm a;
    public final /* synthetic */ jkw b;
    private final /* synthetic */ int c;

    public /* synthetic */ jpc(jpm jpmVar, jkw jkwVar, int i) {
        this.c = i;
        this.a = jpmVar;
        this.b = jkwVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        String str;
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Void r12 = (Void) obj;
                    return this.a.h.a(this.b);
                }
                Void r122 = (Void) obj;
                jkw jkwVar = this.b;
                String a = jor.a(jkwVar.a.toLanguageTag(), jkwVar.b);
                ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "getFileGroupStatus", 418, "ZipfileLanguagePackPopulator.java")).v("MDD.getFileGroup(%s)", a);
                hwb hwbVar = (hwb) this.a.b.f.a();
                hva hvaVar = new hva(null);
                hvaVar.a(false);
                hvaVar.e = true;
                hvaVar.f = (byte) (hvaVar.f | 2);
                if (a != null) {
                    hvaVar.a = a;
                    hvaVar.a(true);
                    if (hvaVar.f == 3 && (str = hvaVar.a) != null) {
                        return hwbVar.e(new hvb(str, hvaVar.b, hvaVar.c, hvaVar.d, hvaVar.e));
                    }
                    StringBuilder sb = new StringBuilder();
                    if (hvaVar.a == null) {
                        sb.append(" groupName");
                    }
                    if ((hvaVar.f & 1) == 0) {
                        sb.append(" preserveZipDirectories");
                    }
                    if ((hvaVar.f & 2) == 0) {
                        sb.append(" verifyIsolatedStructure");
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                }
                throw new NullPointerException("Null groupName");
            }
            Void r123 = (Void) obj;
            jkw jkwVar2 = this.b;
            String a2 = jor.a(jkwVar2.a.toLanguageTag(), jkwVar2.b);
            hxk a3 = hxl.a();
            a3.b(a2);
            hxl a4 = a3.a();
            ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator", "deleteLanguagePack", 409, "ZipfileLanguagePackPopulator.java")).v("MDD.removeFileGroup(%s)", a2);
            return ((hwb) this.a.b.f.a()).g(a4);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        jkw jkwVar3 = this.b;
        if (booleanValue) {
            ((lpe) ((lpe) jpm.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "deletePackage", 284, "ZipfileLanguagePackSourceImpl.java")).v("Zipfile LP successfully removed from MDD: %s", jkwVar3);
        } else {
            ((lpe) ((lpe) jpm.a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackSourceImpl", "deletePackage", 286, "ZipfileLanguagePackSourceImpl.java")).v("Zipfile LP not successfully removed from MDD. Did FileGroup exist? Descriptor: %s", jkwVar3);
        }
        return this.a.b.b();
    }
}
