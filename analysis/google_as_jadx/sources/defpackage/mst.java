package defpackage;
/* compiled from: PG */
/* renamed from: mst  reason: default package */
/* loaded from: classes.dex */
public enum mst implements mob {
    STREAM_STATUS_UNKNOWN(0),
    STREAM_STATUS_STREAM_ERROR_SENT(1),
    STREAM_STATUS_STREAM_COMPLETED_SENT(2),
    STREAM_STATUS_STREAM_ERROR_RECEIVED(3),
    STREAM_STATUS_STREAM_COMPLETED_RECEIVED(4);
    
    public final int f;

    mst(int i) {
        this.f = i;
    }

    public static mst b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return STREAM_STATUS_STREAM_COMPLETED_RECEIVED;
                    }
                    return STREAM_STATUS_STREAM_ERROR_RECEIVED;
                }
                return STREAM_STATUS_STREAM_COMPLETED_SENT;
            }
            return STREAM_STATUS_STREAM_ERROR_SENT;
        }
        return STREAM_STATUS_UNKNOWN;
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
