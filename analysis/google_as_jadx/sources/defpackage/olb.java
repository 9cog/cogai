package defpackage;
/* compiled from: PG */
/* renamed from: olb  reason: default package */
/* loaded from: classes.dex */
public final class olb {
    public static final orr a = new orr("REMOVED_TASK");
    public static final orr b = new orr("CLOSED_EMPTY");

    public static final long a(long j) {
        if (j <= 0) {
            return 0L;
        }
        if (j >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j * 1000000;
    }
}
