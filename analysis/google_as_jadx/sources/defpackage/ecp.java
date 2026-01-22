package defpackage;

import j$.nio.file.Path;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
/* compiled from: PG */
/* renamed from: ecp  reason: default package */
/* loaded from: classes.dex */
public final class ecp extends ecj {
    private static final lph b = flf.a;
    private final ecy c;
    private final String d;
    private final iwp e;
    private final String f;
    private final edf g;
    private int h = -1;
    private final csx i;

    public ecp(ecy ecyVar, String str, edf edfVar, csx csxVar) {
        this.c = ecyVar;
        this.d = ecyVar.e();
        this.f = str;
        this.e = ecyVar.a();
        this.g = edfVar;
        this.i = csxVar;
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [eco, java.lang.Object] */
    @Override // defpackage.ecj
    protected final Object b() {
        int intValue = ((Integer) this.c.f().d(-1)).intValue();
        if (intValue != -1 && !this.c.d(intValue)) {
            inv b2 = this.e.b(this.d);
            if (b2 == null) {
                ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/common/config/FileModelReader", "compute", 82, "FileModelReader.java")).v("Can't load model pack %s; using default", this.d);
                edf edfVar = this.g;
                this.h = edfVar.b;
                return edfVar.a;
            }
            ins insVar = (ins) b2.b.get(this.f);
            if (insVar == null) {
                ((lpe) ((lpe) b.g()).j("com/google/android/apps/miphone/aiai/common/config/FileModelReader", "compute", 89, "FileModelReader.java")).v("Pack dir not found for model pack %s", this.d);
                edf edfVar2 = this.g;
                this.h = edfVar2.b;
                return edfVar2.a;
            }
            File file = new File(insVar.b);
            try {
                ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/common/config/FileModelReader", "compute", 96, "FileModelReader.java")).G("Reloading model for %s:%s", this.d, this.f);
                inc incVar = b2.a;
                if (incVar != null) {
                    this.h = incVar.a();
                    csx csxVar = this.i;
                    return csxVar.b.a(new BufferedInputStream(new FileInputStream(Path.CC.of(file.getPath(), (String) csxVar.a).toFile())));
                }
                throw new ilp("Superpack does not have associated versioned name.");
            } catch (Exception e) {
                ((lpe) ((lpe) ((lpe) b.g()).i(e)).j("com/google/android/apps/miphone/aiai/common/config/FileModelReader", "compute", 105, "FileModelReader.java")).G("Couldn't read model file for %s [%s]", this.f, file);
                this.e.c(this.d);
                edf edfVar3 = this.g;
                this.h = edfVar3.b;
                return edfVar3.a;
            }
        }
        ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/common/config/FileModelReader", "compute", 75, "FileModelReader.java")).t("pendingVersion[%s] is NO_VERSION or isBuiltinModel", intValue);
        edf edfVar4 = this.g;
        this.h = edfVar4.b;
        return edfVar4.a;
    }

    @Override // defpackage.ecw
    public final int f() {
        c();
        return this.h;
    }
}
