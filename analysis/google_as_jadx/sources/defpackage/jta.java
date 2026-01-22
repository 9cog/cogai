package defpackage;
/* compiled from: PG */
/* renamed from: jta  reason: default package */
/* loaded from: classes.dex */
final class jta implements mog {
    @Override // defpackage.mog
    public final /* bridge */ /* synthetic */ Object a(int i) {
        jtc jtcVar;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        jtcVar = null;
                    } else {
                        jtcVar = jtc.PRIVILEGED_FEATURE_AICORE_ALWAYS_FALLBACK;
                    }
                } else {
                    jtcVar = jtc.PRIVILEGED_FEATURE_PER_APP_CONCURRENCY;
                }
            } else {
                jtcVar = jtc.PRIVILEGED_FEATURE_S3_DIARIZATION;
            }
        } else {
            jtcVar = jtc.PRIVILEGED_FEATURE_UNSPECIFIED;
        }
        if (jtcVar == null) {
            return jtc.UNRECOGNIZED;
        }
        return jtcVar;
    }
}
