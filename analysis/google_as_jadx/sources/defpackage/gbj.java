package defpackage;
/* compiled from: PG */
/* renamed from: gbj  reason: default package */
/* loaded from: classes.dex */
public enum gbj implements mob {
    SUPPORT_ALL(0),
    DROPDOWN_ONLY(1),
    KEYBOARD_ONLY(2),
    NONE(3);
    
    public final int e;

    gbj(int i) {
        this.e = i;
    }

    public static gbj b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return NONE;
                }
                return KEYBOARD_ONLY;
            }
            return DROPDOWN_ONLY;
        }
        return SUPPORT_ALL;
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
