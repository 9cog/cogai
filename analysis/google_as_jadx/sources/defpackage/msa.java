package defpackage;
/* compiled from: PG */
/* renamed from: msa  reason: default package */
/* loaded from: classes.dex */
public enum msa implements mob {
    DOWNLOAD_STOP_REASON_UNSPECIFIED(0),
    CANCELLATION(1),
    JOB_STOPPED(2),
    PARAMETERS_CHANGED(3),
    PREEMPTED(4);
    
    public final int f;

    msa(int i) {
        this.f = i;
    }

    public static msa b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return PREEMPTED;
                    }
                    return PARAMETERS_CHANGED;
                }
                return JOB_STOPPED;
            }
            return CANCELLATION;
        }
        return DOWNLOAD_STOP_REASON_UNSPECIFIED;
    }

    @Override // defpackage.mob
    public final int a() {
        return this.f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f);
    }
}
