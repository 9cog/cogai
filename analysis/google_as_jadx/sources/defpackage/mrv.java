package defpackage;
/* compiled from: PG */
/* renamed from: mrv  reason: default package */
/* loaded from: classes.dex */
public enum mrv implements mob {
    CANDIDATE_STATUS_UNKNOWN(0),
    OBSERVED(1),
    OBSERVED_DARK_LAUNCH(2),
    DISPLAYED(3),
    ACCEPTED(4),
    REJECTED(5);
    
    public final int g;

    mrv(int i) {
        this.g = i;
    }

    public static mrv b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return null;
                            }
                            return REJECTED;
                        }
                        return ACCEPTED;
                    }
                    return DISPLAYED;
                }
                return OBSERVED_DARK_LAUNCH;
            }
            return OBSERVED;
        }
        return CANDIDATE_STATUS_UNKNOWN;
    }

    @Override // defpackage.mob
    public final int a() {
        return this.g;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.g);
    }
}
