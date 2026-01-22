package defpackage;

import android.content.Context;
import j$.util.Optional;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: grj  reason: default package */
/* loaded from: classes.dex */
public final class grj implements grk {
    private static final lph d = fmf.a;
    public final AtomicReference a = new AtomicReference(Optional.empty());
    public final AtomicReference b = new AtomicReference(Optional.empty());
    public final AtomicReference c = new AtomicReference(Optional.empty());
    private final efw e;
    private final Context f;

    public grj(efw efwVar, Context context) {
        this.e = efwVar;
        this.f = context;
    }

    private static void b(String str) {
        ((lpe) d.l().j("com/google/android/apps/miphone/aiai/textclassifier/tclib/impl/BundledModelOptionsProvider", "printFailureMessage", 164, "BundledModelOptionsProvider.java")).v("[BundledModelOptionsProvider]: setBackupModels: Failed in setting %s.", str);
    }

    private static void c(String str) {
        ((lpe) d.l().j("com/google/android/apps/miphone/aiai/textclassifier/tclib/impl/BundledModelOptionsProvider", "printSetUpMessage", 159, "BundledModelOptionsProvider.java")).v("[BundledModelOptionsProvider]: setBackupModels: Setting %s.", str);
    }

    @Override // defpackage.grk
    public final mkr a() {
        String str;
        if (((Optional) this.a.get()).isEmpty()) {
            c("annotatorStaticModelProvider");
            boolean equals = this.e.b().a.equals("en");
            ((lpe) d.l().j("com/google/android/apps/miphone/aiai/textclassifier/tclib/impl/BundledModelOptionsProvider", "setBackupModels", 99, "BundledModelOptionsProvider.java")).v("Language is en: %s", Boolean.valueOf(equals));
            if (true != equals) {
                str = "/etc/textclassifier/textclassifier.universal.model";
            } else {
                str = "/etc/textclassifier/textclassifier.en.model";
            }
            try {
                this.a.set(Optional.of(mju.b(gpd.b("textclassifier/annotator.universal.model", str, this.f))));
            } catch (IOException unused) {
                this.a.set(Optional.of(new mju(null)));
                b("annotatorStaticModelProvider");
            }
        }
        if (((Optional) this.b.get()).isEmpty()) {
            c("actionsStaticModelProvider");
            try {
                this.b.set(Optional.of(mju.b(gpd.b("textclassifier/actions_suggestions.universal.model", "/etc/textclassifier/actions_suggestions.universal.model", this.f))));
            } catch (IOException unused2) {
                this.b.set(Optional.of(new mju(null)));
                b("actionsStaticModelProvider");
            }
        }
        if (((Optional) this.c.get()).isEmpty()) {
            c("langIdStaticModelProvider");
            try {
                this.c.set(Optional.of(mju.b(gpd.b("textclassifier/lang_id.model", "/etc/textclassifier/lang_id.model", this.f))));
            } catch (IOException unused3) {
                this.c.set(Optional.of(new mju(null)));
                b("langIdStaticModelProvider");
            }
        }
        AtomicReference atomicReference = this.a;
        mkp a = mkr.a();
        a.d((mju) ((Optional) atomicReference.get()).get());
        a.f((mju) ((Optional) this.c.get()).get());
        a.c((mju) ((Optional) this.b.get()).get());
        a.e();
        a.a = new mjv();
        return a.a();
    }
}
