package defpackage;

import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib;
import j$.util.Objects;
import j$.util.Optional;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: gqp  reason: default package */
/* loaded from: classes.dex */
public final class gqp implements gqf {
    public static final lph a = fmf.a;
    public grk b;
    public efw c;
    public final gpf d;
    public final gqi e;
    private Optional f;
    private mar g;
    private final hdy h;
    private final iwp i;
    private final gqr j;

    public gqp(gpf gpfVar, hdy hdyVar, gqi gqiVar, iwp iwpVar, gqr gqrVar) {
        this.d = gpfVar;
        this.h = hdyVar;
        this.e = gqiVar;
        this.i = iwpVar;
        this.j = gqrVar;
    }

    private final void f(gqh gqhVar) {
        int a2 = gqg.a(gqhVar, (gnm) this.h.f());
        String e = gqg.e(gqhVar);
        String c = gqg.c(gqg.b(gqhVar, a2, (gnm) this.h.f(), this.c.b().a), gqhVar, this.c);
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "getExistingModelPath", 263, "TcLibModelManagerImpl.java")).s("[TcLibModelManagerImpl]: getExistingModelPath: Trying to load model file from memory.");
        mgb.Q(maf.q(this.d.b(e, c)), new gqn(this, gqhVar), this.g);
    }

    private final void g(final String str, AtomicReference atomicReference) {
        mig migVar = (mig) Objects.requireNonNull(mig.a(gpd.a(str)));
        if (((Optional) atomicReference.get()).isPresent()) {
            ((mju) ((Optional) atomicReference.get()).get()).c(migVar);
        } else {
            atomicReference.set(Optional.of(mju.b(migVar)));
        }
        Optional optional = this.f;
        if (optional != null && optional.isPresent()) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "updateModelsInTextClassifierLib", 433, "TcLibModelManagerImpl.java")).v("[TcLibModelManagerImpl]: updateModelsInTextClassifierLib: Updating model from path: %s.", str);
            ((TextClassifierLib) this.f.get()).g().c(new Runnable() { // from class: gqm
                @Override // java.lang.Runnable
                public final void run() {
                    ((lpe) ((lpe) gqp.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "updateModelsInTextClassifierLib", 439, "TcLibModelManagerImpl.java")).v("[TcLibModelManagerImpl]: updateModelsInTextClassifierLib: Done executing updateModels() from path: %s.", str);
                }
            }, this.g);
        }
    }

    @Override // defpackage.gqf
    public final void a(Optional optional, grk grkVar, efw efwVar, mar marVar) {
        this.c = efwVar;
        this.g = marVar;
        if (optional != null && optional.isPresent()) {
            this.f = optional;
        }
        if (grkVar != null) {
            this.b = grkVar;
        }
        this.j.a(marVar);
        f(gqh.ANNOTATOR);
        f(gqh.ACTIONS);
        f(gqh.LANGID);
        this.c.c(new efv() { // from class: gql
            @Override // defpackage.efv
            public final void a(efu efuVar) {
                ((lpe) gqp.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "setDownloadTriggeringByLocale", 115, "TcLibModelManagerImpl.java")).s("[TcLibModelManagerImpl]: setDownloadTriggeringByLocale: Locale changed, triggering TCLib models download.");
                gqp gqpVar = gqp.this;
                gqpVar.b(gqh.ANNOTATOR, true);
                gqpVar.b(gqh.ACTIONS, true);
            }

            @Override // defpackage.efv
            public final /* synthetic */ void b() {
            }
        });
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "setDownloadTriggeringByModelVersion", 128, "TcLibModelManagerImpl.java")).s("[TcLibModelManagerImpl]: setDownloadTriggeringByModelVersion: Setting listener for models versions change.");
        this.h.g(new hel() { // from class: gqj
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                gnm gnmVar = (gnm) obj;
                gnm gnmVar2 = (gnm) obj2;
                int i = gnmVar2.x;
                int i2 = gnmVar.x;
                gqp gqpVar = gqp.this;
                if (i != i2) {
                    ((lpe) gqp.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "setDownloadTriggeringByModelVersion", 137, "TcLibModelManagerImpl.java")).x("[TcLibModelManagerImpl]: setDownloadTriggeringByModelVersion: Annotator model version number changed, triggering a sync of a new model. Previous model version: %s, new model version: %s.", i, i2);
                    gqpVar.b(gqh.ANNOTATOR, false);
                }
                int i3 = gnmVar2.z;
                int i4 = gnmVar.z;
                if (i3 != i4) {
                    ((lpe) gqp.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "setDownloadTriggeringByModelVersion", 147, "TcLibModelManagerImpl.java")).x("[TcLibModelManagerImpl]:  setDownloadTriggeringByModelVersion: Actions model version number changed, triggering a sync of a new model. Previous manifest version: %s, new model version: %s.", i3, i4);
                    gqpVar.b(gqh.ACTIONS, false);
                }
                int i5 = gnmVar2.B;
                int i6 = gnmVar.B;
                if (i5 != i6) {
                    ((lpe) gqp.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "setDownloadTriggeringByModelVersion", 158, "TcLibModelManagerImpl.java")).x("[TcLibModelManagerImpl]:  setDownloadTriggeringByModelVersion: Lang ID model version number changed, triggering a sync of a new model. Previous model version: %s, new model version: %s.", i5, i6);
                    gqpVar.b(gqh.LANGID, false);
                }
            }
        });
    }

    public final synchronized void b(gqh gqhVar, boolean z) {
        int a2 = gqg.a(gqhVar, (gnm) this.h.f());
        String e = gqg.e(gqhVar);
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "downloadNewModel", 223, "TcLibModelManagerImpl.java")).z("[TcLibModelManagerImpl]: downloadNewModel: Start retrieving TCLib model. Model version: %s, model type: %s.", a2, gqhVar);
        AtomicReference f = gqg.f(gqhVar, this.b);
        String b = this.e.b(gqhVar);
        efw efwVar = this.c;
        ArrayList arrayList = new ArrayList();
        efu b2 = efwVar.b();
        int ordinal = gqhVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    arrayList.add(b2.b());
                }
            } else {
                arrayList.add(b2.b());
                arrayList.add(b2.a);
                arrayList.add("default");
            }
        } else {
            arrayList.add(b2.a);
            arrayList.add("universal");
        }
        c(lgq.j(arrayList), 0, a2, e, f, b, z, gqhVar);
    }

    public final void c(lgq lgqVar, int i, int i2, final String str, final AtomicReference atomicReference, final String str2, final boolean z, gqh gqhVar) {
        if (i >= lgqVar.size()) {
            return;
        }
        String str3 = (String) lgqVar.get(i);
        final String b = gqg.b(gqhVar, i2, (gnm) this.h.f(), str3);
        final String c = gqg.c(b, gqhVar, this.c);
        this.i.c(str);
        gpf gpfVar = this.d;
        int a2 = this.e.a(i2, str3);
        imc j = imd.j();
        j.a = b;
        j.b = "zip";
        mgb.Q(lys.h(maf.q(gpfVar.a(a2, str, j.a())), new lzc() { // from class: gqk
            @Override // defpackage.lzc
            public final man a(Object obj) {
                gpe gpeVar = (gpe) obj;
                if (gpeVar != null && (!gpeVar.a.isEmpty() || gpeVar.b)) {
                    if (gpeVar.a.isPresent()) {
                        String str4 = c;
                        String str5 = b;
                        gqp gqpVar = gqp.this;
                        ((lpe) ((lpe) gqp.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "downloadNewModelRecursively", 316, "TcLibModelManagerImpl.java")).v("[TcLibModelManagerImpl]: downloadNewModelRecursively: packSet downloaded successfully: %s", str5);
                        Optional c2 = gqpVar.d.c((inv) gpeVar.a.get(), str4);
                        if (c2.isEmpty()) {
                            ((lpe) gqp.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "downloadNewModelRecursively", 324, "TcLibModelManagerImpl.java")).s("[TcLibModelManagerImpl]: downloadNewModelRecursively: failed in retrieving packSet path.");
                            return mgb.G();
                        }
                        boolean z2 = z;
                        String str6 = str2;
                        gqpVar.e((String) c2.get(), atomicReference, str6, z2);
                    }
                    if (gpeVar.b) {
                        ((lpe) gqp.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "downloadNewModelRecursively", 334, "TcLibModelManagerImpl.java")).v("[TcLibModelManagerImpl]: downloadNewModelRecursively: Another download is in progress for superpackName: %s", str);
                    }
                    return mai.a;
                }
                return mgb.G();
            }
        }, this.g), new gqo(this, lgqVar, i, b, z, str2, atomicReference, i2, str, gqhVar), this.g);
    }

    public final void d(String str, AtomicReference atomicReference) {
        try {
            g(str, atomicReference);
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "updateBackupModel", 414, "TcLibModelManagerImpl.java")).v("[TcLibModelManagerImpl]: updateBackupModel: Failed to get AssetFileDescriptor from backup path: %s.", str);
        }
    }

    public final void e(String str, AtomicReference atomicReference, String str2, boolean z) {
        try {
            g(str, atomicReference);
        } catch (IOException unused) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl", "updateModel", 393, "TcLibModelManagerImpl.java")).G("[TcLibModelManagerImpl]: updateModel: Could not load model from: %s, trying from backup file: %s", str, str2);
            if (z) {
                d(str2, atomicReference);
            }
        }
    }
}
