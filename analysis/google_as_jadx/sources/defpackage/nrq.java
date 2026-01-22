package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: nrq  reason: default package */
/* loaded from: classes.dex */
final class nrq implements nxv {
    private Method b;
    private Method c;
    private Method d;

    public nrq(Class cls) {
        try {
            this.b = cls.getMethod("now", null);
            this.c = cls.getMethod("getNano", null);
            this.d = cls.getMethod("getEpochSecond", null);
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.nxv
    public final long a() {
        boolean z;
        try {
            Object invoke = this.b.invoke(null, null);
            int intValue = ((Integer) this.c.invoke(invoke, null)).intValue();
            long nanos = TimeUnit.SECONDS.toNanos(((Long) this.d.invoke(invoke, null)).longValue());
            long j = intValue;
            long j2 = nanos + j;
            long j3 = j ^ nanos;
            int i = ((nanos ^ j2) > 0L ? 1 : ((nanos ^ j2) == 0L ? 0 : -1));
            boolean z2 = true;
            if (i >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (j3 >= 0) {
                z2 = false;
            }
            if (z | z2) {
                return j2;
            }
            return ((j2 >>> 63) ^ 1) + Long.MAX_VALUE;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
}
