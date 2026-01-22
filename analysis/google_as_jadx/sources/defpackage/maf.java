package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: maf  reason: default package */
/* loaded from: classes.dex */
public class maf extends lyo {
    public static maf q(man manVar) {
        if (manVar instanceof maf) {
            return (maf) manVar;
        }
        return new lzw(manVar);
    }

    public final maf r(long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return (maf) mgb.O(this, j, timeUnit, scheduledExecutorService);
    }
}
