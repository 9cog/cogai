package defpackage;
/* compiled from: PG */
/* renamed from: mso  reason: default package */
/* loaded from: classes.dex */
public enum mso implements mob {
    REQUIRES_UNSPECIFIED(0),
    REQUIRES_ACTIVATION_ID(1),
    REQUIRES_ORIGIN_PRODUCT_ID(2);
    
    private final int e;

    mso(int i) {
        this.e = i;
    }

    public static mso b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return REQUIRES_ORIGIN_PRODUCT_ID;
            }
            return REQUIRES_ACTIVATION_ID;
        }
        return REQUIRES_UNSPECIFIED;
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
