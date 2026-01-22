package defpackage;
/* compiled from: PG */
/* renamed from: jtc  reason: default package */
/* loaded from: classes.dex */
public enum jtc implements mob {
    PRIVILEGED_FEATURE_UNSPECIFIED(0),
    PRIVILEGED_FEATURE_S3_DIARIZATION(1),
    PRIVILEGED_FEATURE_PER_APP_CONCURRENCY(2),
    PRIVILEGED_FEATURE_AICORE_ALWAYS_FALLBACK(3),
    UNRECOGNIZED(-1);
    
    private final int g;

    jtc(int i) {
        this.g = i;
    }

    @Override // defpackage.mob
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.g;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(a());
    }
}
