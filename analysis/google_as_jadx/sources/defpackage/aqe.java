package defpackage;

import j$.time.Duration;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: aqe  reason: default package */
/* loaded from: classes.dex */
public final class aqe extends aqj {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aqe(Class cls, long j, TimeUnit timeUnit) {
        super(cls);
        ogo.e(timeUnit, "repeatIntervalTimeUnit");
        this.b.b(timeUnit.toMillis(j));
    }

    @Override // defpackage.aqj
    public final /* bridge */ /* synthetic */ nzn a() {
        awp awpVar = this.b;
        if (!awpVar.q) {
            return new nzn(this.a, awpVar, this.c);
        }
        throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aqe(Class cls, Duration duration) {
        super(cls);
        ogo.e(duration, "repeatInterval");
        this.b.b(wo.v(duration));
    }
}
