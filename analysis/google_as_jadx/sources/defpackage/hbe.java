package defpackage;

import j$.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hbe  reason: default package */
/* loaded from: classes.dex */
public final class hbe implements hbb {
    private final Optional a;
    private final hdy b;
    private final String c;
    private final Set d;

    public hbe(Optional optional) {
        ogo.e(optional, "interestsModelConfigReaderOptional");
        this.a = optional;
        this.b = (hdy) ogy.e(optional);
        this.c = "InterestsModel";
        this.d = obr.y(brm.PIPELINE_SETUP_INTERESTS_MODEL_SENSING_LISTENER);
    }

    @Override // defpackage.hbb
    public final String a() {
        return this.c;
    }

    @Override // defpackage.hbb
    public final Set b() {
        return this.d;
    }

    @Override // defpackage.hbb
    public final boolean c(hdy hdyVar) {
        hdy hdyVar2;
        fks fksVar;
        ogo.e(hdyVar, "configReader");
        if (!((hba) hdyVar.f()).d.contains(this.c) && (hdyVar2 = this.b) != null && (fksVar = (fks) hdyVar2.f()) != null) {
            if (!fksVar.b()) {
                ((lpe) ((lpe) fks.a.l().g(10, TimeUnit.MINUTES)).j("com/google/android/apps/miphone/aiai/interestsmodel/config/InterestsModelConfig", "isEnabled", 23, "InterestsModelConfig.java")).s("InterestsModel is disabled");
            }
            if (fksVar.b()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
