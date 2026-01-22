package defpackage;

import j$.util.Optional;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: gzc  reason: default package */
/* loaded from: classes.dex */
public final class gzc {
    public static final lph a = flh.a;
    public final edg b;
    public final las c;
    private lgy d;
    private lfz e;

    public gzc(edg edgVar) {
        this.b = edgVar;
        lap lapVar = new lap();
        lapVar.e(10L, TimeUnit.MINUTES);
        this.c = lapVar.i(new pac(this, null));
    }

    public final mfq a() {
        try {
            return (mfq) this.c.b(this);
        } catch (Exception e) {
            ((lpe) ((lpe) ((lpe) a.h()).i(e)).j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/common/ModelReaderWrapper", "getRulesFromCache", 'm', "ModelReaderWrapper.java")).s("Failed to refresh ViewSemantics rules cache");
            return b();
        }
    }

    public final mfq b() {
        edg edgVar = this.b;
        hgz.at(edgVar);
        Object obj = ((gvx) edgVar.b()).a;
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/common/ModelReaderWrapper", "readRules", 85, "ModelReaderWrapper.java")).s("Read ViewSemantics rules");
        lgu lguVar = new lgu();
        this.e = new lfz();
        mfq mfqVar = (mfq) obj;
        for (mfp mfpVar : mfqVar.b) {
            String str = mfpVar.d;
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/common/ModelReaderWrapper", "readRules", 91, "ModelReaderWrapper.java")).v("Process rules for [%s]", str);
            lguVar.h(str, mfpVar);
            for (mfc mfcVar : mfpVar.c) {
                this.e.z(str, mfcVar.c);
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/common/ModelReaderWrapper", "readRules", 95, "ModelReaderWrapper.java")).G("Adding rules for [%s], %s", str, mfcVar.c);
            }
        }
        this.d = lguVar.b();
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/common/ModelReaderWrapper", "readRules", 100, "ModelReaderWrapper.java")).s("Processed ViewSemantics rules successfully");
        return mfqVar;
    }

    public final Optional c(String str, String str2) {
        a();
        mfp mfpVar = (mfp) this.d.get(str);
        if (mfpVar != null && this.e.w(str, str2)) {
            return Optional.of(mfpVar);
        }
        return Optional.empty();
    }

    public final List d() {
        return a().b;
    }
}
