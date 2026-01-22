package defpackage;
/* compiled from: PG */
/* renamed from: lvt  reason: default package */
/* loaded from: classes.dex */
public enum lvt implements mob {
    UNKNOWN(0),
    STREAM_ERROR_SENT(1),
    STREAM_COMPLETED_SENT(2),
    STREAM_ERROR_RECEIVED(3),
    STREAM_COMPLETED_RECEIVED(4);
    
    public final int f;

    lvt(int i) {
        this.f = i;
    }

    public static lvt b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return STREAM_COMPLETED_RECEIVED;
                    }
                    return STREAM_ERROR_RECEIVED;
                }
                return STREAM_COMPLETED_SENT;
            }
            return STREAM_ERROR_SENT;
        }
        return UNKNOWN;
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
