package defpackage;
/* compiled from: PG */
/* renamed from: bgg  reason: default package */
/* loaded from: classes.dex */
public enum bgg implements mob {
    UNKNOWN(0),
    HOME(1),
    OVERVIEW(2),
    HOTSEAT(3);
    
    public final int e;

    bgg(int i) {
        this.e = i;
    }

    public static bgg b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return HOTSEAT;
                }
                return OVERVIEW;
            }
            return HOME;
        }
        return UNKNOWN;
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
