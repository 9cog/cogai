package defpackage;

import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: onb  reason: default package */
/* loaded from: classes.dex */
public final class onb {
    public static final oqs s = new oqs(-1, null, null, 0);
    public static final int a = okl.B("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);
    public static final int b = okl.B("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);
    public static final orr c = new orr("BUFFERED");
    public static final orr d = new orr("SHOULD_BUFFER");
    public static final orr e = new orr("S_RESUMING_BY_RCV");
    public static final orr f = new orr("RESUMING_BY_EB");
    public static final orr g = new orr("POISONED");
    public static final orr h = new orr("DONE_RCV");
    public static final orr i = new orr("INTERRUPTED_SEND");
    public static final orr j = new orr("INTERRUPTED_RCV");
    public static final orr k = new orr("CHANNEL_CLOSED");
    public static final orr l = new orr("SUSPEND");
    public static final orr m = new orr("SUSPEND_NO_WAITER");
    public static final orr n = new orr("FAILED");
    public static final orr o = new orr("NO_RECEIVE_RESULT");
    public static final orr p = new orr("CLOSE_HANDLER_CLOSED");
    public static final orr q = new orr("CLOSE_HANDLER_INVOKED");
    public static final orr r = new orr("NO_CLOSE_CAUSE");

    public static final long a(long j2, boolean z) {
        long j3;
        if (true != z) {
            j3 = 0;
        } else {
            j3 = 4611686018427387904L;
        }
        return j3 + j2;
    }

    public static final long b(long j2, int i2) {
        return (i2 << 60) + j2;
    }

    public static final boolean c(CancellableContinuationImpl cancellableContinuationImpl, Object obj) {
        if (cancellableContinuationImpl.E(obj) != null) {
            cancellableContinuationImpl.B();
            return true;
        }
        return false;
    }
}
