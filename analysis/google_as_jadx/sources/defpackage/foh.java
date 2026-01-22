package defpackage;
/* compiled from: PG */
/* renamed from: foh  reason: default package */
/* loaded from: classes.dex */
public enum foh implements mob {
    OP_UNKNOWN(0),
    RETRIEVE_SMART_ACTIONS(1),
    REQUEST_SMART_ACTIONS(2),
    WAIT_FOR_SMART_ACTIONS(3);
    
    public final int e;

    foh(int i) {
        this.e = i;
    }

    public static foh b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return WAIT_FOR_SMART_ACTIONS;
                }
                return REQUEST_SMART_ACTIONS;
            }
            return RETRIEVE_SMART_ACTIONS;
        }
        return OP_UNKNOWN;
    }

    @Override // defpackage.mob
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.e);
    }
}
