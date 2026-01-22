package defpackage;
/* compiled from: PG */
/* renamed from: aax  reason: default package */
/* loaded from: classes.dex */
public enum aax {
    ON_CREATE,
    ON_START,
    ON_RESUME,
    ON_PAUSE,
    ON_STOP,
    ON_DESTROY,
    ON_ANY;
    
    public static final aaw Companion = new aaw();

    public final aay a() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                return aay.DESTROYED;
                            }
                            toString();
                            throw new IllegalArgumentException(toString().concat(" has no target state"));
                        }
                    }
                } else {
                    return aay.RESUMED;
                }
            }
            return aay.STARTED;
        }
        return aay.CREATED;
    }
}
