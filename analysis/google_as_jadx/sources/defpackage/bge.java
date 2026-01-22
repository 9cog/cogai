package defpackage;
/* compiled from: PG */
/* renamed from: bge  reason: default package */
/* loaded from: classes.dex */
public enum bge implements mob {
    UNKNOWN_PROMOTER_STATE(0),
    APP_PRESENT(1),
    APP_PROMOTED(2),
    APP_NOT_PROMOTED(3);
    
    public final int e;

    bge(int i) {
        this.e = i;
    }

    public static bge b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return APP_NOT_PROMOTED;
                }
                return APP_PROMOTED;
            }
            return APP_PRESENT;
        }
        return UNKNOWN_PROMOTER_STATE;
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
