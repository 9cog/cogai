package defpackage;
/* compiled from: PG */
/* renamed from: jnl  reason: default package */
/* loaded from: classes.dex */
public enum jnl implements mob {
    SETTING_UNSPECIFIED(0),
    MANUAL_UPDATES_ONLY(1),
    WIFI_ONLY(2),
    WIFI_AND_CELLULAR(3);
    
    public final int e;

    jnl(int i) {
        this.e = i;
    }

    public static jnl b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return WIFI_AND_CELLULAR;
                }
                return WIFI_ONLY;
            }
            return MANUAL_UPDATES_ONLY;
        }
        return SETTING_UNSPECIFIED;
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
