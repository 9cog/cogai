package defpackage;
/* compiled from: PG */
/* renamed from: mfe  reason: default package */
/* loaded from: classes.dex */
public enum mfe implements mob {
    UNKNOWN_ACTIVITY(0),
    CONVERSATION_VIEW(1),
    CONVERSATION_LIST(2),
    COMMENT_STREAM(3);
    
    private final int f;

    mfe(int i) {
        this.f = i;
    }

    public static mfe b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return COMMENT_STREAM;
                }
                return CONVERSATION_LIST;
            }
            return CONVERSATION_VIEW;
        }
        return UNKNOWN_ACTIVITY;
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
