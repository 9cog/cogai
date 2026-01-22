package defpackage;
/* compiled from: PG */
/* renamed from: nav  reason: default package */
/* loaded from: classes.dex */
public enum nav implements mob {
    STOP_TYPE_UNKNOWN(0),
    STOP_TYPE_IMMEDIATE(1),
    STOP_TYPE_DEFERRED(2),
    STOP_TYPE_FORCED(3),
    STOP_TYPE_TIMEOUT(4);
    
    public final int f;

    nav(int i) {
        this.f = i;
    }

    public static nav b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return STOP_TYPE_TIMEOUT;
                    }
                    return STOP_TYPE_FORCED;
                }
                return STOP_TYPE_DEFERRED;
            }
            return STOP_TYPE_IMMEDIATE;
        }
        return STOP_TYPE_UNKNOWN;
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
